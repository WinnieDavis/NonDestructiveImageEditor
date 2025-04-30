/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.Andie.imagePanel;
import java.awt.image.BufferedImage;
import java.io.Serializable;

/**
 * A class that performs the operation of fliping an image horizontally or
 * vertically
 *
 * @author kimda337
 */
public class FlipOperation implements ImageOperation, Serializable  {

    private boolean horizontal;

    /**
     * Creates a FlipOperation object
     *
     * @param horizontal If true, the image will be flipped horizontally if
     * false, it will be flipped vertically
     */
    public FlipOperation(boolean horizontal) {
        this.horizontal = horizontal;
    }

    /**
     * Flips the given image either horizontally or vertically
     *
     * @param input The original image to be flipped
     * @return The flipped image
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        int w = input.getWidth();
        int h = input.getHeight();
        BufferedImage flippedImage = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                int flippedX;
                int flippedY;
                if (horizontal) {
                    flippedX = w - x - 1;
                    flippedY = y;
                } else {
                    flippedX = x;
                    flippedY = h - y - 1;
                }
                flippedImage.setRGB(flippedX, flippedY, input.getRGB(x, y));
            }
        }
     
        return flippedImage;
    }
    

}
