# Android Firebase Data Board

An Android/Kotlin message board prototype that writes short text entries to Firebase Realtime Database and displays live updates.

## What it does

- Accepts a text entry and assigns it a Firebase push ID and local timestamp.
- Stores entries below the `userData` database node.
- Listens continuously for database changes.
- Displays entry content in newest-first order.

There is no authentication, editing, deletion, pagination, or offline conflict handling in the current version.

## Technology

- Kotlin and Android Views
- View Binding
- Firebase Realtime Database
- Android Gradle Plugin 8.8.2
- Minimum Android SDK 28; compile/target SDK 35

## Firebase setup

The original Firebase configuration was excluded because it contained a project API key. Register an Android app in Firebase with package name `com.world.send_data_to_firebase`, configure Realtime Database and appropriate security rules, download `google-services.json`, and place it in `app/`.

`app/google-services.example.json` is a non-secret structural example only.

## Run and test

After adding your Firebase configuration, open the project in Android Studio and run the `app` configuration.

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a non-secret placeholder configuration.
