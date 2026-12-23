# RW Launcher

An Android launcher project targeting ARM64 devices, with APK builds handled by GitHub Actions.

## Current build

The repository now contains the first Android app scaffold:
- Android application shell and launcher screen
- Alpha/Beta channel selector
- Minecraft version selector placeholder
- Java 17, 21 and 25 runtime selector placeholder
- GitHub Actions workflow for building and uploading a debug APK

**This first APK is not yet able to launch Minecraft.** The Play button is deliberately disabled until the actual game engine, runtime and launch pipeline are integrated.

## Roadmap to playable Minecraft

RW Launcher needs all of these pieces before it can launch Minecraft Java:
1. Import and adapt the MojoLauncher Android game engine and its native components.
2. Connect the engine's Ely.by/Authlib-Injector account flow; Microsoft login is intentionally deferred.
3. Preserve offline profiles for single-player and offline-mode servers.
4. Verify ARM64 Java runtimes and version compatibility against the selected Minecraft version.
5. Connect game lifecycle, logs, touch controls and foreground session handling.

MojoLauncher (based on PojavLauncher) is the intended game engine. Its source must be imported and built as a real Android project before RW Launcher can launch Minecraft. The current RW app is still a UI scaffold; no playable engine is integrated yet.

## Discord Rich Presence

Planned activity text: **Playing Minecraft through RW Launcher**.

Presence should start only when a Minecraft session is actually running, continue while the game is backgrounded where Android permits, and clear when the session ends or the user disables it. Android Rich Presence requires the Discord app to be installed and signed in, plus a registered Discord Application ID. See the [Discord Rich Presence documentation](https://discord.com/developers/docs/discord-social-sdk/development-guides/setting-rich-presence).

## Build APK

1. Open the **Actions** tab.
2. Select **Build RW Launcher APK**.
3. Run the workflow with **Run workflow**, or push a commit to `main`.
4. Open the completed workflow run and download the `RW-Launcher-debug-APK` artifact.

The JDK used to build the Android app is Java 17. The Java 17/21/25 choices in the UI are planned game runtimes; they are not bundled or installed by this starter APK.

## Target

- Android
- ARM64 (64-bit)
- Package: `com.rwlauncher`

## Account options

The Accounts page now presents three account types:
- **Microsoft:** intentionally deferred; do not show or attempt Microsoft sign-in until the user asks to add it back.
- **Ely.by:** planned through MojoLauncher's Authlib-Injector integration. The current screen is not yet connected to a working game session. See the [official Ely.by Minecraft authentication documentation](https://docs.ely.by/en/minecraft-auth.html).
- **Offline:** local player profiles can be created and selected on-device. Offline profiles do not prove Minecraft ownership and can only join servers configured to allow offline-mode authentication.

Saved offline profile names are stored in the app's private preferences. No Microsoft or Ely.by passwords are collected by this scaffold.

## Authentication implementation status

- Ely.by: the standalone legacy HTTPS client is not connected to the UI or game session. Prefer the engine's Authlib-Injector/OAuth flow; the legacy `/auth` endpoints are documented but should not be assumed to remain the preferred method.
- Microsoft: intentionally deferred at the user's request. No Microsoft login UI or OAuth flow should be included until requested.
- Offline profiles: local names only; not a substitute for a licensed Microsoft account or an authenticated Ely.by session.

Ely.by API reference: https://docs.ely.by/en/minecraft-auth.html
