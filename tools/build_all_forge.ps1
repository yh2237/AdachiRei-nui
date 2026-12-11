# Builds every Forge branch listed in groups.json.
& "$PSScriptRoot\run_all_branches.ps1" -Loader forge -Task build
exit $LASTEXITCODE
