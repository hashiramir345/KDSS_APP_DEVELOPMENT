# KDSS Kahuta: Project Submission (v2.1)

### Native Android School Portal

**View. Search. Learn. Evaluate.**

A native Android school portal built with Java and XML (package `com.kdss.portal`), featuring role-based dashboards, local attendance and exam records, global search, and a local evaluation mode for academic review.

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk&logoColor=white)
![XML](https://img.shields.io/badge/UI-Native%20XML-0A2540)
![AGP](https://img.shields.io/badge/AGP-8.7.3-blue)
![Gradle](https://img.shields.io/badge/Gradle-8.9-02303A?logo=gradle&logoColor=white)
![Compile SDK](https://img.shields.io/badge/Compile%20SDK-35-blue)
![Status](https://img.shields.io/badge/Build-Not%20Verified-orange)

---

## Table of Contents

1. [Open and Build](#1-open-and-build)
2. [Project Evaluation Accounts](#2-project-evaluation-accounts)
3. [Design](#3-design)
4. [Functionality](#4-functionality)
5. [Technical Scope and Limitations](#5-technical-scope-and-limitations)
6. [Verification](#6-verification)

---

## 1. Open and Build

### Prerequisites

| Requirement | Version / Note |
|---|---|
| IDE | Android Studio |
| Gradle JDK | JDK 17 |
| Android SDK Platform | 35 |
| Android SDK Build-Tools | Install via SDK Manager |
| Android Gradle Plugin | 8.7.3 |
| Gradle | 8.9 |
| Internet | Required for Maven dependency downloads |

### Steps

1. Extract the ZIP and open `KDSS_Kahuta` (the folder containing `settings.gradle.kts`) using **Android Studio > File > Open**.
2. Set the Gradle JDK to **JDK 17**.
3. Install **Android SDK Platform 35** and **Android SDK Build-Tools** using SDK Manager. Allow Maven dependency downloads.
4. Sync Gradle.
5. Build the APK using one of the options below.

> **Gradle wrapper note:** The supplied source archive did not contain Gradle wrapper scripts or JAR. If needed, select an installed Gradle 8.9 distribution in Android Studio, or use a locally installed Gradle 8.9 and run the following from the project directory:
>
> ```
> gradle wrapper --gradle-version 8.9
> ```

### Build Options

| Method | Command / Path |
|---|---|
| Android Studio | **Build > Generate App Bundles or APKs > Generate APKs** (menu wording may vary by version) |
| Windows terminal (after creating the wrapper) | `gradlew.bat assembleDebug` |

**APK output location (after a successful build):**

```
app/build/outputs/apk/debug/app-debug.apk
```

Install on a device that permits installation of locally built applications.

---

## 2. Project Evaluation Accounts

> These are **local project-only accounts**, not real school accounts. Do not use real school credentials or confidential student information.

| Role | Campus ID | Password |
|---|---|---|
| Student | `STU-101` | `student123` |
| Parent | `parent` | `parent123` |
| Teacher | `TCH-201` | `teacher123` |
| Admin | `ADM-001` | `admin123` |
| Guest | Not required | Not required |

- For the approved attendance/dashboard view, select **Student** and use the Student credentials.
- Guest access intentionally excludes private academic records.

---

## 3. Design

**Approved reference dashboard:**

| Element | Description |
|---|---|
| Header | Unified rounded navy header |
| Branding | Original school logo |
| Search | White global search bar |
| Greeting | Personalized greeting |
| Slogan | Gold-accented slogan |
| Attendance | Circular attendance ring |
| Shortcuts | Responsive shortcut grid |
| Navigation | Rounded bottom navigation with selected-tab highlight |

---

## 4. Functionality

| Feature | Description |
|---|---|
| Global Search | Search across permitted local modules, notices, events, and subjects, with history and direct navigation |
| Navigation | Native Android activity back stack |
| Back Handling | AndroidX back callback for unsaved changes |
| Refresh | Pull-to-refresh |
| Directory | Swipeable directory tabs |
| Attendance | Local attendance records with consistent term/calendar totals |
| Academics | Exam results, resources, and timed quiz |
| Drafts | Local message and admission drafts |
| Publishing | Notice and event publishing on the device |
| Documents | Image document picker |
| Export | Text export and share |
| Legacy Tools | Existing staff/student tools and original branding retained |
| AI | Disabled without a school-authorized server |

> To test edge swipes, enable **gesture navigation** in Android system settings.

---

## 5. Technical Scope and Limitations

> **Submission status:** This is the revised submission source, **not** an APK that has been compiled and tested in this environment.

- No live school backend or production accounts were supplied.
- The existing local accounts and illustrative school records are retained for **academic evaluation only**.
- Client-side role filtering is **not** a production security boundary.
- Local drafts are not transmitted, and published content remains on the device.
- Do **not** deploy with real student data.

### Requires Additional Implementation / Configuration

- Real authentication
- Server-enforced authorization
- Live chat
- Push notifications
- School-approved content
- Official PDFs
- Complete administrative CRUD
- Verified school contact details

### Environment Limitations

- The Android SDK and Gradle were unavailable in the current environment.
- **Not verified:** Android compilation, runtime rendering, native gesture behaviour, installation, and 16 KB page-size compatibility.
- No native libraries were intentionally added. Verify the final APK and any transitive native libraries on a compatible device.
- Earlier voice messages could not be reliably transcribed. The confirmed global search and system Back requirements are implemented in source.

---

## 6. Verification

See `VERIFICATION.md` for the exact checks performed.

---

**KDSS Kahuta v2.1**
*Native Android School Portal for Academic Evaluation.*
