# Runs the client of every Forge branch listed in groups.json (each at the version it is built against).
& "$PSScriptRoot\run_all_branches.ps1" -Loader forge -Task runClient
exit $LASTEXITCODE
