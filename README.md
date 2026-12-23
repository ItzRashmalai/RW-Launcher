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
1. Microsoft/Minecraft account authentication.
2. Minecraft version manifest parsing and downloading of client jars, libraries and assets.
3. Android-compatible ARM64 Java runtimes, with version compatibility checks.
4. An Android graphics/window/input bridge and compatible LWJGL implementation.
5. Game argument construction, process lifecycle, logs and crash reporting.
6. A foreground session service so game-session state can survive launcher backgrounding.

The established PojavLauncher project is archived; its successor is Amethyst-Android. We will evaluate its current code and licenses rather than pretending a normal desktop Java runtime can run Minecraft directly on Android.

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
- **Microsoft:** sign-in UI is present, but Microsoft OAuth, Xbox/Minecraft token exchange and game ownership checks are not implemented yet.
- **Ely.by:** sign-in UI is present, but Ely.by authentication and game session integration are not implemented yet. See the [official Ely.by Minecraft authentication documentation](https://docs.ely.by/en/minecraft-auth.html).
- **Offline:** local player profiles can be created and selected on-device. Offline profiles do not prove Minecraft ownership and can only join servers configured to allow offline-mode authentication.

Saved offline profile names are stored in the app's private preferences. No Microsoft or Ely.by passwords are collected by this scaffold.

## Authentication implementation status

- Ely.by: an HTTPS authentication client has been added. It sends credentials only to `authserver.ely.by`, does not save the password, and encrypts the returned access token with Android Keystore. The app UI and Minecraft session integration still need to be connected and tested.
- Microsoft: not implemented. A registered public OAuth client ID is required, followed by Microsoft/Xbox Live/Minecraft Services token exchange and entitlement verification. No client secret should be embedded in the APK.
- Offline profiles: local names only; not a substitute for a licensed Microsoft account or an authenticated Ely.by session.

Ely.by API reference: https://docs.ely.by/en/minecraft-auth.html
