# Runs the client of every Fabric branch listed in groups.json (each at the version it is built against).
& "$PSScriptRoot\run_all_branches.ps1" -Loader fabric -Task runClient
exit $LASTEXITCODE
