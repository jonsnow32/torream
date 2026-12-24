# Torream

A video and media player for Android phones, tablets and Android TV, built on
[mpv](https://mpv.io). It plays local files, network shares, direct stream URLs and torrents
in one app.

[Get it on Google Play](https://play.google.com/store/apps/details?id=cloud.streamless.torream) ·
[Releases](https://github.com/jonsnow32/torream/releases) ·
[Report an issue](https://github.com/jonsnow32/torream/issues)

<p>
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1_browse_media.png" width="200" alt="Media library">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/4_full_mpv_player.png" width="200" alt="Player">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2_stream_any_link.png" width="200" alt="Streaming from a link">
</p>

## Features

- **Playback:** the formats supported by mpv and FFmpeg, with hardware decoding through MediaCodec
- **Subtitles:** SRT, ASS/SSA and VTT, with timing and style controls
- **Streaming:** HTTP, HLS and DASH URLs, plus SMB and FTP shares
- **Torrents:** playback while the download is still in progress
- **Casting:** Chromecast and FCast
- **Downloads:** HTTP, HLS and torrent
- **Everyday use:** picture-in-picture, background audio, equalizer, gestures and D-pad navigation

Torream does not host or provide any content. Use it only with media you have the right to access.

## Build

Requires JDK 21 and the Android SDK. Prebuilt native libraries are included, so the NDK is
only needed if you want to rebuild them.

```bash
git clone https://github.com/jonsnow32/torream.git
cd torream
./gradlew assembleArm64Debug            # debug APK for arm64
./gradlew testUniversalDebugUnitTest    # unit tests
./gradlew lintUniversalDebug            # lint
./build-all-releases.sh                 # release APKs (needs signing config)
```

### Ads

Builds contain no ad SDKs by default. Adding `-Pads` to a Gradle command includes the AdMob,
ironSource, AppLovin, Unity and Vungle SDKs. They are proprietary and may not be compatible
with the GPL, so check the licensing before distributing such a build.

The default build still uses Firebase, Google Cast and Google Play libraries, which are proprietary.
Code that calls the ad SDKs lives in `app/src/ads`; its ad-free counterpart is in `app/src/noads`.

### Native libraries and 16 KB pages

mpv, FFmpeg and their dependencies are built by the scripts in [`buildscripts/`](buildscripts/).
Use NDK r28 (the version pinned there) and test on a device or emulator with 16 KB memory
pages when you change them.

## Contributing

Bug reports and pull requests are welcome. For a bug, include your device, Android version and
steps to reproduce. For a larger change, please open an issue first. Run the unit tests and
lint before sending a pull request. Contributions are accepted under the project's licence.

## Maintainer notes: Play Store release notes

Release notes ("What's new") live at `fastlane/metadata/android/<locale>/changelogs/<versionCode>.txt`
(max 500 characters per file). `supply`/`upload_to_play_store` picks the file matching the AAB's
`versionCode` automatically on `upload_internal` and `deploy_production`.

To update the release notes on a track without rebuilding or re-uploading the AAB:

```bash
PLAY_KEY_FILE=/path/to/service-account.json bundle exec fastlane update_changelog track:production version_code:106
```

`track` defaults to `internal`. Pass `version_code` when the target track has more than one active
release (e.g. a draft alongside a live release) so fastlane knows which one to update.

## License

Torream is licensed under the [GNU General Public License v3.0](LICENSE).
See [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for third-party components, including
proprietary SDKs that the licence does not cover.
