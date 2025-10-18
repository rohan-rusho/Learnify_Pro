# Learnify Pro

**Learn Something New Every Day.**

Learnify Pro is a professionally designed, offline-first Android application built to deliver a simple and engaging micro-learning experience. The app provides users with daily facts across various categories, a robust quiz system, and progress tracking, all while working completely offline.

---

## Features

*   **Daily Fact Delivery**: Displays a list of facts on the home screen, with the ability to load more as the user scrolls.
*   **Interactive Search**: A functional search bar allows users to filter facts by title, category, or description in real-time, with a clear button for ease of use.
*   **Detailed Fact View**: Each fact has a dedicated detail screen with a full, scrollable description.
*   **Favorites System**: Users can save their favorite facts for later viewing on a dedicated "Favorites" screen.
*   **Category-Based Quizzes**:
    *   A central quiz hub allows users to choose a quiz from different categories (Science, Tech, History, etc.).
    *   Quizzes feature multiple questions related to the chosen category.
    *   The quiz progresses automatically after each answer, without getting stuck on wrong attempts.
*   **Professional Quiz Results**: At the end of each quiz, a detailed results screen appears, showing the number of correct, wrong, and total questions, complete with a celebratory confetti animation.
*   **Comprehensive Progress Tracking**:
    *   The progress screen features a circular progress bar to visualize the percentage of total facts learned.
    *   It includes a detailed, dynamic breakdown of points earned from reading facts and completing quizzes, categorized for clarity.
*   **User Profile & Data Management**:
    *   Users can save their name and age in the "About" section.
    *   A "Reset All Data" button allows users to clear all their progress and saved data, with a confirmation dialog to prevent accidental loss.
*   **Polished & Professional UI**:
    *   **Branded Splash Screen**: A professional splash screen with a logo, title, and slogan creates a great first impression.
    *   **Consistent Navigation**: A back arrow is present on all secondary screens for intuitive navigation.
    *   **Modern Design**: The app uses `MaterialCardView` and other modern components for a clean, elevated, and user-friendly interface.

---

## Technology Stack

*   **Language**: Java
*   **UI**: XML (Extensible Markup Language)
*   **Architecture**: Activity-based structure
*   **Core Components**:
    *   `RecyclerView` with `ConcatAdapter` for efficient, dynamic lists.
    *   `SharedPreferences` for all local data persistence (no databases or online accounts).
    *   `Material Components` for modern and professional UI elements.
*   **Libraries**:
    *   `Lottie` for the splash screen animation.
    *   `CircleProgress` for the visual progress bar.
    *   `Konfetti` for the quiz completion celebration.

---

## How to Run the Project

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/your-username/LearnifyPro.git
    ```
2.  **Open in Android Studio**:
    *   Launch Android Studio.
    *   Select **File > Open** and navigate to the cloned project directory.
3.  **Sync Gradle**:
    *   Allow Android Studio to automatically sync the project with the Gradle files. This will download all the necessary dependencies.
4.  **Run the App**:
    *   Select an emulator or connect a physical device.
    *   Click the **Run** button (▶) or use the shortcut `Shift + F10`.

