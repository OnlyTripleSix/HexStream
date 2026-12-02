# Changelog

## 1.0.0-beta.21

- Integrate Xtra 2.61.1's upside-down portrait support for browsing, settings, and sign-in when Android Auto-rotate is enabled.
- Restore Android's normal rotation behavior after leaving fullscreen or minimizing a landscape stream.

## 1.0.0-beta.20

- Integrate Xtra 2.61.0. Signed-in viewers with the default history service can load recent channel chat directly from Twitch. Keep a custom history service, clear the service URL, or turn history off under Chat settings.
- Keep incoming chat readable when the recent history response contains messages already on screen. Preserve replies, badges, emotes and the configured message limits.
- Add Sardinian and update Galician translations. HexStream-specific strings without a Sardinian translation appear in English.
- Update the build tools and Android dependencies from Xtra. See the [upstream record](docs/upstream/SYNC.md) for original changes and credits.

## 1.0.0-beta.19

- Add “How these modes work” beside the playback selector and inside both mode dialogs, with examples and a shortcut to the shared proxy list. Name Automatic as Streamlink and Standard as the original player.
- Clearly name the two preloaded TTV LOL PRO V2 HTTP entries. Stop applying the website `/ping` check to HTTP tunnels, which incorrectly labeled them Offline. Their connection is tested by real playback; this label does not claim availability or ad-free results.
- Preserve proxy enabled states when recycling list rows. Keep custom entries, order and deliberate removals unchanged.
- Supersede older unfinished install confirmations for this app when a new update installation is approved, while keeping other installers and app data untouched.
- On launch, retire app-owned install attempts older than the installed app update. Keep newer pending attempts and other target packages intact.
- Retain the verified beta.18 native updater and add TTV LOL PRO/PerfProd attribution. New explanatory help remains English, consistent with the existing settings help.

## 1.0.0-beta.18

- Fix Android 15 blocking the updater's installation confirmation. Explicit private installer callbacks use the supported platform launch mode and a separate identity for each session.
- Ask for Android's one-time HexStream install permission before downloading, from both update entry points. Explain failures instead of silently closing the download dialog.
- Retire unfinished install attempts belonging to HexStream when starting another update. Keep all app data and other installers' sessions intact.
- Retain beta.16 Automatic / Standard playback, marked-ad filtering and installed-version comparisons. Beta.17 was a local updater verification candidate.

## 1.0.0-beta.16

- Make **Automatic (recommended)** the default live ExoPlayer mode. Filter marked video-ad segments before output, reconnect within a bounded budget, and show a short waiting message while ad-free content is unavailable. Keep the original player under **Standard (advanced settings)**.
- Share the mode across saved accounts. Append two public HTTP/V2 routes once without changing existing URL order, custom entries or disabled states; respect subsequently deleted entries. Keep the original six URL presets for fresh lists.
- Keep an HTTP/V2 route attached to token and Twitch playlist requests throughout the session, including playlist reloads and quality changes. Leave video-segment downloads direct. Continue to the next candidate on an empty or failed lookup.
- Retain quality selection, pinch zoom, chat and existing gestures. Automatic does not take the unfiltered direct fallback. Public-proxy availability and unmarked advertisements remain outside its guarantees.
- Compare actual release versions when checking for updates, so a newer local build is not offered the older public APK again.

## 1.0.0-beta.12–15 (local test candidates)

- Validate native live proxy playlists before playback, retain that validation across quality changes, and add bounded ad-break rechecks.
- Add on-device Streamlink 8.3.0 with the credited 2bc4 Twitch plug-in. These local candidates did not replace the published beta.11 release.

## 1.0.0-beta.11

- Read Twitch ad date ranges from retained HLS tags as well as existing segment/interstitial markers. This catches Twitch markers omitted from Media3's Apple-interstitial list, including end updates and low-latency playlist tails.
- Try the next enabled playback URL proxy on detected ads or transport/playlist failures. Each pass is bounded by the saved list; keep the first successful endpoint and preserve custom URLs, order and disabled entries across accounts.
- Stop with a visible Retry action when proxies run out. Direct Twitch fallback is a separate global opt-in, off by default, with an explicit warning when used.
- Add video-only two-finger pinch zoom/pan from 100% to 400%. Preserve single-finger brightness, volume and minimize behavior. Reset through a reverse pinch or Aspect ratio, and clear zoom on layout/minimize/PiP/stop transitions. Add an explained visibility-independent zoom setting.
- Keep Xtra 2.60.10 as the integrated upstream base; no newer upstream commits were available for this update.

## 1.0.0-beta.10

- Remove the separate moderator dashboard from browsing/player overflow menus. Keep controls in live chat and sheets over the current player.
- Put Ban, Timeout and Delete above a selected message’s history. Fill in the target, label confirmations clearly and offer readable timeout presets plus custom duration suffixes.
- Explain failed role checks through Mod setup. Older API grants can fall back to the active web account’s own channel role, with owner/channel validation and fresh checks before every native write.
- Keep Twitch’s moderator-capable poll manager and broader controls inside the channel. Supported WebView versions isolate each account’s panel and validate a saved web login before reuse.
- Cache successful display checks briefly and retain in-flight native submissions across sheet view recreation.

