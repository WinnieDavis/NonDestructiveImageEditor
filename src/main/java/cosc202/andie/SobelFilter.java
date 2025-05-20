package cosc202.andie;//...

import java.awt.image.*;
import java.util.*;

/**
 * Applies edge detection using Sobel, horizontal, vertical or Roberts filter
 */
public class SobelFilter implements ImageOperation, java.io.Serializable {

    private float offset = 0;
    private String type;

    public SobelFilter() {
    }

    /**
     * Constructor with filter type
     *
     * @param type the filter mode (sobel, verti, hori, rob)
     */
    public SobelFilter(String type) {
        this.type = type;
    }

    /**
     * Gets kernel radius for the filter
     *
     * @return radius size if type is valid or null
     */
    public Integer getRadius() {
        if (type.equals("sobel") || type.equals("verti") || type.equals("hori")) {
            return 1;
        } else {
            return null;
        }
    }

    /**
     * Applies the selected edge detection filter to the input image
     *
     * @param input image to process
     * @return processed output image
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        int height = input.getHeight();
        int width = input.getWidth();
        int[][] imageData = new int[width][height];

        float[] kernelArrayX = null;
        float[] kernelArrayY = null;
        int startRadius = 0;
        int endRadius = 0;
        int kernelWidth = 0;

        if (type.equals("sobel")) {
            kernelArrayX = new float[]{-.5f, 0f, 0.5f, -1f, 0f, 1f, -0.5f, 0f, 0.5f};
            kernelArrayY = new float[]{-.5f, -1f, -0.5f, 0f, 0f, 0f, 0.5f, 1f, 0.5f};
            startRadius = -1;
            endRadius = 1;
            kernelWidth = 3;
        } else if (type.equals("verti")) {

            kernelArrayY = new float[]{-.5f, -1f, -0.5f, 0f, 0f, 0f, 0.5f, 1f, 0.5f};
            startRadius = -1;
            endRadius = 1;
            kernelWidth = 3;
        } else if (type.equals("hori")) {
            kernelArrayX = new float[]{-.5f, 0f, 0.5f, -1f, 0f, 1f, -0.5f, 0f, 0.5f};

            startRadius = -1;
            endRadius = 1;
            kernelWidth = 3;
        } else if (type.equals("rob")) {
            kernelArrayX = new float[]{1f, 0f, 0f, -1f};
            kernelArrayY = new float[]{0f, 1f, -1f, 0f};

            startRadius = 0;
            endRadius = 1;
            kernelWidth = 2;

        }

        BufferedImage output = new BufferedImage(width, height, input.getType());

        if (type.equals("sobel")) {
        }

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                imageData[x][y] = input.getRGB(x, y); // Gets ARGB packed int
            }
        }

        //Extending 
        for (int y = 0; y < height; y++) { //each pixel
            for (int x = 0; x < width; x++) {
                float rx = 0, gx = 0, bx = 0, ax = 0; // hold the weighted sum which we keep adding ot for the neighbouring pixels
                float ry = 0, gy = 0, by = 0, ay = 0;
                int resultDone;
                for (int dy = startRadius; dy <= endRadius; dy++) { // loops for the neighnouring pixels
                    for (int dx = startRadius; dx <= endRadius; dx++) {
                        int nx = Math.max(0, Math.min(x + dx, width - 1)); // max 0 or min of (dx+1 OR max width)
                        int ny = Math.max(0, Math.min(y + dy, height - 1));

                        int kernelIndex = (dy - startRadius) * kernelWidth + (dx - startRadius);//calculates the flat index into the 1D kernelArray corr to position (dx, dy)

                        float weightY = 0;
                        float weightX = 0;

                        if (type.equals("sobel") || type.equals("verti") || type.equals("rob")) {
                            weightY = kernelArrayY[kernelIndex]; // 
                        }
                        if (type.equals("sobel") || type.equals("hori") || type.equals("rob")) {
                            weightX = kernelArrayX[kernelIndex];
                        }
                        int imageDataRGB = imageData[nx][ny];

                        float alpha = (imageDataRGB >> 24) & 0xFF; //masking so the neighbouring cell bits dont bleed through
                        float red = (imageDataRGB >> 16) & 0xFF;
                        float green = (imageDataRGB >> 8) & 0xFF;
                        float blue = (imageDataRGB >> 0) & 0xFF;

                        if (type.equals("sobel") || type.equals("hori") || type.equals("rob")) {
                            ax += alpha * weightX;
                            rx += red * weightX;
                            gx += green * weightX;
                            bx += blue * weightX;
                        }

                        if (type.equals("sobel") || type.equals("verti") || type.equals("rob")) {
                            ay += alpha * weightY;
                            ry += red * weightY;
                            gy += green * weightY;
                            by += blue * weightY;
                        }
                    }
                }
                int goodA = 0;
                int goodR = 0;
                int goodG = 0;
                int goodB = 0;
                int magnitude = 0;

                if (type.equals("verti")) {
                    goodA = Math.max(0, Math.min(255, (int) ((ay + 200))));
                    goodR = Math.max(0, Math.min(255, (int) (ry + 200)));
                    goodG = Math.max(0, Math.min(255, (int) (gy + 200)));
                    goodB = Math.max(0, Math.min(255, (int) (by + 200)));

                } else if (type.equals("hori")) {
                    goodA = Math.max(0, Math.min(255, (int) (ax + 200)));
                    goodR = Math.max(0, Math.min(255, (int) (rx + 200)));
                    goodG = Math.max(0, Math.min(255, (int) (gx + 200)));
                    goodB = Math.max(0, Math.min(255, (int) (bx + 200)));

                } else {

                    goodA = Math.max(0, Math.min(255, (int) Math.sqrt(ax * ax + ay * ay)));
                    goodR = Math.max(0, Math.min(255, (int) Math.sqrt(rx * rx + ry * ry)));
                    goodG = Math.max(0, Math.min(255, (int) Math.sqrt(gx * gx + gy * gy)));
                    goodB = Math.max(0, Math.min(255, (int) Math.sqrt(bx * bx + by * by)));
                    magnitude = (int) (Math.sqrt(rx * rx + ry * ry));
                    //intensity = (int) Math.min(255, magnitude / 4); // tweak divisor as needed

                }
                if (type.equals("sobel")) {
                    resultDone = (255 << 24) | (magnitude << 16) | (magnitude << 8) | (magnitude); //use red channel for all
                    output.setRGB(x, y, resultDone);
                } else {
                    resultDone = (255 << 24) | (goodR << 16) | (goodG << 8) | (goodB); //use red channel for all
                    output.setRGB(x, y, resultDone);
                }
            }

        }

        return output;
    }
}
