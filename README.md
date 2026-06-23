# ANDIE — A Non-Destructive Image Editor

A Java desktop image editor built as a group project for **COSC202 (Software Development), University of Otago**. ANDIE supports filtering, colour adjustment, geometric transforms, region-based editing, and macro recording/playback — all without modifying the original image data.

> This was originally developed on the department's internal Git hosting and is mirrored here for portfolio purposes.

---

## Team & My Contributions

This was a 4-person team project (team "Alaskan Klee Kais"): **Clay Byrne, Dakyung Kim, Griffin Lade, and Winnie Davis (me)**. The base application framework (`ImageAction`, `ImageOperation`, `EditableImage`, `ImagePanel`, `FileActions`, `EditActions`, `ViewActions`, `FilterActions`, `PresetActions`, `ConvertToGrey`, `MeanFilter`) was provided by course staff (Steven Mills) as the assignment starting point.

**My contributions:**
- **Macro system, end to end** — recording, organising, and replaying a sequence of edits (`MacroOrganiser`, `RecordingMacros`, and all 13 action classes in `MacroActions/`)
- **Filters** — Median Filter, Sharpen Filter, Gaussian Blur, Sobel Filter, Emboss filters
- **Colour Channel Cycling**
- **Database/login setup** (`DatabaseSetup`) - incompleted
- **Display preference handling** (`DisplayPreferenceActions`)
- **Loading screen**
- **Theme switching** (dark mode)
- **Unit tests** (`AndieBasicTests`)

**Teammates' contributions:**
- Clay Byrne — Brightness & Contrast, Colour Inversion, Block Averaging
- Dakyung Kim — Resize, Flip, Rotate, Text Box operations
- Griffin Lade — Crop, Drawing operations
- Shared/integration — Colour Actions, application entry point

---

## Features

### Filters
- Sharpen, Gaussian Blur, Median Filter, Emboss
- Edge Detection (Sobel + Robert Cross)
- Block Averaging, Random Scattering

### Colour Adjustments
- Invert Colours, Cycle Colour Channels (RGB)
- Brightness / Contrast adjustment

### Transformations
- Resize (by scale or dimensions)
- Rotate (90° increments), Flip (horizontal/vertical)

### Region-Based Tools
- Mouse-based rectangular selection and cropping
- Drawing operations (rectangle, ellipse, line) with custom colour/size
- Text box creation

### Usability
- Toolbar, keyboard shortcuts, dark mode
- Multilingual support: English, Chinese, Korean
- Loading screen with sound notification

### Macros
- Record a sequence of edits, save, and replay them
- Load previously saved macros from a folder

---

## How to Use
1. Launch the application.
2. Open an image via `File > Open`.
3. Apply filters, colour adjustments, transforms, crops, or drawing operations.
4. Save or export via `File > Save As` / `File > Export`.

---

## Testing
- Zoom functionality test (`ImagePanel` zoom get/set)
- Exception handling tests (invalid rotation angle, unsupported macro file extension)
- Filter parameter tests (Gaussian Blur, Sobel)
- A GUI test exists but is disabled for CI (headless environment)

## Known Issues
- Toolbar menu translation has some gaps
- Preset button can duplicate after a language change

---

## Tech Stack
Java, Swing, Gradle, SQLite (for the login/preferences database)

## License
CC BY-NC-SA 4.0, as per the original coursework license.
