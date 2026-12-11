# Runs the client of every NeoForge branch listed in groups.json (each at the version it is built against).
& "$PSScriptRoot\run_all_branches.ps1" -Loader neoforge -Task runClient
exit $LASTEXITCODE
