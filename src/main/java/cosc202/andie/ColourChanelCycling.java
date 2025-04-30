/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template .
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
//    private static new BufferedImage firstInput;
//    private static boolean imageBool; //= new BufferedImage(input.getWidth(), input.getHeight(), input.getType());

  

/**
 * The class applies color channel swapping operations to an image rearranging 
 * the rgb channels based on a specified order
 * 
 * @author winnie
 */

public class ColourChanelCycling implements ImageOperation, java.io.Serializable {
    private String argbRequest = "";
   /**
     * makes a an operation with the specified channel swap order
     * @param argbRequest A string of the channel order 
     */
    public ColourChanelCycling(String argbRequest){
       this.argbRequest = argbRequest; 
    }
    private static BufferedImage originalImage = null;
    

     /**
     * applies the color channel rearrangement to the input image
     * @param input2 the  BufferedImage to process
     * @return A new rearranged image
     */
    @Override
    public BufferedImage apply(BufferedImage input2) {

//    if (originalImage == null) { // it does before we set it
//            originalImage = EditableImage.deepCopy(input); // the we set it by getting a copy of the input
//        }
//        
//    
//         // so the image we act on is always a copy of the original
//        BufferedImage input2 = EditableImage.deepCopy(originalImage);
        
        for (int y = 0; y < input2.getHeight(); ++y) {
            for (int x = 0; x < input2.getWidth(); ++x) {
                int argb = input2.getRGB(x, y);
                
              
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);
                int newPixel = 0;
                
                if(argbRequest.equals("GRB")) { // swaps Red and Green//
                    newPixel = (a << 24) | (g << 16) | (r << 8) | (b);
                }else if(argbRequest.equals("BRG")) { // swaps Blue and Red//
                    newPixel = (a << 24) | (b << 16) | (r << 8) | (g);
                }else if(argbRequest.equals("RBG")) { // swaps Blue and Green//
                    newPixel = (a << 24)| (r << 16) | (b << 8)| (g) ;
                }else if(argbRequest.equals("BGR")) { // fully swaps All
                   newPixel = (a << 24) | (b << 16)| (g << 8) |(r) ;
                }else if(argbRequest.equals("GBR")) {  //Red to Blue Green to Red Blue to Green
                   newPixel = (a << 24) | (g << 16 ) | (b << 8) |(r) ;
                }else if(argbRequest.equals("RGB")) {  //Red to Blue Green to Red Blue to Green
                   newPixel = (a << 24) |(r<<16) |(g << 8) | (b);
                }
                
                input2.setRGB(x, y, newPixel);
            }
        }
        
        return input2;
        
    }
}
