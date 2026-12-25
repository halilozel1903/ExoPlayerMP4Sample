# ExoPlayer MP4 Sample

[![CI](https://github.com/halilozel1903/ExoPlayerMP4Sample/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/ExoPlayerMP4Sample/actions/workflows/ci.yml)

Plays an MP4 file from the web with ExoPlayer from Jetpack Media3 and Jetpack Compose.

## Screenshots

| Player | Faster playback |
| :---: | :---: |
| <img src="docs/screenshots/player.png" width="220" alt="Player"> | <img src="docs/screenshots/speed.png" width="220" alt="Faster playback"> |

The video is the trailer of [Sintel](https://durian.blender.org/), an open movie by the Blender Foundation (CC BY 3.0).

## What it shows

[`PlayerScreen`](app/src/main/java/com/halil/ozel/exoplayermp4sample/PlayerScreen.kt) has the whole player:

- It is created when the app becomes visible and released when it does not, and goes on at the same position
- A `MediaSession`, so the buttons of headphones and keyboards work
- Audio focus: it pauses for a phone call and when headphones are unplugged
- Playback speed from 0.5x to 2x
- Full screen when you turn the phone
- An error message with a button to try again

An MP4 file is one quality for everyone. For a stream that adapts to the connection, see [ExoPlayerDashSample](https://github.com/halilozel1903/ExoPlayerDashSample).

More about ExoPlayer, in Turkish: [ExoPlayer nedir?](https://medium.com/@halilozel1903/exoplayer-nedir-ccae84e9f115)

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/ExoPlayerMP4Sample.git
cd ExoPlayerMP4Sample
./gradlew installDebug
```

## Support

If this project helped you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
