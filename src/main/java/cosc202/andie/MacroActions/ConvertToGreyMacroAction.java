/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.*;
import java.awt.Color;
import java.awt.image.BufferedImage;

/**
 *
 * @author winnie
 */
    public class ConvertToGreyMacroAction implements  ImageOperation, MacroAction   {
        private static final long serialVersionUID = 1L;

    public ConvertToGreyMacroAction() {
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new ConvertToGrey().apply(input);
    }
    

}