## 1.0.0-beta.9

- Integrate Xtra 2.60.10 download fixes by crackededed. Apply progress updates only while the downloads screen is started, retain a snapshot for each active download, and keep callbacks from touching a destroyed view.
- Keep only the latest completed stream-segment URL as the resume bookmark across all three network transports. Repair old bookmark metadata without deleting saved downloads or their byte/progress records.
- Update Android Gradle Plugin to 9.5.0 and KSP to 2.3.13, matching upstream; preserve the Gradle 9.8.2 wrapper.
- Include the previously tested channel tools: independent alerts without following, account-bound whisper history with older-message paging, detected moderator controls and guarded clip creation. See [setup and limits](docs/CHANNEL-TOOLS.md); background whisper alerts remain unfinished, and full Mod View/polls/predictions use Twitch browser panels.
- Keep the username-only channel bell fix and all existing pagination, full-tag filtering, account, playback, proxy, reward, gesture and transparent-chat behavior.

## 1.0.0-beta.8.4 (channel alert test candidate)

- Fix an inert notification bell on channel pages opened with only a username. Use the broadcaster ID returned by channel metadata, then load the saved alert state.
- Keep independent alerts separate from following. Show loading and storage-failure feedback instead of silently ignoring a bell tap; avoid duplicate follow-state lookups while metadata arrives.

## 1.0.0-beta.8.3 (history test candidate)

- Load existing Twitch whisper threads and paged older messages through the active account's web login. Verify the returned owner, participants and selected thread before importing data.
- Replace the local-only inbox with a lazy conversation/message list, earlier-message loading, refresh, visible login/loading errors and a persistent composer.
- Catch up on inbox history when reopened; keep foreground live receiving and an encrypted cache of the latest 500 messages per account.
- Reconcile submitted local sends with server history without duplicating messages, preserve deleted-message markers, and reject data from another account.
- Background whisper notifications remain unfinished. No real whisper is sent by automated checks.

## 1.0.0-beta.8.2 (test candidate)

- Detect the active account's moderator/broadcaster role before showing live-player or chat-message moderation controls.
- Remove free-form channel entry. The dashboard lists channels returned by Twitch and the account's own channel; context tools stay bound to the stream that opened them.
- Verify role again before every native moderation write, block unverified/revoked/other-channel access, and keep AutoMod events bound to the selected broadcaster.
- Clarify that the optional moderator setting controls visibility. Retain the immediate Whispers menu refresh.

## 1.0.0-beta.8.1 (test candidate)

- Refresh the existing browsing toolbar when returning from Settings so enabling Whispers immediately reveals its menu. Apply the same behavior to the moderator-tools toggle.
- Keep the existing browsing fragments, category snapshot and player session; no restart or account reset is needed.
- Add an isolated device regression for toggling both menu entries on the same nested toolbar and menu instances.

## 1.0.0-beta.8 (test candidate)

- Make channel alerts independent from following, retain an explicitly saved bell after unfollowing, and keep successful notification sources when another lookup fails.
- Add an optional active-account whisper inbox with foreground receiving, encrypted bounded local history, composing, privacy/permission guidance and an on/off setting. This initial preview did not retrieve older Twitch history; beta.8.3 adds that reader.
- Add moderator channel selection and native bans, timeouts, warnings, selected-message deletion, chat modes, announcements, AutoMod holds/settings/terms, unban requests and Shield controls. Confirm mutations and reject stale account sessions.
- Link the full Twitch Mod View and poll manager for polls, predictions and remaining tools, with a clear separate-browser-account notice.
- Add live clip creation for any permitted channel, with one-request protection, rotation retention and a validated Twitch editor link.
- Expand request/account/error regressions, independent-alert coverage and isolated account-free device fixtures. See [channel tools and candidate checks](docs/CHANNEL-TOOLS.md).

## 1.0.0-beta.7

- Incorporate Xtra 2.60.9's Helix `/timeout` fix: `30s`, `5m`, `2h` and `1d` are sent as numeric seconds. Plain seconds still work and an omitted duration still means ten minutes.
- Reject invalid, overflowing or out-of-range Helix timeout durations locally, keeping them separate from explicit permanent bans. Preserve the GraphQL route and account handling.
- Bring in LizenzFass78851's German translation improvements while retaining HexStream branding, resource cleanup and quantity-aware strings.
- Update the upstream dependencies and Gradle wrapper; add timeout parsing and moderation payload regressions alongside the existing pagination, filtering, proxy, low-delay and overlay suites.
- Retain transparent/docked chat, left/right placement, inline input, global rules/proxies, neutral defaults and all project credits.

## 1.0.0-beta.6

