# Builds every NeoForge branch listed in groups.json. NeoForge 1.20.1 uses the Forge 1.20.1 jar.
& "$PSScriptRoot\run_all_branches.ps1" -Loader neoforge -Task build
exit $LASTEXITCODE
