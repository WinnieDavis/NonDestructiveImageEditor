# Andie Project

## Team Information

**Team Name**: Alaskan Klee Kais  
**Project**: ANDIE - A Non-Destructive Image Editor

**Team Members**:
1. Clay Byrne  
2. Dakyung Kim  
3. Griffin Lade  
4. Winnie Davis

---

## Overview

ANDIE (A Non-Destructive Image Editor) is a Java-based desktop application for image editing and manipulation. It allows users to perform common editing operations like filtering, transforming, color adjusting, cropping, drawing, and more — all while preserving the original image data.

Designed with accessibility and usability in mind, ANDIE supports multiple languages and offers a clean, dark-themed user interface with intuitive menus, toolbars, and shortcut support.

---

## How to Use

1. **Launch the application**.
2. **Open an image** via `File > Open`.
3. Apply desired operations:
   - Filters (e.g., Sharpen, Blur)
   - Colour Adjustments (e.g., Invert, Brightness/Contrast)
   - Transformations (e.g., Rotate, Resize, Flip)
   - Cropping or Drawing on selected regions
4. **Save or Export** your edited image through `File > Save As` or `File > Export`.

---

## Features

### 🧪 Filters
- **Sharpen**  
- **Gaussian Blur**  
- **Median Filter**  
- **Emboss**  
- **Edge Detection** Sobel + Robert Cross
- **Block Averaging**  
- **Random Scattering**  

### 🎨 Colour Adjustments
- **Invert Colours**  
- **Cycle Colour Channels (RGB)**  
- **Adjust Brightness**  
- **Adjust Contrast**

### ✂️ Transformations
- **Resize by scale or dimensions**
- **Rotate (90° increments)**
- **Flip (Horizontal / Vertical)**

### 🖱️ Region-Based Tools
- **Mouse-based rectangular selection**
- **Image cropping to selected region**
- **Drawing operations** (rectangle, ellipse, line) with customizable colour and size
- **Text box creation operation**

### 🧰 Usability & UI
- **Toolbar** for common operations (open, save, undo, filters)
- **Keyboard Shortcuts** for faster access 
- **Dark Mode** theme
- **Multilingual support**: English, Chinese, Korean
- **Loading Bar on open**: with sound Notification

### 🪄 Macros
- **Macro Recording**: Capture and save a sequence of operations
- **Macro Playback**: Replay macros to apply edits in bulk
- **Load Macros**: Loads previously stored macros from folder
---

## Error Handling
- Missing Image Check
- User Confirmation for Image Adjustments
- Macro Recording Safety
- Robust GUI Feedback


---

## Testing
- **A Zoom Functionality Test**  Tests that `ImagePanel` correctly sets and returns zoom levels.

- **An Exception Handling Test**  
Verifies that the program throws exceptions when:
  - An invalid rotation angle is passed to `RotateOperation`.
  - A macro file with an unsupported extension is loaded.

- **Gaussian Blur and Sobel Filter**  
  Ensures that filter classes store and return the correct parameters.

- **(Optional GUI Test)**  
  A GUI test exists but is disabled due to CI environment constraints (headless mode)

---

## Known Bugs
   - ToolBar Menu translation
   - Duplication of preset button after language change



---

## Refactoring and Enhancements



---

## Releases & Documentation

🛠️ View the latest **release builds**, **ZIP file**, and **Javadoc** here:  
🔗 [ANDIE Release Page](https://andie-cosc-202-group-a-5d6d2a.cspages.otago.ac.nz)

---

## Future Improvements (Ideas)
- **Database Incorperation**  
   - To store language, display preferences, and personalised login details


---

## License

This project is developed as part of the COSC202 course at the University of Otago.  
Licensed under [CC BY-NC-SA 4.0](http://creativecommons.org/licenses/by-nc-sa/4.0/)

---

## Disclamer
Gen AI was used in the process of creating this document