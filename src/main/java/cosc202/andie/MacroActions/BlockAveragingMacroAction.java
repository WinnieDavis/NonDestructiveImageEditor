
package cosc202.andie;
import cosc202.andie.MacroAction;
import cosc202.andie.MedianFilter;
import java.awt.image.BufferedImage;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author winnie
 */
public class BlockAveragingMacroAction implements  ImageOperation, MacroAction  {
    private static final long serialVersionUID = 1L;
    private int width;
    private int height;
 
    public BlockAveragingMacroAction(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new BlockAverage(width, height).apply(input);
    }


}


