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
public class MeanFilter implements ImageOperation, java.io.Serializable {

    /**
     * The size of filter to apply. A radius of 1 is a 3x3 filter, a radius of 2
     * a 5x5 filter, and so forth.
     */
    private int radius;
    private float offset;

    public MeanFilter() {
        this.offset = 0;
        this.radius = 0;
    }

    public MeanFilter(float offset) {
        this.offset = offset;
    }

    /**
     * <p>
     * Construct a Mean filter with the given size.
     * </p>
     *
     * <p>
     * The size of the filter is the 'radius' of the convolution kernel used. A
     * size of 1 is a 3x3 filter, 2 is 5x5, and so on. Larger filters give a
     * stronger blurring effect.
     * </p>
     *
     * @param radius The radius of the newly constructed MeanFilter
     */
    MeanFilter(int radius) {
        this.radius = radius;
    }

    /**
     * <p>
     * Apply a Mean filter to an image.
     * </p>
     *
     * <p>
     * As with many filters, the Mean filter is implemented via convolution. The
     * size of the convolution kernel is specified by the {@link radius}. Larger
     * radii lead to stronger blurring.
     * </p>
     *
     * @param input The image to apply the Mean filter to.
     * @return The resulting (blurred)) image.
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        int height = input.getHeight();
        int width = input.getWidth();

        BufferedImage output = new BufferedImage(width, height, input.getType());

        int size = (2 * radius + 1) * (2 * radius + 1);
        float[] array = new float[size];
        Arrays.fill(array, 1.0f / size);

        int[][] imageData = new int[width][height];
        Kernel kernel = new Kernel(2 * radius + 1, 2 * radius + 1, array);
        float[] kernelArray = kernel.getKernelData(null);

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                imageData[x][y] = input.getRGB(x, y); // Gets ARGB packed int
            }
        }

        //Extending 
        for (int y = 0; y < height; y++) { //each pixel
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
