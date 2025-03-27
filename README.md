# Andie Project

## Team Information

**Alaskan Klee Kais**: Andie Development Team

**Team Members**:
1. Clay Byrne
2. Dakyung Kim
3. Griffin Lade
4. Winnie Davis


## Overview

Andie is an image manipulation tool. It allows users to choose different operations to apply to images. This repository contains the codebase designed by our team. 

## How to use
To use the application, simply open the program and load an image by selecting the "Open" option from the File menu. Once the image is loaded, you can apply various filters and transformations, such as sharpen, blur, or resize, from the Filters and Transformations menus. For colour adjustments, you can invert the image or swap colour channels through the Color menu. If you wish to rotate, flip, or resize the image, those options are also available in the Transformations menu. After making the desired changes, you can save or export the edited image by selecting the "Save As" or "Export" options under the File menu.


# Features

## New Features Added

## Filter Menu
1. **Sharpen Filter**: The sharpen filter enhances the differences between neighbouring pixel values in an image, reversing the effect of a blur, and is implemented using convolution with a specific kernel.
2. **Gaussian Blur Filter**: The Gaussian blur blurs an image using a 2D Gaussian function, with the blur strength determined by the kernel radius and σ value, approximating natural blurring effects like out-of-focus lenses.
3. **Median Filter**: The median filter blurs an image by replacing each pixel's value with the median of the pixel values in its neighbourhood, sorting each colour channel (red, green, blue, alpha) separately.

## Colour Menu

4. **Image Inversion**: The Image Inversion operation changes the colour of the image by updating each pixel's red, green, and blue values to 255 minus their original values, effectively reversing the colours.
5. **Colour channel cycling**:The Colour Channel Cycling operation allows users to swap the colour channels (red, green, and blue) in any possible configuration, enabling different colour arrangements for the image.

## Edit Menu

6. **Image resize**:The Resize operation allows you to change the size of an image by specifying a new height and width or using a scale factor (e.g., 50% or 150%).
7. **Image rotations**: Rotates the image in 90-degree increments.
8. **Image flip: Horizontal; Vertical**: The horizontal flip reverses the order of pixels along the x-axis, while the vertical flip reverses the order along the y-axis, both achieved by swapping pixel positions in place.
 
## Other

9. **Image export**: The Export option allows users to save a copy of the edited image, distinguishing it from the "Save" function. It prompts the user for a filename and then saves the current edited image to that file. This can be implemented by looking at how the "Save As" option works.
10. **Multilingual support**: The application supports English, Chinese, and Korean, allowing users to switch languages in the settings for a more accessible and inclusive experience.
11. **Exception handling**: The error exception handling in the application ensures that the program doesn't crash when it fails to save or open a file. If the user attempts to open a non-image file or an unsupported file type, the application handles the error gracefully, displaying an informative message instead of crashing. Similarly, when saving files, the program prevents crashes by verifying file types and ensuring only valid image files are processed, maintaining a smooth user experience even when errors occur.

 
## Testing
The program was tested mainly through manual testing by running through typical user workflows, including opening images, applying filters, rotating, resizing, and saving images. Various image formats and sizes were used during these tests.


## Known Bugs
1. Changing languages changes the colour of the screen.
2. "Menu" and "Toggle" labels don't translate when changing language.
3. "Ctrl +" does not zoom.
4. The RGB button does not work



## Refactoring 
1. **Side Menu**: A side menu was added to allow for better usability of the program.
2. **Dark Mode**: The GUI theme was changed to dark mode for a unique look.
3. **Language button** A language button was added to toggle through the different supported languages 

