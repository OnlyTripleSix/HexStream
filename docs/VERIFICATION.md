# Verification and known limits

## Reverse portrait: 1.0.0-beta.21

All **243 JVM tests across 38 suites** and **nine Python playback tests** passed. Android lint reported zero errors and 28 reviewed warnings, including three platform notices that Android can override app orientation requests on some displays. The release APK's manifest was checked for Android's full rotation policy on the main, settings, and sign-in screens. The isolated test package includes a regression that checks those declarations through Android's package manager.

No test device was connected, so the Android fixture compiled without running. To check behavior on a phone, enable Auto-rotate and turn it upside down while browsing, then check settings and sign-in. Enter fullscreen and exit it, then repeat by minimizing a landscape stream. Verify portrait returns and the app rotates normally afterward. Turn Auto-rotate off to verify that the app respects the system lock outside explicit fullscreen.

## Recent chat and translations: 1.0.0-beta.20

All **243 JVM tests across 38 suites** and **nine Python playback tests** passed. Three new JVM tests check when to use Twitch history, how to remove overlap with live chat, and how reply previews fit within the retained row limit. The Sardinian and Galician resources were checked for duplicate keys and compatible format arguments. Android lint reported zero errors and 25 reviewed warnings after adapting three Sardinian translations to HexStream's plural resources.

The isolated Android fixtures, including the inventory of 235 explained settings, compiled. No test device was connected for this release, so those fixtures and signed-in Twitch history remain untested on a device. The signed APK was built locally and checked for the existing signing certificate, neutral filter defaults and the matching source revision.

## Playback help and proxy status: 1.0.0-beta.19

New device fixtures cover opening the shared proxy list from help, preserving the selected mode, cancelling the selector, clear HTTP preset names/status, and recycling a proxy row without changing another entry. The extra help row brings the settings inventory to 234 explained rows. Mode help is available from Settings and the live-player selector; it states that Automatic is Streamlink and distinguishes its HTTP entries from Standard's URL presets. Help and labels are English, following the existing settings-help convention.

The HTTP entries no longer receive an invalid website-style `/ping` probe or a false Offline label. Their informational status says the connection is checked when opening a stream; it is not a health or ad-suppression claim. Public providers can still fail. No playback/filter/fallback policy is changed by this presentation fix.

The beta.18 online upgrade from the local beta.17 candidate completed through HexStream's own download, permission request and Android confirmation. Installed bytes matched the public APK, app UID and original install time were preserved, and a second check displayed No updates found. No personal data was cleared. Beta.19 also supersedes older app-owned confirmations when starting a new approved installation; other installers' sessions remain outside its scope.

Startup cleanup also compares each own-target session's creation time with the installed app's update time on supported Android versions. Unit boundaries preserve newer/equal/unknown timestamps and other targets, and an isolated device fixture verifies that a fresh uncommitted QA session survives cleanup. This retires older blocked handoffs without deleting app data or a newer pending update.

## Update installer: 1.0.0-beta.18

