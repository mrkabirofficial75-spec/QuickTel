# Quick Tel Android debug builds

Quick Tel is an unofficial Telegram client. The regular debug build retains the upstream beta package ID and sample debug signing configuration so it can update earlier Quick Tel test builds with the same signature. Do not use this key for production. See [README.md](README.md) for upstream requirements and [LICENSE](LICENSE) for licensing.

## Build for ARM phones

From the repository root with the Android SDK and JDK 17 configured, run

```sh
./gradlew --max-workers=4 -PquicktelSkipHuawei -PquicktelArmOnly \
  :TMessagesProj:testDebugUnitTest :TMessagesProj_App:assembleAfatDebug
```

The APK is at `TMessagesProj_App/build/outputs/apk/afat/debug/app.apk`. Both ARMv7 and ARM64 are packaged. Leave the existing Gradle and CMake caches in place. Omit the ARM property when all four architectures are required.

## Phone sign-in

A private build requires its own [Telegram application registration](https://my.telegram.org/apps). No sample registration is used. Never include API details, phone numbers, login codes or login tokens in reports.

On the dedicated branch the workflow reads TELEGRAM_API_ID and TELEGRAM_API_HASH from Actions secrets. Only the encrypted CMS package is uploaded. Supply a fresh public recipient certificate for each delivery and keep its corresponding private key outside the checkout. Verify the signature and checksum after decryption and delete the temporary artifact. Anyone with the decrypted APK can extract the registration. Do not redistribute it.

The login screen uses the production service. Telegram determines available delivery methods. Check other signed-in devices for the code before retrying.
