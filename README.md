# Wortwechsel

Wortwechsel is an Android app designed to help you start good conversations. Take a question card and start talking with someone, a group, or people from other cultures. Questions are stored locally, so an account or internet connection is not required.

[Source repository](https://github.com/marcelharing/wortwechsel) · [Issue tracker](https://github.com/marcelharing/wortwechsel/issues)

## Features:

- For two people: conversation decks for getting to know each other, deep conversations, or having a good time together. For strangers, friends, or your date.
- Group: Funny, cheerful, and some perky conversation cards for groups. They have interactive questions, turn-taking, and optional participant names.
- Across Borders: Intercultural conversation decks to help you get to know people from other cultures and their everyday lives, across languages.

## Getting started

Use JDK 17 and Android SDK Platform 37.2 with Build Tools 36.0.0. To run the app, use a device or emulator running Android 8.0 (API 26) or newer.

Android Studio is optional. For command-line builds, set `JAVA_HOME` to your JDK 17 installation and `ANDROID_HOME` to your Android SDK location. Then use the Gradle wrapper:

```shell
# macOS / Linux
bash ./gradlew :app:assembleDebug
bash ./gradlew --no-daemon :app:testDebugUnitTest :app:lintRelease :app:assembleRelease
```

```powershell
# Windows
.\gradlew.bat :app:assembleDebug
.\gradlew.bat --no-daemon :app:testDebugUnitTest :app:lintRelease :app:assembleRelease
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`; the unsigned release APK is in `app/build/outputs/apk/release/`. GitHub Actions runs the release checks on Linux and the instrumented tests on an API 35 emulator.

With an emulator or a test device connected, run `bash ./gradlew :app:connectedDebugAndroidTest` (Windows: `.\gradlew.bat :app:connectedDebugAndroidTest`) for the instrumented card-flow tests. Use a test device or emulator where the debug APK can be installed.

## Roadmap
- [] Improve tablet compatibility for wide-screen layouts

## Content and attribution

All questions are made exclusively for the app and may be reused under [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/) with the following exceptions:

The "Debatable Questions" deck includes selected statements from the [IBM Research Debate Speeches dataset](https://huggingface.co/datasets/ibm-research/debate_speeches), translated and adapted into questions. The dataset is licensed under [CDLA-Permissive-2.0](https://cdla.dev/permissive-2-0/); the full license is included in `app/src/main/res/raw/cdla_permissive_2_0.txt` and available on the deck page in the app.

The "Getting To Know You", "Would You Rather" and "This or That" decks include a selection from [Icebreaker questions by RetroLift (fun-retro.com), AIYUN](https://fun-retro.com/icebreaker-questions/download/), licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).

## Privacy

The app stores language and color preferences and the language selection for Across Borders on the device. Answers are not collected.

## License

The software and original Wortwechsel launcher icon are licensed under the [MIT License](LICENSE), copyright 2026 Wortwechsel. Third-party content, fonts and map data have their own licenses; see the attributions above, the map documentation and the license information in the app.