The corrected installer passed the **238 JVM tests**, **nine Python tests** and **41 account-free physical-device tests** in the local beta.17 candidate. The two added device checks exercise the framework's creator launch option, private callback activity, mutable installer response and distinct callback identities for separate sessions. The Android 15 phone exposed the original blocked handoff during a real download; the installer now explicitly supplies the launch option required by [Android's activity security rules](https://developer.android.com/guide/components/activities/secure-bal). Android 16 and later use the narrower visible-app mode. The complete signed-in follow fixture remains excluded.

Both update entry points request Android's install permission before downloading and explain how to return and retry. Installation still needs Android's normal user confirmation. A new attempt retires only inactive sessions owned by HexStream and targeting its own package; no installed app data or other installer's session is cleared. Failed attempts show a fixed explanation without logging server responses or private values. The final release repeats unit/static/build checks and the isolated phone suite; the online in-app upgrade is checked separately against the published assets. One Android 15 phone does not establish behavior on every OS version.

## Automatic playback: 1.0.0-beta.16

All **238 JVM tests /36 suites** and **nine host Python routing/filter tests** pass. Coverage includes persistent token/master/media-playlist routing, low-latency reload URLs, excluding video bytes and lookalike hosts, route cleanup/session isolation, empty/error candidate fallback, withholding marked ad segments, status transitions, global preset additions, bounded reconnects, paused recovery and update-version comparisons. Android lint reports **zero errors and 30 reviewed warnings** covering dependency availability and resource/layout/preference suggestions. No check was disabled.

All **39 account-free phone tests** pass on a Galaxy S21 Ultra in the isolated QA package. They include the new Java/Python bridge and packaged classifier, five real Media3 playlist checks, existing zoom/overlay/account/filter/moderation checks and **233 explained settings rows**. An initial fixture still expected 232 rows; its count was updated for the added mode while retaining every help-text and preference-preservation assertion. The signed-in follow fixture remains excluded. A live phone check caught mode selection occurring before saved playback state was restored; startup now resolves the restored stream type before choosing Automatic.

Short anonymous checks received a live master and three media-playlist responses through each bundled HTTP/V2 endpoint; those six media responses contained no recognized ad marker. The actual Streamlink adapter also returned a 720p60 fragmented-MP4 initialization and media payload on the host. Phone playback rendered live video/chat at 720p and 1080p, a manual quality change succeeded, and a fresh launch entered Automatic without selecting it manually. Startup in the short phone samples was about 9–11 seconds; end-to-end delay against a PC was not measured. The phone's manual update check reported **No updates found** against the older public beta.11 feed.

These checks do **not** establish that a complete live ad break was encountered and suppressed, sustained ad-free availability, long battery endurance, every device/font configuration or native MediaPlayer ad filtering. Ads are recognized from supplied markers, and an ad-only period can pause output. No real Twitch message, follow, reward, clip or moderation write was submitted. The production app's private filters and credentials were not used by QA. The optimized package retains the original signing certificate and empty starter rules. Matching source and checksum files accompany its release. The initial beta.15 phone candidate used the same playback code; beta.16 advances the version so its normal in-app update path can be exercised.

## Playback recovery and pinch zoom: 1.0.0-beta.11

All **225 JVM tests /34 suites** passed with no failures/errors/skips. New regressions cover retained Twitch ad classes/IDs/attributes, range boundaries and end updates, quoted commas, missing/malformed/unrelated metadata, legacy titles, bounded proxy exhaustion with explicit direct opt-in, saved-source invalidation before a permitted direct transition, and zoom bounds/anchoring/pan/reset/invalid input. Existing pagination, rules, accounts, low-delay, rewards, channel-tool and download suites remain included.

All **34 account-free physical-device tests** passed on a Galaxy S21 Ultra in the isolated QA package. Four new gesture checks exercise the real zoom controller with a SurfaceView parent: video-only transformation, unchanged controls, pinch-tail ownership, disabled/miniplayer eligibility and reset. Two real Media3 parser checks reproduce Twitch date ranges being retained in tags but absent from the Apple-interstitial list, and reject unrelated program metadata. Settings fixtures now cover **232 preference rows**. The previous overlay, proxy, account, filter, whisper and moderation checks still pass. These are synthetic fixtures, not a long live ad-break test.

Lint reports **zero errors and 26 reviewed warnings**: dependency/build-plugin availability plus inherited orientation/layout/resource/preference suggestions. No check was disabled. Local signing/package/source/default-list/privacy checks accompany packaging. Proxy exhaustion and Retry use the same shared route policy with both player engines; ad-marker recovery requires the default ExoPlayer. Pinch zoom supports both engines.

Anonymous desktop checks received live HLS master playlists from both Luminous presets and PerfProd Asia for a publicly confirmed live channel; other configured endpoints returned an error or timed out in that sample. The saved six-endpoint order was retained. These responses do not prove continuous ad-free playback. A signed-out live device search remained loading, so a live device playback/ad-break smoke check was not completed. Its cause was not established. No personal installation, account, filter or network settings were changed. Device QA packages were removed afterward. Real moderation, whispers, reward spending and other Twitch writes were not submitted.

## In-channel moderation: 1.0.0-beta.10

All **206 JVM tests /31 suites** passed, with zero failures/errors/skips. New role checks cover authenticated owner/channel identity, missing role data, revoked access before a write, older channel-list grants, account changes and sanitized failures. URL checks keep poll/full-control navigation on the selected Twitch channel and trusted login hosts. Existing pagination, full-tag/language rules, global proxies, account handling, rewards, low-delay playback, whispers and clips remain covered.

All **28 account-free physical-device tests** passed on a Samsung Galaxy S21 Ultra in the isolated QA package. The new window regression confirms that an urgent Ban confirmation is the active window above its channel sheet and disappears when the sheet closes. The message layout includes direct Ban, Timeout and Delete actions above history. The previous menu, settings, whisper, account/database, filter, proxy and chat-overlay checks passed too. The signed-in follow-list fixture remains excluded. QA packages were removed after the run. No real moderation, message, follow or poll was submitted by a fixture.

Android lint reports **zero errors and 24 reviewed warnings**, covering available dependency/build-plugin updates and existing orientation/layout/resource/preference suggestions. No lint check was disabled. The signed optimized package is built locally with the existing certificate, package identity and empty defaults.

The signed optimized package passed an in-place personal-phone update, preserving its UID and original install time. Manual checks confirmed the active account's moderator controls and direct message actions in the selected channel. Ban and a 10-minute timeout displayed the correct target/channel above their sheet and were canceled. Closing controls returned to the same chat. After consent, Twitch's authenticated poll/results panel and broader Mod View both loaded inside the channel with the verified account. The poll popout displays results and existing-poll controls; creating polls uses Twitch's broader workspace and remains unverified. Hosted Twitch pages can require consent, verification or login and can change independently of the app. Live ban/timeout submission, poll creation, permission revocation on Twitch and broad device/font-scale coverage are outside the completed checks. The selected channel was offline, so this smoke check does not establish live playback behavior.

## Xtra download fixes: 1.0.0-beta.9

All **194 JVM tests /29 suites** passed, with zero failures/errors/skips. Six new regressions cover replay after a stopped screen, updates from multiple downloads, reuse of mutable service objects, a newer callback arriving during rendering, byte accounting, and 10,000 completed segments retaining just one resume URL. The prior pagination, filtering, accounts, proxies, playback, rewards, whisper and moderator request suites remain included.

The exact production database 40→41 repair SQL passed two additional host-SQLite cases: existing null/valid/corrupted/large bookmarks are reset while row IDs, saved paths, byte totals, progress and unrelated alerts remain; an empty downloads table also upgrades without error. These are SQL checks, not an Android Room upgrade test.

Android lint reports **zero errors and 22 reviewed warnings**, with no checks disabled. The optimized signed APK and isolated QA/test APKs built locally using JDK 21, SDK 37, AGP 9.5.0, KSP 2.3.13 and Gradle 9.8.2. The release package/version, original certificate, empty defaults, compiled credits and exact source stamp are checked during packaging; source/APK privacy checks and matching checksums accompany publication.

**No ADB device was connected for beta.9.** The isolated QA/test APKs compile, but physical-device fixtures, a real Room upgrade, live download/background/resume behavior and live account actions were not run for this release. The beta.8.4 phone results below are historical. No personal app was installed or cleared. Existing tested channel tools are retained with their documented permission and live-operation limits; background whisper alerts remain unfinished.

## Username-only channel alerts: 1.0.0-beta.8.4 test candidate

All **188 JVM tests /28 suites** and **27 account-free phone tests** passed; lint reports zero errors and23 reviewed warnings. Two new Android regressions use the real isolated account database with synthetic channel metadata: a page opened with only a username resolves its broadcaster ID, saves/removes an independent alert without creating a local follow, and restores an existing alert while follow state stays false. Empty request headers and local-follow lookup mode keep these fixtures from issuing Twitch mutations. Existing account/database, whisper, role, clip, overlay, filter and proxy checks remain included.

The channel screen now loads alert state again when user/stream metadata supplies the missing ID. Early taps explain that details are loading, and storage failures display an error. These checks verify saved selection and identity handling; they do not force a real go-live event or certify background notification timing. Android permissions, the global switch, filters and periodic scheduling still apply.

## Whisper history: 1.0.0-beta.8.3 test candidate

All **188 JVM tests /28 suites** passed, with zero failures/errors/skips. New coverage checks owned conversation/message queries, older cursors, unavailable conversations, wrong owners/participants/threads/senders, account changes, deleted messages, chronological deduplication, one-to-one reconciliation of local sends, and contiguous server windows after cache loads, refreshes and long gaps. Verification headers match the current login/client regardless of header-name casing; expired, missing or other-session proofs are rejected. Request fixtures use synthetic responses and never submit a real whisper.

Device fixtures additionally cover an existing conversation/older message rendering with a preserved draft and explicit missing-login guidance. Their execution and the signed-in history check are recorded with the candidate's local verification receipt; a compiled fixture is not evidence of live Twitch access. The history reader uses Twitch's web interface, which can change independently of the public API. Background whisper alerts remain unfinished. [Setup and limits](CHANNEL-TOOLS.md).

## Channel-specific moderation: 1.0.0-beta.8.2 test candidate

All **159 JVM tests /24 suites** and **23 account-free phone tests** passed. The new role regressions cover owner identity, exact broadcaster IDs, later/empty membership pages, repeated/bounded cursors, cancellation, absent and revoked roles, roles in another channel, account changes during verification, and a fresh check before each native write. Existing clip and whisper tests verify that these viewer features need no moderator lookup. The device fixture confirms an unverified channel exposes neither moderation actions nor an editable channel selector. The prior settings-menu, account, filters, proxy and overlay checks remain included.

No real moderation action, whisper or clip was submitted. Positive live moderator access still needs a permitted account with the new lookup scope. Whispers remains a limited foreground/local-history preview, without older inbox history, offline backfill or background notifications. The previous beta.8.1 menu fix is retained.

## Menu refresh: 1.0.0-beta.8.1 test candidate

All **146 JVM tests /23 suites** and **22 account-free phone tests** passed; lint reports zero errors. The new device regression changes both visibility preferences on the same nested toolbar and verifies that its view and menu instances remain in place. Returning to the app refreshes these entries through `MainActivity.onResume`, retaining the existing browsing/player fragments. No live account action was submitted.

## Channel tools: 1.0.0-beta.8 test candidate

The local candidate's complete **146 JVM tests across 23 suites passed**, with zero failures/errors/skips. Its 27 new tests cover native request payloads, moderator/sender identity, stale account rejection before and after a request, invalid timeout/chat/message values, individual chat-mode patches, selected-message versus whole-chat deletion, permitted-channel clip creation, editor/reconnect host validation, whisper/AutoMod subscriptions, both AutoMod message shapes, unban query encoding, private header/response error handling, non-replayable write bodies and an actual loopback HTTP 503/Retry-After regression, and partial notification-source failure/cancellation/deduplication. The previous pagination, full-tag, proxy, low-delay, rewards and overlay suites remain included.

Android lint reported **zero errors and 23 reviewed warnings**. Remaining warnings concern existing dependency/build-plugin availability, resource/style suggestions and explicit preference commits; no lint check was disabled for the new tools. The optimized signed release APK and isolated QA/test APKs built locally. Version, existing certificate, neutral defaults, exact source stamp and privacy checks are recorded alongside the packaged local candidate.

**All 21 account-free device tests passed** on a physical Samsung Galaxy S21 Ultra in the isolated QA package, including four new checks for disabled-inbox guidance, moderator channel selection, explicit clip creation entry and encrypted/bounded/per-account whisper history. The settings fixtures cover **230 preference rows**; the existing account, database, filter, proxy and transparent-chat fixtures also passed. The signed-in follow-list integration fixture remains excluded because it needs a dedicated QA account. No production app data was cleared, and no real whisper, clip, follow, ban or other moderation action was submitted as a test.

This is a **local test candidate on an isolated branch**, not a published replacement for beta.7. Its native tools still need intentional checks with permitted live accounts; the account-free fixtures do not certify live Twitch operations. Polls, predictions and remaining moderator tools use explicitly separate Twitch browser panels; whispers cannot retrieve old/missed conversations, and the native AutoMod queue receives new holds only while listening. [Setup, limits and manual checks](CHANNEL-TOOLS.md).

## Upstream fixes: 1.0.0-beta.7

All **119 JVM tests across 21 suites passed**, with zero failures/errors/skips. Eight new tests cover Helix timeout argument conversion, plain seconds, missing-duration defaults, suffix case, malformed/out-of-range/overflow inputs, numeric JSON duration, preserved target/reason, and explicit bans without a duration. Existing category snapshot/deduplication, filter, account-action, proxy, low-delay, quality, rewards-request and chat-overlay suites passed with the updated dependencies.

Android lint reported **zero errors and 20 reviewed warnings**: dependency update notices, the existing orientation lock, layout suggestions, compatibility resources/hooks and preference-edit suggestions. The optimized signed APK and both isolated QA/test APKs built locally with JDK 21, SDK 37 and Gradle 9.8.2. The release package/version, existing signing certificate, neutral defaults, compiled credits and exact source revision are checked during packaging; source/APK privacy scans and checksum verification accompany publication.

German resource checks preserved all **555 resource identities** in the translated strings file, format arguments and the existing quantity-aware resources. Obsolete resources were not restored. Starter filter and player/overlay sources remain unchanged. The new invalid-duration explanation currently uses English, consistent with the other added help text.

**No ADB device was connected for beta.7.** The device fixtures compiled but were not run; the beta.6 physical-device results below are historical. No personal app was installed or cleared, and no live moderation command, chat message, reward transaction or notification test was submitted. Timeout request coverage checks the shared payload builder used by all three transports, not a live Twitch moderation action. Playback/keyboard/gesture behavior with the updated dependencies still needs a device smoke check.

## Transparent chat: 1.0.0-beta.6

All **111 JVM tests across 19 suites passed**, with zero failures/errors/skips. The geometry regressions now cover the full-height left/right chat column, viewport/density changes, invalid or unmeasured bounds and mode eligibility. Android lint reported **zero errors and 23 reviewed warnings**. The optimized APK built locally with the existing signing certificate.

**All 17 account-free device tests passed** in the isolated QA package on a physical Samsung Galaxy S21 Ultra. Five overlay checks cover same-view/scroll preservation, a transparent full-height presentation with no toolbar or reduced video host, opacity/contrast with dock restoration, stored side selection, touch delivery to player controls beneath chat, and the real chat-input layout with draft/focus, keyboard inset and signed-out hint. The control-touch regression also preserves the original player-layer order: visible controls receive touches through the overlay's initial-touch pass-through, keeping the existing gesture handler in use. The four settings tests still cover all 228 preference rows. QA/test packages were removed afterward; the signed-in follow-list integration test remains excluded.

The signed candidate passed an in-place upgrade with its original first-install time preserved and a live video/chat smoke check. Left/right overlay placement, the left-side docked layout, real keyboard focus/spacing, right-side chat-button hide/show, and minimize/restore were exercised. No message was submitted. The layout retains the same fragment/session and the existing portrait/minimize/PiP eligibility paths. The live composer stays in the overlay, with keyboard/control insets, account gating, replies and emotes. PiP/audio-only transitions, reward spending, real notification delivery and backup round trips were not repeated against a live account for this update. One phone and its existing font/theme configuration do not cover every device or display setup.

The default backdrop is now fully transparent. Existing chosen opacity values are retained; the old beta.5 window geometry is ignored. ThystTV, Xtra, Unwanted Twitch and dependency attribution remain intact. Pagination, filters, account handling, global proxies and live-delay policies are unchanged.

## Floating chat: 1.0.0-beta.5

All **110 JVM tests across 19 suites passed**, with zero failures/errors/skips. Nine new geometry tests cover bounds, normalization, resizing, invalid stored values and mode eligibility. Android lint reported **zero errors and the same 23 reviewed warnings** as beta.4. The optimized APK built locally with the existing signing certificate.

**All 15 account-free device tests passed** on a physical Samsung Galaxy S21 Ultra in the isolated QA package. Three new floating-chat checks exercise repeated moves between hosts while retaining the same view and scroll position; bounded dragging and cancellation; resizing, contrast and hiding. The four settings tests now include all 227 preference rows. Fixtures wait for actual layout, keep their test activity awake and use only synthetic chat. QA/test packages were removed afterward; the signed-in follow-list integration test remains excluded.

The signed candidate passed an in-place upgrade with its original first-install time preserved. A live-stream smoke check confirmed video/chat rendering, enabling floating mode from the landscape player menu, dragging, resizing, contrast changes, accessible reset, hide/show, minimize/restore and return to docked portrait chat. These checks do not measure socket traffic or certify every device, font scale or theme. PiP/audio-only suppression has deterministic eligibility coverage; those transitions were not repeated against the live stream. Reward spending, real notification delivery and backup/restore round trips were not repeated.

The overlay adapts [ThystTV's work](upstream/THYST-CHAT.md), with attribution in About and the source. It uses the existing chat view and connection; no second chat fragment, system overlay permission or new network route is introduced. Existing pagination, filtering, accounts, proxy and low-delay implementations are unchanged.

## Settings explanations: 1.0.0-beta.4

All **101 JVM tests across 18 suites passed**, with zero failures/errors/skips. Android lint reported **zero errors and the same 23 reviewed warnings** as beta.3. The optimized signed release APK built locally. Preference-resource comparison confirmed all **224 existing keys, defaults, choice arrays and other behavior attributes** were preserved; only help text, labels and main-screen grouping changed in those resources.

**Four new device tests passed** on a physical Samsung Galaxy S21 Ultra in the isolated QA package. They check that every preference row inflates with an example; selected-value changes retain help without writing preferences; credential/header/account values stay out of summaries; and all 13 settings screens render with unrestricted summary line counts. The render fixture waits for navigation transitions before checking the views. QA/test packages were removed afterward. The personal app was neither updated nor cleared.

Root and buffer-screen captures were inspected. This run used the phone's existing display/font configuration; it did not independently test every font scale or device size. The full-line layout avoids the inherited fixed summary-line cap. New help is currently English. Live playback, actual reward spending, real notification delivery and backup/restore round trips were not repeated for this settings update.

The filter screen's immediate-save flow retains scroll position and open detail sections on a switch change. Its rule engine, preset storage, account switching, pagination and low-delay implementations are unchanged. See the [settings guide](SETTINGS.md) for the distinctions between similar controls and the limits of the inherited general backup format.

## Upstream fixes: 1.0.0-beta.3

Beta.3 incorporates the three Xtra 2.60.8 fixes listed in the [synchronization record](upstream/SYNC.md). **101 JVM tests across 18 suites passed**, including intercepted outgoing points requests, compatibility with both points response consumers, optional video-quality metadata and recovery ordering. The existing pagination, filter, proxy, account-action and low-delay suites passed too.

Android lint reported **zero errors and 23 reviewed warnings**, the same warning categories as beta.2. The optimized signed APK built locally; its package/version, existing signing certificate, neutral starter lists, compiled attribution and updated points-query hash were verified. The status-bar device regression fixture compiled and passed on a physical Samsung Galaxy S21 Ultra in the isolated QA package.

An anonymous read-only request to Twitch using the updated points query returned HTTP 200 with data and zero GraphQL errors. No account credentials were used and no bonus claim or reward redemption was submitted. This checks query availability, not authenticated point-spending behavior.

The beta.3 candidate was installed in place over beta.1 and launched successfully, with its original first-install time preserved. The unattached-player status-bar regression passed as a separate device test. Live playback, quality selection, minimize/back browsing and real point-spending were not repeated for beta.3; the broader device results below remain historical beta.1 results.

## Credits update: 1.0.0-beta.2

The credits update passed the 90 JVM tests again. Android lint reported zero errors and 23 reviewed warnings covering dependency updates, compatibility hooks and UI suggestions; the optimized APK was built locally. Its package, version, existing signing certificate, empty starter lists and compiled Xtra/Unwanted Twitch attribution were verified. Only the app’s About text and version metadata changed; playback, pagination and filter behavior are unchanged.

The physical-device results below refer to beta.1. Device tests were not repeated for this credits-only update.

## Automated checks

The first public beta passes **90 JVM tests across 16 suites**, checked locally with JDK 21, the included Gradle wrapper and Android SDK 37. The JVM suites cover:

- Category overlap, thin/repeated/empty pages, cursor loops, blank final cursors, fallback overlap, missing broadcaster IDs, large identity sets, cancellation and retry.
- Full supplied-tag matching, rule/allow-list scoping, Unicode matching, emoji sequences, validation and neutral defaults.
- Concurrent filter-cache access and engine/rule pairing.
- Proxy preset ordering and seed behavior.
- Live buffer/offset policies and Media3 LoadControl contract forwarding.
- Swipe selection, Twitch URL validation, channel-points parsing/submission gates and release-feed parsing.

Android lint and the optimized R8 release build are part of the local checks. The lint report has **zero errors and 22 reviewed warnings**: dependency update suggestions, existing compatibility APIs/hooks and UI/layout suggestions. They are not all eliminated, and the project does not claim a warning-free build. Dependency migrations are kept separate from the first beta’s behavior changes.

## Device checks

The public source passed seven account-free QA checks on a physical Samsung Galaxy S21 Ultra through AndroidJUnitRunner. The follow-list integration test needs a signed-in test account and was excluded. The Gradle device task reported an aggregate failure despite its seven-test XML reporting zero failures; direct runner output independently confirmed `OK (7 tests)`. Unit, lint and release-build tasks passed normally.

The stable source preceding the public packaging also underwent a roughly two-minute large-category scroll that sampled 49 distinct displayed names without a sampled reappearance; upstream overlapping rows were dropped. Background/resume, refresh and selected-sort/language/tag resets were exercised.

These samples complement deterministic pagination tests. They do not prove that every possible live directory response or device is covered. The optimized public APK passed an in-place upgrade, cold launch, About/attribution and live playback smoke check. Its first-install identity and signing certificate were preserved.

## Short manual checklist

1. **Browse:** slowly scroll a large category. Creators should not repeat and visible rows should not reshuffle.
2. **Refresh:** refresh manually; a fresh snapshot and viewer counts should load.
3. **Query changes:** change sort, selected tag and language; each should start a new list while preserving the selected semantics.
4. **Rules:** add a temporary rule for a supplied tag, including one outside the visible chips. Inspect “Why blocked?” and remove the rule afterward.
5. **Accounts/proxies:** switch accounts; global rules and edited proxy order should stay. Select a preset/custom endpoint and verify playback/fallback behavior.
6. **Player:** play a live stream, test LIVE, volume/brightness swipes, minimize/restore and background/resume.
7. **Points:** load the balance/rewards. Claim or spend only when you intend to perform the actual Twitch action.

## Limits

- Twitch directory churn prevents a complete server-side snapshot; bounded recovery may stop early on an unstable or heavily filtered query.
- Tags and other filter metadata are only as complete as the chosen API response.
- Proxy uptime, a fixed live-delay guarantee, long battery endurance and all device/OEM combinations are not certified.
- Real point-spending transactions and actual push/notification delivery are not part of unattended tests.
- Internal Twitch APIs can change. A failed or ambiguous mutation is not automatically retried.
- No software release can promise zero bugs. Report reproducible issues with redacted diagnostics and the exact version.
