# delta-template-native — starter app (Kotlin, born ready for small updates)

Template repo for Almuarif17. In DeltaDeck: **New app → From template** uses this.

## Before using it as a template (once only, phone taps)
Repo **Settings** → tick **Template repository** → Save.

## Placeholders (DeltaDeck fills these automatically at creation)
`__PACKAGE_ID__` · `__APP_NAME__` · `__GITHUB_REPO__` · `__TRACK__`

## What's here
- `.github/workflows/release.yml` — builds signed APK, then calls `Almuarif17/delta-kit` `@v1`
- `udu.yml` — app config read by workflow + DeltaDeck
- `UpdateScreen.kt` — pre-wired "Check for updates" screen (copy into app)

## Rule
Public repo. Never private (private kills free builds).
