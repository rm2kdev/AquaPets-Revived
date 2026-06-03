# Publish debug APK to GitHub Releases (run after: gh auth login)
$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent $PSScriptRoot
Set-Location $Root

$gh = Get-Command gh -ErrorAction SilentlyContinue
if (-not $gh) {
    $portable = Join-Path $Root "tools\gh-portable\bin\gh.exe"
    if (Test-Path $portable) { $gh = @{ Source = $portable } }
    else { throw "GitHub CLI not found. Install: winget install GitHub.cli, then run: gh auth login" }
}

$apkSrc = "app\build\outputs\apk\debug\app-debug.apk"
$apkOut = "AquaPets-Revived-1.3.22-debug.apk"
if (-not (Test-Path $apkSrc)) {
    & (Join-Path $Root "gradlew.bat") assembleDebug
}
Copy-Item -Force $apkSrc $apkOut

$tag = "v1.3.22-debug-1"
$notes = @"
Debug build of Aqua Pets Revived (version 1.3.22).

- **Install:** Download the APK below, enable *Install from unknown sources* (or *Install unknown apps*) for your file manager or browser, then sideload.
- **What works:** Offline revival — tank, fishing, shops, local save (no live cloud/Facebook/Twitter/IAP backends).
- **Build from source:** See [BUILD.md](https://github.com/Dartagnanu/AquaPets-Revived/blob/main/BUILD.md).
"@

& $gh.Source release create $tag $apkOut `
    --repo "Dartagnanu/AquaPets-Revived" `
    --title "v1.3.22 — Initial debug (working)" `
    --notes $notes `
    --target main

Write-Host "Release: https://github.com/Dartagnanu/AquaPets-Revived/releases/tag/$tag"
