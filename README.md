# RW Launcher

RW Launcher is an Android Minecraft Java launcher project targeting ARM64 devices.

## Current integration work

- The engine/MojoLauncher Git submodule pins the upstream MojoLauncher source at commit 39baabb80d1c57ef0a45caec62a09c1292e0da16 on its v3_openjdk branch.
- MojoLauncher is based on PojavLauncher and provides the Android Minecraft Java launch engine, graphics/native components, and mod-loader support.
- The upstream project is licensed under LGPL-3.0. Its license and notices remain with the upstream source; modifications and redistribution must comply with that license.
- GitHub Actions workflow **Build MojoLauncher engine APK** builds an upstream engine debug APK as an integration check and uploads it as an artifact.

**Important:** This is the first engine-source integration step, not a finished RW-branded launcher. The validation APK currently uses upstream MojoLauncher branding. The RW UI, account/session hand-off, and engine integration still need to be merged and tested. No playable RW Launcher APK is claimed yet.

## RW Launcher requirements

- Landscape-only interface with navigation on the left.
- Offline and Ely.by account options for now. Microsoft sign-in is deferred until the user asks to add it back.
- Alpha and Beta release channels.
- ARM64 Android support.
- Java 17, 21 and 25 runtimes only where the selected Minecraft version and engine support them; these are not all bundled by this source integration.
- Discord Rich Presence: “Playing Minecraft through RW Launcher”, enabled only during a real game session and with an on/off setting. Android may stop background work; force-stop persistence cannot be guaranteed.

## Build the engine validation APK

1. Open the **Actions** tab in this repository.
2. Select **Build MojoLauncher engine APK**.
3. Run the workflow on branch engine/mojolauncher-base (or push a commit to that branch).
4. Download the artifact named **RW-MojoLauncher-engine-validation** from the completed run.

This artifact is an upstream engine validation build, not yet the finished RW Launcher.

## Source and licensing

- Upstream source: https://github.com/MojoLauncher/MojoLauncher
- Pinned upstream revision: 39baabb80d1c57ef0a45caec62a09c1292e0da16
- MojoLauncher license: LGPL-3.0 (see engine/MojoLauncher/LICENSE).
- MojoLauncher credits Authlib-Injector for Ely.by authentication. RW still needs its account/session UI connected to the engine.