- Replace the floating chat window with a simple transparent fullscreen chat overlay: a full-height left/right chat column over the unchanged full-size game.
- Remove the floating header, move/resize controls and window positioning. Chat is hidden/shown with the existing player controls.
- Default background opacity to zero while retaining existing chosen opacity values; contrast and optional backdrop remain under Settings → Chat.
- Add a shared left/right preference for both transparent and original docked fullscreen chat.
- Keep the existing live-chat input, replies and emotes available inside the overlay, above keyboard/control insets. Show a sign-in hint when sending is unavailable.
- Preserve the existing chat session, portrait/minimize/PiP suppression, gestures, message authorization and ThystTV/Xtra/Unwanted Twitch credits.

## 1.0.0-beta.5

- Add floating fullscreen chat, adapting ThystTV's movable/resizable overlay and same-view reparenting approach, with credit to tzii (Simone Perini) and its contributors in About and the source documentation.
- Toggle floating chat from the landscape player menu or Settings → Chat. Move and resize with the handles, choose background opacity, and toggle high-contrast text without reconnecting chat.
- Keep the same chat fragment, message history and browsing/playback session. Hide the overlay in portrait, mini-player, PiP and audio/chat-only playback; dock it when opening input or replying.
- Store bounded normalized position/size globally so the window stays within the video after a viewport change. Include accessible move/reset and tap-to-resize actions.
- Retain existing brightness, volume and minimize gestures, show/hide chat controls, pagination, full-tag rules, accounts, global proxies and low-delay tuning.

## 1.0.0-beta.4

- Add a description and practical example beneath all 224 preference rows, with current picker/input values retained and explanations included in settings search.
- Group the main settings screen and distinguish playback URL presets from HTTP host/port proxies, low-delay overrides from advanced buffering, and the separate background/PiP controls.
- Add visible examples to filter switches, lists and import/export actions, plus guidance inside proxy and video-swap editors. Retain the detailed filter explanations.
- Keep filter scroll position and expanded details when changing a switch. Distinguish same-named actions in different settings-search sections.
- Let settings explanations wrap fully instead of cutting them off at a fixed line limit. Keep token, header and account-detail values out of summaries and search.
- Document the general backup's limits: saved-account vault and separate global filter/proxy storage require their own handling.
- Preserve all existing preference keys, defaults, choices, playback behavior, global rules and proxy lists.

## 1.0.0-beta.3

- Incorporate crackededed’s Xtra 2.60.8 fixes: updated channel-points context query, player status-bar attachment guards, and unlisted video-quality recovery.
- Use the updated points request for both HexStream’s rewards panel and the inherited bonus-points context, retaining active-account handling and redemption submission guards.
- Keep recoverable quality variants, normalize missing metadata, and prefer resolution, then frame rate, then bitrate when recovering an unlisted video; audio remains last.
- Add regression coverage for the outgoing points request, response compatibility and video-quality behavior, plus an isolated-device status-bar regression fixture.
- Keep category pagination, tag filtering, global settings, proxy presets and low-delay tuning unchanged.

## 1.0.0-beta.2

- Credit Unwanted Twitch by kwaschny and its contributors in the app’s About screen for the filtering workflow and compatible list format, alongside the existing Xtra attribution.
- Make both credits prominent on the repository page and expand the dedicated credits page.
- Link the Android app and HexStream Filter browser extension, including explicit list-transfer and compatibility instructions.
- Credits/documentation update; player, filtering and pagination behavior are unchanged.

## 1.0.0-beta.1

First public HexStream beta, based on Xtra 2.60.7.

### Browsing and filters

- Append-only category snapshots with broadcaster/login/stream alias deduplication.
- Repeated-cursor and no-progress detection, bounded recovery, and internal aggregation of thin or duplicate-heavy pages.
- Separate 100-item upstream metadata batches and 30-row Paging pages; lazy thumbnails.
- Preserve visible ordering and captured viewer counts until refresh; reset on category, sort, selected-tag or language changes.
- Retain API fallback order without weakening sort/tag/language semantics.
- Native global channel/category/title/tag filters using the complete tag list supplied by each supported response.
- Exact/contains/regex rules, field/creator/word exceptions, active-account follow exemptions, optional language and emoji controls.
- Recent blocking explanations, card actions, and Unwanted Twitch/full-app JSON import/export.
- Empty editable default filter lists and opt-in language/emoji restrictions.
- Atomic compiled-filter cache and targeted list updates.

### Playback and accounts

- Six global ordered Luminous/PerfProd playback presets, with custom editing and player fallback retained.
- Saved-account switching with encrypted credentials and notifications only for the active account.
- Default low-delay live ExoPlayer tuning and compatible Media3 LoadControl forwarding.
- Optional brightness/volume swipe controls alongside existing minimize/miniplayer gestures.
- Bonus chest claims and channel reward redemption with active-account checks, confirmation and duplicate-submit protection.
- Lifecycle, player recovery, link validation, updater and accessibility improvements.

### Identity and distribution

- HexStream name and custom loop icon, including adaptive/monochrome variants.
- In-app About with Xtra credits and source links.
- HexStream-specific release feed, including beta releases.
- Locally built optimized APK, public corresponding source and documentation under AGPL v3.

See [verification](docs/VERIFICATION.md) for checks and limits. This is a beta; Twitch service/API changes and device-specific behavior remain possible.
