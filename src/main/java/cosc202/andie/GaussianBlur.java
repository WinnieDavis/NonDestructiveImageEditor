/* . 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template .
 */
package cosc202.andie;

import java.util.*;
import java.awt.image.*;

/**
 * The GaussianBlur class smooths images by averaging pixels using a Gaussian
 * kernel This class implements the imageOperation interface and can be
 * serialized
 *
 * @author Winnie
 *
 */
public class GaussianBlur implements ImageOperation, java.io.Serializable {

    private int radius;
    private int kernalSize;
    private float[] data;
    private float offset;

    public GaussianBlur(float offset) {
        this.offset = offset;
    }

    public GaussianBlur(int radius) {

        this.kernalSize = radius * 2 + 1;
        this.radius = radius;
        this.data = new float[kernalSize * kernalSize];
    }
    public int getRadius(){
        return radius;
    }

    /**
     * Default constructor for using a radius of 1.
     */
    @SuppressWarnings("unused")
    GaussianBlur() {
        this(1);
        this.kernalSize = radius * 2 + 1;
        this.offset = 0;
    }

    /**
     * adds the Gaussian blur to the input image using a convolution operation
     * the edges use EDGE_NO_OP so no black borders
     *
     * @param input The original buffered image to be blurred
     * @return A new buffered image containing the blurred image
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        int height = input.getHeight();
        int width = input.getWidth();
        float sigma = radius / 3.0f;

        float[] data = new float[kernalSize * kernalSize];
        float total = 0;

        for (int x = 0; x < kernalSize; x++) {
            for (int y = 0; y < kernalSize; y++) {
                //for(int y = 0; y<radius; y++){
                float value = (float) ((1.0 / (2 * Math.PI * Math.pow(sigma, 2))) * Math.exp(-(Math.pow(x - radius, 2) + Math.pow(y - radius, 2)) / (2 * Math.pow(sigma, 2))));
                data[y + (kernalSize * x)] = value;
                total += value;
            }
        }

        for (int x = 0; x < data.length; x++) {
            //for(int y = 0; y<radius; y++){
            data[x] = data[x] / total;
        }

        Kernel kernel = new Kernel(kernalSize, kernalSize, data);

        //Extend
        BufferedImage output = new BufferedImage(width, height, input.getType());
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

//    ConvolveOp convOp = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
//    BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
//
//    convOp.filter (input, output);
        return output;
    }

}
