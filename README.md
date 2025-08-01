# 🛠️ AR Placement App for Android

This project demonstrates a **minimal Augmented Reality (AR)** application for Android that allows users to select a **drill** from a list and place a **3D object** representing that drill on a detected horizontal plane in the AR view.

---

## 🎯 Objective

The primary goal of this application is to:

- Provide a simple UI for selecting different **drills**.
- Display **dummy information** for the selected drill.
- Launch an **AR experience** where the user can tap on a detected ground plane to place a **3D marker** (cube or cone).

---

## ✨ Features

- **Drill Selection UI** – Main screen with a dropdown to select mock drills.
- **Drill Detail Page** – Displays placeholder image, description, and tips for the drill.
- **ARCore Integration** – Detects planes and allows 3D object placement.
- **Tap-to-Place** – Tap on a detected plane to place objects.
- **Optional Single Object Mode** – Can be configured to place only one object.

---

## 📋 Prerequisites

- **Android Studio** (latest recommended)
- **ARCore-compatible Android device** → [Check supported devices](https://developers.google.com/ar/devices)
- **Google Play Services for AR** installed on the device

---

## 🚀 How to Run

### 1️⃣ Clone or Create the Project
Since there’s no direct Git repo, you’ll create a new project and paste the provided code.

1. **Open Android Studio** → New Project → *Empty Activity*.
2. Configure:
   - **Name:** `ARPlacementApp`
   - **Package name:** `com.example.arplacementapp`
   - **Language:** Java
   - **Minimum SDK:** API 24+
3. Click **Finish**.

---

### 2️⃣ Update Gradle
In `app/build.gradle`, add:
```gradle
implementation 'com.google.ar:core:1.42.0'
implementation 'com.google.ar.sceneform:core:1.18.3'
