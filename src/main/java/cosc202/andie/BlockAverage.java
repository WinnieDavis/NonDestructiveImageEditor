/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;

/**
 *
 * @author claybyrne
 */
public class BlockAverage implements ImageOperation, java.io.Serializable {
    private int blockWidth;
    private int blockHeight;
    
    
    /**Constructor for setting block height and weight
    @param blockWidth The width of each block.
    @param blockHeight The height of each block.
`   **/
    BlockAverage(int blockWidth, int blockHeight) {
        this.blockWidth = blockWidth;
        this.blockHeight = blockHeight;
    }
    
    /*
    default constuctor with a block of 5x5
    */
    
    BlockAverage(){
        this(5,5);
    }
    
    /**
     * Applies the block averaging effect to an image.
     * 
     * @param input The input image.
     * @return The pixelated image.
     */
    @Override
    public BufferedImage apply(BufferedImage input ){
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        int imgWidth = input.getWidth();
        int imgHeight = input.getHeight();
        
        for (int y = 0; y < imgHeight; y += blockHeight) {
            for(int x = 0; x < imgWidth; x += blockWidth){
                applyAverageToBlock(input, output, x, y);
            }
        }
        
        return output;
    }
    
    /**
     * Computes the average color of a block and applies it.
     */
    
    private void applyAverageToBlock(BufferedImage input, BufferedImage output, int startX, int startY){
        int sumA = 0, sumR = 0, sumG = 0, sumB = 0;
        int count = 0;
        
        for(int y = startY; y < Math.min(startY + blockHeight, input.getHeight()); y++){
            for (int x = startX; x < Math.min(startX + blockWidth, input.getWidth()); x++){
                int argb = input.getRGB(x, y);
                sumA += (argb >>> 24) & 0xFF;
                sumR += (argb >> 16) & 0xFF;
                sumG += (argb >> 8) & 0xFF;
                sumB += argb & 0xFF;
                count++;
                     
            }
        }
        
        if (count ==0) return;
        
        int avgA = sumA / count;
        int avgR = sumR / count;
        int avgG = sumG / count;
        int avgB = sumB / count;
        int avgColor = (avgA << 24) | (avgR << 16) | (avgG << 8) | avgB;
        
        for ( int y = startY; y < Math.min(startY + blockHeight, input.getHeight()); y++){
            for(int x = startX; x < Math.min(startX + blockWidth, input.getWidth()); x++){
                output.setRGB(x, y, avgColor);
                
            }
         }
    }
    
    
    
    
}
