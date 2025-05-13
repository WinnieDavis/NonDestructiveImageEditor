/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.*;

/**
 * A class that performs the operation of rotating an image
 *
 * @author kimda337
 */
public class RotateOperation implements ImageOperation, java.io.Serializable {

    private int angle;

    /**
     * Creates a RotateOperation object
     *
     * @param angle The angle to rotate the image by (should be 90, 180, or 270
     * degrees).
     */
    public RotateOperation(int angle) {
        if(angle != 90 && angle != 180 && angle !=270){
            throw new IllegalArgumentException("Angle must be 90,180, or 270");
        }
        this.angle = angle;
        
    }

    /**
     * Rotates the given image by the specified angle (90, 180, or 270 degrees)
     * and returns the rotated image
     *
     * @param input The original image to be rotated
     * @return The rotated image
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        int w = input.getWidth();
        int h = input.getHeight();

        BufferedImage rotatedImage = input;
        if (angle == 90) {
            rotatedImage = new BufferedImage(h, w, input.getType());
            for (int x = 0; x < w; x++) {
                for (int y = 0; y < h; y++) {
                    rotatedImage.setRGB(h - y - 1, x, input.getRGB(x, y));
                }
            }
        } else if (angle == 180) {
            rotatedImage = new BufferedImage(w, h, input.getType());
            for (int x = 0; x < w; x++) {
                for (int y = 0; y < h; y++) {
                    rotatedImage.setRGB(w - x - 1, h - y - 1, input.getRGB(x, y));
                }
            }
        } else if (angle == 270) {
            rotatedImage = new BufferedImage(h, w, input.getType());
            for (int x = 0; x < w; x++) {
                for (int y = 0; y < h; y++) {
                    rotatedImage.setRGB(y, w - x - 1, input.getRGB(x, y));
                }
            }
        }
        return rotatedImage;
    }
}
