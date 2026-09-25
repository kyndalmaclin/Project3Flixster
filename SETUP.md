# Flixster+ Part 1: Setup

## 1. Internet permission
In `app/src/main/AndroidManifest.xml`, add this **above** the `<application>` tag:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

## 2. Dependencies
In `app/build.gradle` (Groovy) add to `dependencies { }`:

```groovy
implementation 'com.codepath.libraries:asynchttpclient:2.2.0'
implementation 'com.github.bumptech.glide:glide:4.16.0'
implementation 'com.google.code.gson:gson:2.10.1'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
```

If your file is `build.gradle.kts`, use parentheses and double quotes:

```kotlin
implementation("com.codepath.libraries:asynchttpclient:2.2.0")
implementation("com.github.bumptech.glide:glide:4.16.0")
implementation("com.google.code.gson:gson:2.10.1")
implementation("androidx.recyclerview:recyclerview:1.3.2")
```

Make sure `mavenCentral()` is listed under repositories, then click **Sync Now**.

## 3. Files
Copy these into your project (change the `package` line at the top of each .kt file to match yours):

| File | Goes in |
|---|---|
| Movie.kt | app/src/main/java/<your package>/ |
| MovieAdapter.kt | app/src/main/java/<your package>/ |
| MainActivity.kt | app/src/main/java/<your package>/ (replace existing) |
| activity_main.xml | app/src/main/res/layout/ (replace existing) |
| item_movie.xml | app/src/main/res/layout/ (new) |

## 4. Before you submit
- Fill in the README template (add a GIF or screenshot of the app running).
- Push to GitHub and submit through the Submit button on CodePath.
