/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.util.Random;

/**
 * Applies a random scattering effect to an image.
 */
public class RandomScattering implements ImageOperation {

    private int radius;

    /**
     * Constructor with specified scatter radius.
     *
     * @param radius The scatter radius (pixels will be picked randomly within
     * this radius).
     */
    public RandomScattering(int radius) {
        this.radius = radius;
    }

    /**
     * Applies the random scattering effect.
     *
     * @param input The original image.
     * @return A new image with pixels scattered randomly.
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        int width = input.getWidth();
        int height = input.getHeight();
        BufferedImage output = new BufferedImage(width, height, input.getType());
        Random rand = new Random();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int dx = x + rand.nextInt(2 * radius + 1) - radius;
                int dy = y + rand.nextInt(2 * radius + 1) - radius;

                dx = Math.max(0, Math.min(dx, width - 1));
                dy = Math.max(0, Math.min(dy, height - 1));

                output.setRGB(x, y, input.getRGB(dx, dy));
            }
        }

        return output;
    }
}
