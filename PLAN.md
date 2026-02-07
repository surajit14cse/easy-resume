# ResumeCraft - Android Project Plan

## 1. Executive Summary
**Goal:** Build "ResumeCraft," a native Android application that allows users to create professional resumes.
**Platform:** Android (Min SDK 29 / Android 10+)
**Core Philosophy:** "The User First" - Native performance, Material Design 3, and seamless offline/online sync.

## 2. Design Strategy (Native Android)
*   **Visual Language:**
    *   **Design System:** Material Design 3 (Material You).
    *   **Palette:** Deep Navy (Primary), Clean White (Surface), Action Blue (Accent).
    *   **UI Components:** Native Jetpack Compose widgets (Cards, Scaffolds, FloatingActionButtons).
*   **Signature Experience:**
    *   **Canvas:** `androidx.compose.ui.graphics` for low-latency drawing.
    *   **Smoothing:** Bézier curve interpolation for natural ink feel.

## 3. Functional Requirements
### Must-Haves (Phase 1)
*   **UI:** Native Compose Screens (Home, Editor, Preview).
*   **Data:** Room Database (Local) + Firebase Firestore (Cloud Sync).
*   **Media:** CameraX integration for profile photos.
*   **Signature:** Custom Canvas Composable.
*   **Export:** Native PDF Document generation (`android.graphics.pdf.PdfDocument`).

## 4. Proposed Technical Stack
*   **Language:** Kotlin
*   **UI Toolkit:** Jetpack Compose (BOM 2024.x)
*   **Architecture:** MVVM (Model-View-ViewModel) + Clean Architecture
*   **Dependency Injection:** Hilt
*   **Async:** Coroutines + Flow
*   **Local Storage:** Room
*   **Backend:** Firebase SDK (Auth, Firestore, Storage)
*   **Navigation:** Jetpack Navigation Compose

## 5. Implementation Roadmap

### Phase 1: Project Scaffolding
*   [x] Create Android project structure (`app/src/main/java`, `build.gradle.kts`).
*   [x] Configure dependencies (Compose, Firebase, Room, Hilt).
*   [x] Set up `AndroidManifest.xml`.

### Phase 2: Core UI & Navigation
*   [x] Implement `NavHost` and Route definitions.
*   [x] Create `MainActivity` with Compose entry point.
*   [x] Build reusable UI components (ResumeCard, TextField, PrimaryButton).

### Phase 3: Feature Implementation
*   **Personal Details:** Data classes and Input Forms.
*   **Signature Pad:** Custom Composable for drawing.
*   **Image Handling:** CameraX or Photo Picker integration.

### Phase 4: Data & Logic
*   **Repository Pattern:** Abstracting Data Sources (Room/Firebase).
*   **PDF Generation:** Native Android PDF generation logic.

### Phase 5: Polish
*   **Theming:** Dark/Light mode support.
*   **Performance:** Profile with Layout Inspector (User to perform in Android Studio).

## 6. Status Update (February 8, 2026)
*   **Project Scaffolding Complete:** Hilt, Compose, Room, and Firebase dependencies are configured. `ResumeCraftApplication` and `MainActivity` are set up.
*   **Navigation Implemented:** `ResumeCraftNavHost` is in place with routes for Home, Editor, and Preview.
*   **UI Components:** Created `ResumeCard`, `PrimaryButton`, and `StandardTextField`.
*   **Screens:** Implemented `HomeScreen` as the entry point.
