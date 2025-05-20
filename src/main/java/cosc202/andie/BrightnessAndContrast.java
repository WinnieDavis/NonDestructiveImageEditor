/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.Color;
import java.awt.image.BufferedImage;

/**
 * Class for adjusting brightness and contrast of an image.
 * <p>
 * The adjustment is applied to each color channel (red, green, blue) independently.
 * Alpha channel remains unchanged.
 * <p>
 * Brightness and contrast are given as percentages and can be positive or negative.
 * The transformation applied to each color channel value v is:
 * <pre>
 * v' = (1 + c/100) * (v - 127.5) + 127.5 * (1 + b/100)
 * </pre>
 * where b is brightness percentage and c is contrast percentage.
 * Values are clamped to the [0, 255] range to avoid overflow.
 * 
 * @author claybyrne
 */
public class BrightnessAndContrast implements ImageOperation {

    private final int brightness; // brightness adjustment in percentage (-100 to +100)
    private final int contrast;   // contrast adjustment in percentage (-100 to +100)

    /**
     * Creates a BrightnessAndContrast operation with specified brightness and contrast.
     * 
     * @param brightness the brightness adjustment percentage
     * @param contrast the contrast adjustment percentage
     */
    public BrightnessAndContrast(int brightness, int contrast) {
        this.brightness = brightness;
        this.contrast = contrast;
    }

    /**
     * Applies brightness and contrast adjustment to the input image.
     * 
     * @param input the input BufferedImage
     * @return a new BufferedImage with brightness and contrast adjusted
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        BufferedImage output = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());

        for (int y = 0; y < input.getHeight(); y++) {
            for (int x = 0; x < input.getWidth(); x++) {
                Color color = new Color(input.getRGB(x, y), true);

                int r = adjust(color.getRed());
                int g = adjust(color.getGreen());
                int b = adjust(color.getBlue());

                Color newColor = new Color(r, g, b, color.getAlpha());
                output.setRGB(x, y, newColor.getRGB());
            }
        }

        return output;
    }

    /**
     * Adjusts a single color channel value using brightness and contrast percentages.
     * 
     * @param v the original color channel value (0-255)
     * @return the adjusted color channel value (clamped to 0-255)
     */
    private int adjust(int v) {
        double c = contrast / 100.0;
        double b = brightness / 100.0;
        double vPrime = (1 + c) * (v - 127.5) + 127.5 * (1+b);

        return Math.min(255, Math.max(0, (int) Math.round(vPrime)));
    }
}
