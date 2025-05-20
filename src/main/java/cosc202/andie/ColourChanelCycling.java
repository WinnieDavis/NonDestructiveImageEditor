package cosc202.andie;

import java.awt.image.BufferedImage;

/**
 * Image operation for cycling colour channels in an image
 */
public class ColourChanelCycling implements ImageOperation, java.io.Serializable {
    private String argbRequest;
    
    /**
     * Constructor for colour channel cycling
     * 
     * @param argbRequest the channel order
     */
    public ColourChanelCycling(String argbRequest) {
        this.argbRequest = argbRequest;
    }
    
    /**
     * Apply the channel cycling operation to a copy of the input image
     * 
     * @param input the input image
     * @return the output image with channels reordered
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        // Create a NEW output image
        BufferedImage output = new BufferedImage(
            input.getWidth(), 
            input.getHeight(), 
            input.getType()
        );

        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);
                
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);
                int newPixel = 0;

                switch (argbRequest) {
                    case "GRB": // Swap Red and Green
                        newPixel = (a << 24) | (g << 16) | (r << 8) | b;
                        break;
                    case "BRG": // Swap Blue and Red
                        newPixel = (a << 24) | (b << 16) | (r << 8) | g;
                        break;
                    case "RBG": // Swap Blue and Green
                        newPixel = (a << 24) | (r << 16) | (b << 8) | g;
                        break;
                    case "BGR": // Reverse order (BGR)
                        newPixel = (a << 24) | (b << 16) | (g << 8) | r;
                        break;
                    case "GBR": // GBR order
                        newPixel = (a << 24) | (g << 16) | (b << 8) | r;
                        break;
                    default:    // Original RGB (no change)
                        newPixel = (a << 24) | (r << 16) | (g << 8) | b;
                        break;
                }
                
                // Write to the NEW output image
                output.setRGB(x, y, newPixel);
            }
        }
        
        return output; // Return the modified copy
    }
}