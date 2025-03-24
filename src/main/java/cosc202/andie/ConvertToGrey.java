package cosc202.andie;

import java.awt.Graphics2D;
import java.awt.image.*;

/**
 * <p>  
 * ImageOperation to convert an image from colour to greyscale.
 * </p> . 
 *  
 * <p>
 * The images produced by this operation are still technically colour images, in
 * that they have red, green, and blue values, but each pixel has equal values
 * for red, green, and blue giving a shade of grey.
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Steven Mills
 * @version 1.01
 */
public class ConvertToGrey implements ImageOperation, java.io.Serializable {

    /**
     * <p>
     * Create a new CovertToGrey operation.
     * </p>
     */
    ConvertToGrey() {

    }

    /**
     * <p>
     * Apply greyscale conversion to an image.
     * </p>
     *
     * <p>
     * The conversion from red, green, and blue values to greyscale uses a
     * weighted average that reflects the human visual system's sensitivity to
     * different wavelengths -- we are most sensitive to green light and least
     * to blue.
     * </p>
     *
     * @param input The image to be converted to greyscale
     * @return The resulting greyscale image.
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        
        //Grey didnt work with PNG images so we need to make a new input that is TYPE ARGB
        if (input.getType() != BufferedImage.TYPE_INT_ARGB) {
        BufferedImage newArgbInput = new BufferedImage(input.getWidth(), input.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = newArgbInput.createGraphics(); // draw on newArgbInput
        g2d.drawImage(input, 0, 0, null);// draws original image onto the new BufferedImage 
        //starting at the top-left corner (0, 0)
        input = newArgbInput;
    }
        
   

        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);
                /* >> sets shifted-in bits to match the sign (high order) bit
                * >>> sets shifted-in bits to zero always
                 */
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);

                int grey = (int) Math.round(0.3 * r + 0.6 * g + 0.1 * b);

                argb = (a << 24) | (grey << 16) | (grey << 8) | grey;
                input.setRGB(x, y, argb);
            }
        }

        return input;
    }

}
