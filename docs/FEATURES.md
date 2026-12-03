# Feature status

## Current implementation

| Feature | Status and scope |
| --- | --- |
| AmeGram Settings entry | Implemented inside upstream Settings; active account is propagated |
| Appearance and AmeThemes | Four preset accents with immediate preview and save/cancel. Applies to AmeGram Settings. Colors follow light, dark and OLED modes. The Telegram themes link remains available |
| Text and spacing (catalog #11 and #12) | Three text sizes and a compact row option for AmeGram Settings. Changes are previewed before applying. Android font scaling still applies, and compact touch targets have a 48 dp minimum |
| OLED background | Implemented persistent local preference; only AmeGram Settings in dark mode |
| Chat organization | Link to real upstream folder settings; no additional server quota promised |
| Notifications | Link to real upstream notification settings |
| Privacy | Link to real upstream privacy/security settings |
| AmeLab | Informational, noninteractive placeholder; no experiments available |
| AmeBackup (catalog #87) | Document export, previewed import and reset for OLED, accent, text size and row spacing. Older files preserve settings absent from their schema. Android UI/device validation pending |
| About | Version, developer, slogan and unofficial-client notice |
| Identity | Independent package, alpha version, localized app labels and temporary A monogram; APK/service verification remains blocked |
| Liquid Glass | Runtime/settings gate disabled and control omitted; wider upstream blur/navigation cleanup is pending |
| Local storage | `amegram_settings` SharedPreferences; OLED, accent preset, text size preset and compact row preference |
| Tests | Palette, backup codec and storage-boundary JVM tests; preference/backup instrumentation tests added. Execution and Android limitations are recorded in AMEBACKUP.md |

“Implemented” describes source changes, not a verified installable application. See VERIFICATION.md.

## Long-term product backlog

All items below are **planned**, except the narrow pieces explicitly described above, including the initial #87 interface-settings backup. Numbers match the initial product catalog.

| Range | Area | Planned capabilities |
| --- | --- | --- |
| 1–15 | Advanced appearance | Live theme editor; custom accents; per-chat appearance; bubble shapes; message spacing; chat-list density; navigation layout; classic navigation; background dimming; app icons; font size/weight; compact mode; reduced animations; theme import/export; scheduled themes |
| 16–27 | Chat organization | Local presets within practical limits; advanced folders; local labels; folder colors/icons; prioritization; filters; unread views; archive behavior; saved filters; workspaces; chat notes; supported sorting |
| 28–40 | Messaging productivity | Local drafts; templates; snippets; Markdown help; send preview; send-button preferences; local reminders; saved-message collections; bookmarks; tags/annotations; copy/export formatting; improved selection; quick actions |
| 41–50 | Media and files | Download manager; type filters; local browser; storage visualization; cache policies; duplicate detection; sorting; queue UI; per-chat storage; local file organization |
| 51–60 | Privacy and security | Privacy dashboard; supported Android app lock; notification privacy; cleanup; supported session overview; privacy defaults; storage documentation; permission explanations; secure authentication handling; optional encrypted local notes |
| 61–70 | Notifications | Per-chat profiles; categories; quiet hours; grouping; priority; sounds; vibrations; previews; folder preferences; diagnostics |
| 71–80 | Accessibility and usability | One-handed mode; larger targets; screen-reader labels; high contrast; gestures; keyboard navigation; landscape; tablets; simplified interface; animation intensity |
| 81–90 | AmeGram tools | AmeControl; AmeLab; AmeThemes; AmeFolders; AmePrivacy; AmeTools; AmeBackup; AmeStats; AmeShortcuts; AmeProfiles |

No unsupported server behavior, privacy bypass, covert monitoring or hidden access is in scope. Telegram server limits remain authoritative. New experimental capabilities must be individually opt-in. Unfinished interactive controls must be omitted or presented as clearly noninteractive information.
