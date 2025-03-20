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
 *  .
 * @author winnie
 * Sharpen Filter uses a 3X3 kernel to change neigbouring pixel values 
 * The kernel is then applied to the input image with convolveOp (convolution)
 * A BufferedImage object is then made to store the latest version of the image
 * The output image then is the filtered version of input
 */
public class SharpenFilter implements ImageOperation, java.io.Serializable{


   /** Buffered image method creates an array of float values then forms a kernel from these
    * The convolveOp method is then called passing in the kernel as a parameter and 3x3 matrix
    * A Buffered Image object is made called output
    * filter method is called on the convOp object with the input and output as parameters
    * @param input, this is the input image
    * @rerturn output
    */
    @Override
    public BufferedImage apply(BufferedImage input) {
        
        float[] data = {  0, -0.5f, 0, -0.5f, 3, -0.5f, 0, -0.5f, 0};
        Kernel kernel = new Kernel( 3, 3, data);

        ConvolveOp convOp = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        convOp.filter(input, output);

        return output;
    }

}

