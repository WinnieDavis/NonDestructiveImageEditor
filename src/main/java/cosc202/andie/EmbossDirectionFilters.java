package cosc202.andie;//...

import java.awt.image.*;
import java.util.*;

/**
 * <p>
 * ImageOperation to apply a Mean (simple blur) filter.
 * </p>
 * .
 * <p>
 * A Mean filter blurs an image by replacing each pixel by the average of the
 * pixels in a surrounding neighbourhood, and can be implemented by a
 * convolution.
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @see java.awt.image.ConvolveOp
 * @author Steven Mills
 * @version 1.0
 */
public class EmbossDirectionFilters implements ImageOperation, java.io.Serializable {

    private float offset = 128;
    private String type;

    public EmbossDirectionFilters() {
    }

    public EmbossDirectionFilters(String type) {
        this.type = type;
    }

    /**
     * .
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        int height = input.getHeight();
        int width = input.getWidth();
        int[][] imageData = new int[width][height];

        float[] kernelArray = new float[9];
        if (type.equals("LeftToRight")) {
            kernelArray = new float[]{
                -1f, 0f, 1f,
                -1f, 0f, 1f,
                -1f, 0f, 1f
            };
        } else if (type.equals("RightToLeft")) {
            kernelArray = new float[]{
                1f, 0f, -1f,
                1f, 0f, -1f,
                1f, 0f, -1f
            };
        } else if (type.equals(
                "TopToBottom")) {
            kernelArray = new float[]{
                -1f, -1f, -1f,
                0f, 0f, 0f,
                1f, 1f, 1f
            };

        } else if (type.equals(
                "BottomToTop")) {
            kernelArray = new float[]{
                1f, 1f, 1f,
                0f, 0f, 0f,
                -1f, -1f, -1f
            };
        } else if (type.equals(
                "TopLeft")) {
            kernelArray = new float[]{
                0f, 0f, -1f,
                0f, 0f, 0f,
                1f, 0f, 0f
            };
        } else if (type.equals(
                "TopRight")) {
            kernelArray = new float[]{
                -1f, 0f, 0f,
                0f, 0f, 0f,
                0f, 0f, 1f
            };
        } else if (type.equals(
                "BottomLeft")) {
            kernelArray = new float[]{
                1f, 0f, 0f,
                0f, 0f, 0f,
                0f, 0f, -1f
            };
        } else if (type.equals(
                "BottomRight")) {
            kernelArray = new float[]{
                0f, 0f, 1f,
                0f, 0f, 0f,
                -1f, 0f, 0f
            };
        }

        BufferedImage output = new BufferedImage(width, height, input.getType());

        for (int x = 0;
                x < width;
                x++) {
            for (int y = 0; y < height; y++) {
                imageData[x][y] = input.getRGB(x, y); // Gets ARGB packed int
            }
        }
        int radius = 1;

        //Extending 
        for (int y = 0;
                y < height;
                y++) { //each pixel
            for (int x = 0; x < width; x++) {
                float r = 0, g = 0, b = 0, a = 0; // hold the weighted sum which we keep adding ot for the neighbouring pixels
                int resultDone;
                for (int dy = -radius; dy <= radius; dy++) { // loops for the neighnouring pixels
                    for (int dx = -radius; dx <= radius; dx++) {
                        int nx = Math.max(0, Math.min(x + dx, width - 1)); // max 0 or min of (dx+1 OR max width)
                        int ny = Math.max(0, Math.min(y + dy, height - 1));

                        int kernelIndex = (dy + radius) * (2 * radius + 1) + (dx + radius);//calculates the flat index into the 1D kernelArray corr to position (dx, dy)
                        float weight = kernelArray[kernelIndex]; // eg 1/9 for 3*3

                        int imageDataRGB = imageData[nx][ny];

                        float alpha = (imageDataRGB >> 24) & 0xFF; //masking so the neighbouring cell bits dont bleed through
                        float red = (imageDataRGB >> 16) & 0xFF;
                        float green = (imageDataRGB >> 8) & 0xFF;
                        float blue = (imageDataRGB >> 0) & 0xFF;

                        a += alpha * weight;
                        r += red * weight;
                        g += green * weight;
                        b += blue * weight;

                    }
                }
                int goodA = Math.max(0, Math.min(255, (int) (a + offset)));
                int goodR = Math.max(0, Math.min(255, (int) (r + offset)));
                int goodG = Math.max(0, Math.min(255, (int) (g + offset)));
                int goodB = Math.max(0, Math.min(255, (int) (b + offset)));
                resultDone = (goodA << 24) | (goodR << 16) | (goodG << 8) | (goodB);
                output.setRGB(x, y, resultDone);

            }

        }

        return output;
    }
}
