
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
public class RandomScatteringMacroAction implements ImageOperation, MacroAction {

    private static final long serialVersionUID = 1L;
    private int radius;

    public RandomScatteringMacroAction(int radius){
        this.radius = radius;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
          return new RandomScattering(radius).apply(input);
    }

   

}
