# Quiz App – Python True/False Quiz

A simple Android application built with **Java** that lets users answer a short Python knowledge quiz, check their score, open a website, and prepare an email from within the app.

## Overview

The app has a home screen with three options: start the quiz, open Google in a browser, or compose an email using an installed email application. The quiz contains five True/False questions covering basic Python concepts.

## Features

- **Python quiz:** Answer five True/False questions about Python syntax and language concepts.
- **Score calculation:** Each correct answer is worth 10 points, for a maximum score of 50.
- **Instant result:** Tap the Result button to see your score in a Toast message.
- **Open website:** Launch Google using the device's browser.
- **Compose email:** Enter a recipient, subject, and message, then choose an installed email client to continue.
- **Simple Android UI:** Built with native Android views and XML layouts.

## Tech Stack

- **Language:** Java
- **Platform:** Android
- **UI:** XML layouts, Android Views, ConstraintLayout, ScrollView, RadioGroup, and RadioButton
- **Build system:** Gradle
- **Android Gradle Plugin:** 7.4.1
- **Compile SDK:** 33
- **Minimum SDK:** 24 (Android 7.0)
- **Target SDK:** 33

## Project Structure

```text
Quiz-app/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/practiceset4/
│   │   │   ├── MainActivity.java       # Home screen and navigation
│   │   │   ├── MainActivity2.java      # Quiz and score calculation
│   │   │   └── MainActivity3.java      # Email composition screen
│   │   ├── res/
│   │   │   ├── drawable/               # App image assets
│   │   │   ├── layout/                 # XML screen layouts
│   │   │   └── values/                 # App strings, colors, and themes
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
├── gradle/
└── gradlew
```

## Getting Started

### Prerequisites

- Android Studio
- Android SDK (API 33 or a compatible SDK installation)
- JDK compatible with the project's Gradle setup

### Run the project

1. Clone the repository:

   ```bash
   git clone https://github.com/Rajvi-19/Quiz-app.git
   ```

2. Open the project folder in Android Studio.
3. Allow Android Studio to sync the Gradle project and download the required dependencies.
4. Connect an Android device with USB debugging enabled, or create an Android Virtual Device (AVD).
5. Click **Run** in Android Studio to build and launch the app.

## How to Use

1. Launch the app to view the home screen.
2. Tap **Quiz** to open the Python True/False quiz.
3. Select an answer for each of the five questions.
4. Tap **Result** to display your score. Each correct answer adds 10 points.
5. Return to the home screen and tap **Open** to launch Google in your browser.
6. Tap **EMail**, fill in the recipient, subject, and message, then choose an email app from the Android chooser.

## Quiz Topics

The quiz currently covers:

- Python string concatenation
- Valid Python variable names
- String mutability
- The `else` clause with a `for` loop
- List mutability

## Notes

- The quiz currently contains five fixed questions; the questions and answer key are defined in `MainActivity2.java`.
- The email feature opens an installed email client. The app does not send email directly or store email credentials.
- The website shortcut currently opens `https://www.google.com`.

## Future Improvements

- Add more questions and multiple quiz categories.
- Show a dedicated score screen with correct and incorrect answers.
- Validate that all questions have been answered before calculating the score.
- Add a restart option and track previous scores.
- Improve responsive layouts for different screen sizes.

## Author

**Rajvi Andhariya**

GitHub: [Rajvi-19](https://github.com/Rajvi-19)

---

If you find this project useful, feel free to explore the repository and share your feedback.
