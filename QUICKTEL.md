# QuickTel Android debug builds

QuickTel is an unofficial Telegram client. The regular debug build retains the upstream beta package ID and sample debug signing configuration so it can update earlier QuickTel test builds with the same signature. Do not use this key for production. See [README.md](README.md) for upstream requirements and [LICENSE](LICENSE) for licensing.

## Build for ARM phones

From the repository root with the Android SDK and JDK 17 configured, run

```sh
./gradlew --max-workers=4 -PquicktelSkipHuawei -PquicktelArmOnly \
  :TMessagesProj:testDebugUnitTest :TMessagesProj_App:assembleAfatDebug
```

The APK is at `TMessagesProj_App/build/outputs/apk/afat/debug/app.apk`. Both ARMv7 and ARM64 are packaged. Leave the existing Gradle and CMake caches in place. Omit the ARM property when all four architectures are required.

## Phone sign-in

The public test build uses the upstream sample API registration. Telegram can reject or rate-limit it. Obtain a separate application registration at [my.telegram.org](https://my.telegram.org/apps). Never send API details, phone numbers, login codes or login tokens in bug reports.

For a private GitHub repository, put `TELEGRAM_API_ID` and `TELEGRAM_API_HASH` in Actions secrets. Run **QuickTel debug** with **use_credentials** enabled once the workflow is on the default branch. The workflow refuses credentialed builds on public repositories. Anyone with the APK can recover embedded API credentials. Restrict access to the build and its artifacts.

For a local private build, set `QUICKTEL_DEBUG_RESOURCES` to an otherwise empty directory outside the checkout containing only a protected `quicktel-api.properties` file with the keys `id` and `hash`. The app packages this directory in the debug APK. Keep the directory, intermediates, and APK private.

On the phone, keep the test backend unchecked. Confirm the country code and number. If Telegram sends the code to another signed-in device, check that device. A timeout does not establish that the API registration was rejected. Check connectivity and proxy settings before retrying. Telegram decides which delivery methods are available.
