/* . 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template .
 */
package cosc202.andie;
import java.util.*;
import java.awt.image.*;

 

/**
 * The GaussianBlur class smooths images by averaging pixels using a Gaussian kernel
 * This class implements the imageOperation interface and can be serialized
 * @author Winnie
 * */
public class GaussianBlur implements ImageOperation, java.io.Serializable{
    private int radius;
    private int kernalSize;
    private float [] data;
             

    GaussianBlur(int radius) {
        this.data = new float [kernalSize * kernalSize];
        this.kernalSize = radius*2 +1;
        this.radius = radius;
    }
     /**
     * Default constructor for using a radius of 1.
     */
     @SuppressWarnings("unused")
    GaussianBlur() {
        this(1);
        this.kernalSize = radius*2 +1;
    }
 /**
     * adds the Gaussian blur to the input image using a convolution operation
     * the edges use  EDGE_NO_OP so no black borders
     * @param input The original buffered image to be blurred
     * @return A new buffered image containing the blurred image
     */
    @Override
    public BufferedImage apply(BufferedImage input){
        float sigma = radius/3.0f;
        this.data = new float [kernalSize * kernalSize];
        float total = 0;
        
        for(int x= 0; x<kernalSize; x++){
            for(int y= 0; y<kernalSize; y++){
            //for(int y = 0; y<radius; y++){
                float value = (float) ((1.0 / (2 * Math.PI * Math.pow(sigma, 2))) * Math.exp(-(Math.pow(x-radius, 2) + Math.pow(y-radius, 2)) / (2 * Math.pow(sigma, 2))));
                data[y + (kernalSize * x)] = value;
                total+= value;
            }
        }
        
         for(int x = 0; x<data.length; x++){
            //for(int y = 0; y<radius; y++){
                data[x] = data[x]/total;
         }
        
        Kernel kernel = new Kernel(kernalSize, kernalSize, data);
        ConvolveOp convOp = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null); // must specify edge condition (null is RenderingHints) to stop black border
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        convOp.filter(input, output);

        return output;

    }
    
}
