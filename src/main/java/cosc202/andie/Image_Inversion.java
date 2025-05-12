/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template . .
 */
package cosc202.andie;

import java.awt.Color;
import java.awt.image.BufferedImage;

/**
 *
 * @author byrcl426
 */
public class Image_Inversion implements ImageOperation, java.io.Serializable {

    @Override
    public BufferedImage apply(BufferedImage input) {
        BufferedImage output = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());
        for (int x = 0; x < input.getWidth(); x++) {
            for (int y = 0; y < input.getHeight(); y++) {
                //get color of current pixel
                Color color = new Color(input.getRGB(x, y), true);

                //invert the color by subtracting each channel from 255
                int invertedRed = 255 - color.getRed();
                int invertedGreen = 255 - color.getGreen();
                int invertedBlue = 255 - color.getBlue();
                int alpha = color.getAlpha();

                //create a new color object with the inverted color
                Color invertedColor = new Color(invertedRed, invertedGreen, invertedBlue, alpha);

                //set the inverted color to the corresponding pixel in the output image
                output.setRGB(x, y, invertedColor.getRGB());

            }
        }

        return output;
    }

}
