/*
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;


import java.awt.image.BufferedImage;

/**
 *
 * @author winnie
 */
public class CropMacroAction implements ImageOperation, MacroAction {

    private static final long serialVersionUID = 1L;
      private int x, y, width, height;

    public CropMacroAction(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
         return new CropOperation(x, y, width, height).apply(input);
    }

    
}
