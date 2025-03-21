/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template .
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
//    private static new BufferedImage firstInput;
//    private static boolean imageBool; //= new BufferedImage(input.getWidth(), input.getHeight(), input.getType());

  
/** .
 *
 * @author winnie
 */

public class ColourChanelCycling implements ImageOperation, java.io.Serializable {
    private String argbRequest = "";
    /**
     * <p>
     * </p>
     * @param argbRequest
     */
    public ColourChanelCycling(String argbRequest){
       this.argbRequest = argbRequest; 
    }

    
    @Override
    public BufferedImage apply(BufferedImage input) {
//        if(imageBool == null )
//        BufferedImage firstInput = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());
//       
//        
//    
//        firstInput = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());
//        imageBool = (firstInput != null);
        
        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);
                
              
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);
                int newPixel = 0;
                
                if(argbRequest.equals("GRB")) { // swaps Red and Green//
                    newPixel = (a << 24) | (g << 16) | (r << 8) | (b);
                }else if(argbRequest.equals("BRG")) { // swaps Blue and Red//
                    newPixel = (a << 24) | (g) |(r << 8) | (b << 16);
                }else if(argbRequest.equals("RBG")) { // swaps Blue and Green//
                    newPixel = (a << 24)| (g) | (r << 16) | (b << 8);
                }else if(argbRequest.equals("BGR")) { // fully swaps All
                   newPixel = (a << 24) | (g << 8) | (r) | (b << 16);
                }else if(argbRequest.equals("GBR")) {  //Red to Blue Green to Red Blue to Green
                   newPixel = (a << 24) | (g << 16) |(r) | (b << 8);
                }else if(argbRequest.equals("RGB")) {  //Red to Blue Green to Red Blue to Green
                   newPixel = (a << 24) | (g << 8) |(r<<16) | (b);
                }
                
                input.setRGB(x, y, newPixel);
            }
        }

        return input;
    }
}
