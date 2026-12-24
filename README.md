<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Firebase Data Board: An Android/Kotlin message board prototype that writes short text entries to Firebase Realtime Database and displays live updates.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3ddc84?logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7f52ff?logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Firebase-6e7681?logo=firebase&logoColor=white" alt="Firebase">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a>
</p>

An Android/Kotlin message board prototype that writes short text entries to Firebase Realtime Database and displays live updates.

## See it in action

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/empty.png" width="240" alt="Start: A text box, a send button and a space for messages."></td>
    <td align="center" width="50%"><img src="docs/screenshots/typed.png" width="240" alt="Write a message: Tapping the button sends the text to Firebase."></td>
  </tr>
  <tr>
    <td align="center"><b>Start.</b> A text box, a send button and a space for messages.</td>
    <td align="center"><b>Write a message.</b> Tapping the button sends the text to Firebase.</td>
  </tr>
</table>

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real app, running on an Android emulator.
- These builds use the placeholder Firebase settings, so the pictures show the screens only. Signing in and live data need your own Firebase project.

</details>

## Main features

- Accepts a text entry and assigns it a Firebase push ID and local timestamp.
- Stores entries below the `userData` database node.
- Listens continuously for database changes.
- Displays entry content in newest-first order.

There is no authentication, editing, deletion, pagination, or offline conflict handling in the current version.

## Build and run

### Firebase setup

The original Firebase configuration was excluded because it contained a project API key. Register an Android app in Firebase with package name `com.world.send_data_to_firebase`, configure Realtime Database and appropriate security rules, download `google-services.json`, and place it in `app/`.

`app/google-services.example.json` is a non-secret structural example only.

### Run and test

After adding your Firebase configuration, open the project in Android Studio and run the `app` configuration.

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a non-secret placeholder configuration.

<details>
<summary><b>Technical notes</b></summary>

### Technology

- Kotlin and Android Views
- View Binding
- Firebase Realtime Database
- Android Gradle Plugin 8.8.2
- Minimum Android SDK 28; compile/target SDK 35

</details>
