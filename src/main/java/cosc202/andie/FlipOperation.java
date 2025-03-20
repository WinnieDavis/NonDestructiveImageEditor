/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;

/**
 *
 * @author kimda337
 */
public class FlipOperation implements ImageOperation {

    private boolean horizontal;

    public FlipOperation(boolean horizontal) {
        this.horizontal = horizontal;
    }
    //hello
    @Override
    public BufferedImage apply(BufferedImage input) {
        int w = input.getWidth();
        int h = input.getHeight();
        BufferedImage flippedImage = new BufferedImage(w, h, input.getType());;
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
