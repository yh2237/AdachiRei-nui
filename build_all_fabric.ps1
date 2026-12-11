# Builds every Fabric branch listed in groups.json.
& "$PSScriptRoot\run_all_branches.ps1" -Loader fabric -Task build
exit $LASTEXITCODE
