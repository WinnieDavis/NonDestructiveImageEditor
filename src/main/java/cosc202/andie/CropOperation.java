/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;

/**
 *
 * @author tkwk0
 *
 * <p>
 * ImageOperation that crops an image to a specified rectangle.
 * </p>
 */
public class CropOperation implements ImageOperation {

    private int x, y, width, height;

    /**
     * Construct a CropOperation.
     *
     * @param x The x coordinate of the top-left corner of the crop region.
     * @param y The y coordinate of the top-left corner of the crop region.
     * @param width The width of the crop region.
     * @param height The height of the crop region.
     */
    public CropOperation(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Apply the crop operation.
     *
     * @param input The image to crop.
     * @return The cropped image.
     */
    public BufferedImage apply(BufferedImage input) {
        // Ensure coordinates and size are within image bounds
        x = Math.max(0, Math.min(x, input.getWidth() - 1));
        y = Math.max(0, Math.min(y, input.getHeight() - 1));
        width = Math.min(width, input.getWidth() - x);
        height = Math.min(height, input.getHeight() - y);

        return input.getSubimage(x, y, width, height);
    }
}
