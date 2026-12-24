# Third-party notices

Torream is distributed under the GNU General Public License v3.0 (see [LICENSE](LICENSE)).
It includes, links to, or is partly derived from the projects below. Each remains under its
own licence and copyright. This list covers the main components and may not be exhaustive.

| Project | Used for |
|---|---|
| [mpv](https://github.com/mpv-player/mpv) | Playback engine (`libmpv.so`) |
| [FFmpeg](https://ffmpeg.org) | Decoding and demuxing; built with `--enable-gpl --enable-version3`, so GPL v3 or later |
| [mpv-android](https://github.com/mpv-android/mpv-android) | JNI layer, player integration and native build scripts |
| [LibreTorrent](https://github.com/proninyaroslav/libretorrent) | Reference for the torrent session, download and streaming design |
| [CloudStream](https://github.com/recloudstream/cloudstream) | Parts of the in-app updater and package installer |
| [Tachiyomi](https://github.com/tachiyomiorg/tachiyomi) | DNS-over-HTTPS providers |
| [VLC for Android](https://github.com/videolan/vlc-android) | Resource arrays |
| [ColorPicker](https://github.com/jaredrummler/ColorPicker) | Colour picker UI (Apache-2.0) |
| [libtorrent4j](https://github.com/aldenml/libtorrent4j) | BitTorrent engine bindings |
| libass, dav1d, libplacebo, Lua, FreeType, FriBidi, HarfBuzz, libunibreak, Mbed TLS | Native dependencies of mpv and FFmpeg |

Other libraries are declared in [`app/build.gradle.kts`](app/build.gradle.kts). The
advertising, Firebase and Google Play SDKs listed there are proprietary, are not covered by
this project's licence, and are downloaded at build time rather than stored here. Building with
`-PnoAds` leaves out the advertising SDKs, but not Firebase, Google Cast or Google Play libraries.

Native build recipes and pinned versions are in [`buildscripts/`](buildscripts/).
If an attribution is missing or wrong, please open an issue.
