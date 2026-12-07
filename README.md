# CampusLife - COMPX202 Assignment One

Student ID: 20243007010

CampusLife is a small pocket guide to the University of Waikato. It is a Java Android
application (minimum SDK 24, Android 7.0) built with a single Activity plus one detail
Activity.

## Build and run

1. Open this folder in Android Studio.
2. Let Gradle sync (the wrapper downloads the required Gradle version).
3. Run the `app` configuration on an emulator or a device with API 24 or higher.

From the command line:

```
gradlew assembleDebug
```

## Assignment parts

| Part | What was done |
| --- | --- |
| A | Project `AssignmentOne` created as an Empty Views Activity, Java, minSdk 24, and pushed to GitHub. |
| B | Portrait home screen: banner image with the 40sp welcome title and a 2x2 grid of `ImageButton`s built with layout weights only. |
| C | App renamed to CampusLife, `green` / `light_green` colours, `button_selector.xml` state list and a launcher icon generated from the course logo. |
| D | `res/layout-land/activity_main.xml` puts the four buttons in a single row in landscape. |
| E | `android:onClick` on every button with a Toast handler for each category. |
| F | `DetailActivity` with a responsive icon + title header and a scrollable body. |
| G | Clicking a button starts `DetailActivity` with an explicit Intent that carries the category index (0-3). |
| H | `res/values/arrays.xml` holds the titles, contents and image names; `DetailActivity` reads them with the index and resolves the drawable with `getIdentifier()`, so there is no if/switch. |
| I | Code comments, consistent naming, resources extracted to `strings.xml` / `dimens.xml`, tidy layouts. |

## Project structure

```
app/src/main/java/com/example/assignmentone/
    MainActivity.java      home screen, four click handlers
    DetailActivity.java    reads the arrays with the received index
app/src/main/res/layout/activity_main.xml        portrait home screen
app/src/main/res/layout-land/activity_main.xml   landscape home screen
app/src/main/res/layout/activity_detail.xml      detail screen
app/src/main/res/drawable/                       course images + button selector
app/src/main/res/values/arrays.xml               course data arrays
```
