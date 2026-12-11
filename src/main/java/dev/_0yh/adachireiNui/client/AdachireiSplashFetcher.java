package dev._0yh.adachireiNui.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Fetches splash texts from adachidb in the background.
 *
 * <p>The title screen never waits for the network: it shows a fetched text when one is ready
 * and otherwise keeps the vanilla splash. Each text is shown once, and taking it starts fetching
 * the next one, so a failed request is retried the next time the title screen opens.
 */
public final class AdachireiSplashFetcher {
    private static final Logger LOGGER = LoggerFactory.getLogger("adachirei-nui");
    private static final URI API_URI = URI.create("https://adachidb.net/api/posts/random");
    private static final Duration TIMEOUT = Duration.ofSeconds(5);
    private static final HttpClient CLIENT = HttpClient.newBuilder().connectTimeout(TIMEOUT).build();

    private static final AtomicReference<String> ready = new AtomicReference<>();
    private static final AtomicBoolean fetching = new AtomicBoolean();

    private AdachireiSplashFetcher() {
    }

    /** Starts a background fetch unless one is already running or a fetched text is still unused. */
    public static void prefetch() {
        if (ready.get() != null || !fetching.compareAndSet(false, true)) {
            return;
        }

        HttpRequest request = HttpRequest.newBuilder(API_URI).timeout(TIMEOUT).GET().build();
        try {
            CLIENT.sendAsync(request, HttpResponse.BodyHandlers.ofString()).whenComplete((response, error) -> {
                try {
                    if (error != null) {
                        LOGGER.warn("Failed to fetch splash from API: {}", error.toString());
                    } else {
                        ready.set(parse(response));
                    }
                } finally {
                    fetching.set(false);
                }
            });
        } catch (RuntimeException e) {
            fetching.set(false);
            LOGGER.warn("Failed to start splash fetch: {}", e.toString());
        }
    }

    /** Returns a fetched text, or null if none is ready yet, and starts fetching the next one. */
    public static String take() {
        String text = ready.getAndSet(null);
        prefetch();
        return text;
    }

    private static String parse(HttpResponse<String> response) {
        if (response.statusCode() != 200) {
            LOGGER.warn("Unexpected API response: status={}", response.statusCode());
            return null;
        }
        try {
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonElement text = json.get("text");
            if (text != null && text.isJsonPrimitive() && !text.getAsString().isBlank()) {
                return text.getAsString();
            }
        } catch (RuntimeException e) {
            LOGGER.warn("Failed to parse splash API response: {}", e.toString());
            return null;
        }
        LOGGER.warn("Splash API response has no text");
        return null;
    }
}
