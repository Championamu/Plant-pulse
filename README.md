# 🌱 Plant Pulse — Smart Plant Doctor

**Plant Pulse** is an Android app that diagnoses plant leaf diseases from a photo, entirely
on-device. Point the camera at a leaf, and a TensorFlow Lite model (trained on the
[PlantVillage](https://github.com/spMohanty/PlantVillage-Dataset) dataset) identifies the plant
and its disease, then gives you the symptoms, treatment and prevention steps. Every scan is
saved to a local history — no photo or data ever leaves the phone.

| | |
|---|---|
| **App name** | Smart Plant Doctor |
| **Package** | `com.smartplantdoctor.app` |
| **Language** | Kotlin |
| **Minimum SDK** | 24 (Android 7.0) |
| **Target SDK** | 34 |

---

## ✨ Features

- 📷 **Photo diagnosis** — capture a leaf with the camera or pick one from the gallery.
- 🧠 **On-device ML** — a MobileNet-style TensorFlow Lite model classifies **38 classes** across
  14 crops (apple, cherry, corn, grape, orange, peach, pepper, potato, strawberry, tomato, …).
- 🩺 **Actionable results** — confidence score, symptoms, treatment and prevention for every
  disease, plus a friendly "looks healthy" result.
- 🗂️ **Diagnosis history** — every scan is stored locally (Room) with its photo and can be
  revisited or deleted.
- 🌿 **Care tips** — a curated encyclopedia of plant-care best practices.
- 🔒 **Private by design** — inference and storage happen 100% on-device.

---

## 🚀 Getting started

1. Open the project in **Android Studio Hedgehog (2023.1.1) or newer** (JDK 17 is bundled).
2. Let Gradle sync — it downloads dependencies automatically.
3. Run on a device or emulator with **API 24+**.

```bash
./gradlew assembleDebug        # build from the command line
./gradlew installDebug         # install on a connected device
```

> The camera feature works best on a physical device; emulators can still use
> "Choose from gallery".

---

## 🧠 The machine-learning model

- **File:** `app/src/main/assets/plant_disease_model.tflite`
- **Labels:** `app/src/main/assets/plant_labels.txt`
- **Architecture:** MobileNetV2 (float32), input `224×224×3`, RGB normalized to `[0, 1]`.
- **Output:** softmax over 38 PlantVillage classes.

The classifier (`PlantDiseaseClassifier.kt`) reads the input/output shapes from the model at
runtime and resizes the leaf photo accordingly, so it adapts to slightly different models.

**Swap in your own model** by replacing the two files in `assets/` (keep the same file names, or
update the constants in `PlantDiseaseClassifier`), and add the new labels to `DiseaseCatalog.kt`
so the app can show symptoms and treatments for them.

---

## 📁 Project structure

```
app/src/main/java/com/smartplantdoctor/app/
├── PlantDoctorApp.kt                 # Application (owns the Room database)
├── MainActivity.kt                   # Single-activity host + bottom navigation
├── data/
│   ├── DiseaseCatalog.kt             # Symptoms/treatment/prevention for all 38 classes
│   ├── CareTipsCatalog.kt            # General plant-care tips
│   └── db/                           # Room entity, DAO and database
├── ml/
│   ├── Classification.kt             # Prediction data class
│   └── PlantDiseaseClassifier.kt     # TensorFlow Lite inference + preprocessing
├── repository/DiagnosisRepository.kt # Single source of truth for records
├── viewmodel/DiagnosisViewModel.kt   # UI-facing state and mutations
├── util/ImageUtils.kt                # Decode, EXIF-rotate, persist photos
└── ui/
    ├── home/                         # Dashboard
    ├── diagnose/                     # Camera/gallery capture + analysis
    ├── detail/                       # Result & treatment screen
    ├── history/                      # Saved scans
    └── care/                         # Care-tips encyclopedia
```

---

## 🛠️ Tech stack

- Kotlin + AndroidX, Material 3 (Material Components)
- Single-Activity architecture with Navigation Component + ViewBinding
- TensorFlow Lite (`org.tensorflow:tensorflow-lite`)
- Room + Kotlin Coroutines + LiveData/Flow
- CameraX-free image capture via `ActivityResultContracts` + `FileProvider`

---

## ⚠️ Disclaimer

Plant Pulse provides informational guidance only. It is not a substitute for the advice of a
licensed agronomist, plant pathologist or pesticide label. Always read and follow product labels
before applying any treatment.
