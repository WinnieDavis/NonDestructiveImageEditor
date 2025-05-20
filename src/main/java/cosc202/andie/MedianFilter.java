/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ResourceBundle;

/**
 * the class makes a median filter for image processing. It is commonly used for
 * noise reduction
 *
 * the filter replaces each pixel's value with the median value of the
 * neighboring pixels - as defined within a square region controlled by the
 * specified radius
 *
 * @author winnie
 */
public class MedianFilter implements ImageOperation, java.io.Serializable {

    private static final ResourceBundle bundle = ResourceBundle.getBundle("Bundle");

    private int radius;
    private float offset;

    public MedianFilter() {
        this.offset = 0;
        this.radius = 0;
    }

    public MedianFilter(float offset) {
        this.offset = offset;
    }

    /**
     *
     */
    MedianFilter(int radius) {
        this.radius = radius;
    }

    /**
     * applies filter for each pixel in the image, the filter collects the
     * surrounding pixel values in the kernel then finds the median value for
     * each channel (A, R, G, B). result is a smooth image
     *
     * @param input buffered image
     * @return a new buffered image
     */
    @Override
    public BufferedImage apply(BufferedImage input) { //
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        int affectedAreaSize = (2 * radius + 1) * (2 * radius + 1); //aka kernel
        int[] alphaValues = new int[affectedAreaSize];
        int[] redValues = new int[affectedAreaSize];
        int[] greenValues = new int[affectedAreaSize];
        int[] blueValues = new int[affectedAreaSize];
        int arrayCount = 0;
        int pixelCount = 0;

        for (int width = 0; width < input.getWidth(); width++) { //for each pixel
            for (int height = 0; height < input.getHeight(); height++) {
                arrayCount = 0;
                for (int skipWidth = -radius; skipWidth <= radius; skipWidth++) { //neighbouring values fro each pixel
                    for (int skipHeight = -radius; skipHeight <= radius; skipHeight++) {

                        int neighbouringWidthLocation = width + skipWidth;
                        int neighbouringHeightLocation = height + skipHeight;

                        //Extend Already implemented 
                        //make sure that a pixlel eg.far riiight wont go outside the image 
                        if ((neighbouringWidthLocation >= 0 && neighbouringWidthLocation < input.getWidth()) && (neighbouringHeightLocation >= 0 && neighbouringHeightLocation < input.getHeight())) {
                            int argb = input.getRGB(neighbouringWidthLocation, neighbouringHeightLocation); //for that pixel (ajusted via the neighbouring location value)

                            int a = (argb & 0xFF000000) >>> 24;
                            int r = (argb & 0x00FF0000) >> 16;
                            int g = (argb & 0x0000FF00) >> 8;
                            int b = (argb & 0x000000FF);
                            alphaValues[arrayCount] = a;
                            redValues[arrayCount] = r;
                            greenValues[arrayCount] = g;
                            blueValues[arrayCount] = b;
                            arrayCount++;
                            //System.out.println("Up to pixel num: " + pixelCount);
                            pixelCount++;

                        }
                    }

                }
                Arrays.sort(alphaValues, 0, arrayCount);
                Arrays.sort(redValues, 0, arrayCount);
                Arrays.sort(greenValues, 0, arrayCount);
                Arrays.sort(blueValues, 0, arrayCount);

                // eg 7/2 = 3 all will be odd! (use arrayCount not redValues.length.. this will cause issues otherwise if by an edge 
                int medianIndex = arrayCount / 2;
                int medianA = alphaValues[medianIndex];
                int medianR = redValues[medianIndex];
                int medianG = greenValues[medianIndex];
                int medianB = blueValues[medianIndex];

                int goodA = Math.max(0, Math.min(255, (int) (medianA + offset)));
                int goodR = Math.max(0, Math.min(255, (int) (medianR + offset)));
                int goodG = Math.max(0, Math.min(255, (int) (medianG + offset)));
                int goodB = Math.max(0, Math.min(255, (int) (medianB + offset)));

                int newPixel = (goodA << 24) | (goodR << 16) | (goodG << 8) | (goodB);

                output.setRGB(width, height, newPixel);

            }
        }
        System.out.println(bundle.getString("Done median filter ajust!"));
        return output;
    }

}
