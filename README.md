# 📱 Android UI/UX Design Assignments

### 🚀 Overview
This repository contains a collection of Android applications developed to explore fundamental and advanced principles of **User Interface (UI)** and **User Experience (UX)** design. The projects demonstrate a progression from static layout management and local persistence to dynamic, data-driven applications utilizing modern architectural patterns.

---

### 📅 Project 1: Daily Routine & Schedule Manager
A specialized productivity tool designed with a focus on **accessibility** and **habit tracking**. This application helps users manage daily essentials like medication, hydration, and appointments through a clean, high-contrast interface.

**Key UI/UX Features:**
* **Card-Based Layout:** Utilizes `RecyclerView` with custom `CardView` items to present tasks clearly, reducing cognitive load.
* **Interactive Scheduling:** Integrated `TimePickerDialog` allows for intuitive time selection and customization of the daily routine.
* **Visual Feedback:** Real-time progress tracking through checkboxes and adapters that update the UI state instantly.
* **Local Persistence:** Uses `SharedPreferences` to ensure user-defined schedules remain consistent across app restarts.

---

### 🐕 Project 2: Dog Breed Explorer (MVVM & API)
An advanced, dynamic application that interfaces with a REST API to provide an immersive browsing experience. This project shifts focus toward **asynchronous data handling** and **state-driven UI**.


**Key UI/UX Features:**
* **MVVM Architecture:** Implemented using `ViewModel` and `LiveData` to separate business logic from the UI, ensuring the interface remains responsive during network calls.
* **Dynamic Image Loading:** Utilizes the **Glide** library for efficient image caching and smooth rendering of high-resolution content.
* **State Management:** Features dedicated loading spinners (`ProgressBar`) and "Empty State" text to provide clear user feedback during API fetches.
* **Interactive Gestures:** * **Long-Click Context Menus:** Allows users to add specific images to a "Favorites" list.
    * **Pagination:** A "Load More" implementation to handle large datasets without compromising performance.
* **Navigation Safety:** Custom back-button logic with `AlertDialog` confirmation to prevent accidental data loss or navigation.

---

### 🛠️ Technical Stack & Concepts
* **Language:** Kotlin
* **Architecture:** Model-View-ViewModel (MVVM), Observer Pattern.
* **Networking:** Retrofit 2 & OkHttp (for Dog API communication).
* **Persistence:** SharedPreferences (Local settings and Favorites management).
* **Image Processing:** Glide (Asynchronous image loading).
* **Components:** RecyclerView, Adapters, Floating Action Buttons (FAB), TimePickers.

### ⚙️ How to Run
1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/yourusername/UI-Design-Assignments.git](https://github.com/yourusername/UI-Design-Assignments.git)
    ```
2.  **Open in Android Studio:** Import the specific project folder (`daily` or `dogs`).
3.  **Sync Gradle:** Allow Android Studio to download the necessary dependencies (Retrofit, Glide, etc.).
4.  **Run:** Deploy to an emulator or a physical device running Android 8.0 (Oreo) or higher.