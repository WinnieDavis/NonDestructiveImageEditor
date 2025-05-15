/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template . 
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.util.Arrays;

/**
 * .
 * @author winnie Sharpen Filter uses a 3X3 kernel to change neigbouring pixel
 * values The kernel is then applied to the input image with convolveOp
 * (convolution) A BufferedImage object is then made to store the latest version
 * of the image The output image then is the filtered version of input
 */
public class SharpenFilter implements ImageOperation, java.io.Serializable {

    private float offset;

    public SharpenFilter() {
        this.offset = 0;
    }

    public SharpenFilter(float offset) {
        this.offset = offset;
    }

    /**
     * Buffered image method creates an array of float values then forms a
     * kernel from these The convolveOp method is then called passing in the
     * kernel as a parameter and 3x3 matrix A Buffered Image object is made
     * called output filter method is called on the convOp object with the input
     * and output as parameters
     *
     * @param input, this is the input image
     * @return output
     */
    @Override
    public BufferedImage apply(BufferedImage input) {

        float[] data = {0, -0.5f, 0, -0.5f, 3, -0.5f, 0, -0.5f, 0};
        Kernel kernel = new Kernel(3, 3, data);
        int radius = 1;

        int height = input.getHeight();
        int width = input.getWidth();

        BufferedImage output = new BufferedImage(width, height, input.getType());

        int size = (2 * radius + 1) * (2 * radius + 1);
        float[] array = new float[size];
        Arrays.fill(array, 1.0f / size);

        int[][] imageData = new int[width][height];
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
