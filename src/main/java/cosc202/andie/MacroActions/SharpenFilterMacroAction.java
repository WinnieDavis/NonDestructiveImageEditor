/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.ImageAction.target;
import java.awt.image.BufferedImage;

/**
 *
 * @author winnie
 */
public class SharpenFilterMacroAction implements ImageOperation, MacroAction {

    private static final long serialVersionUID = 1L;

    public SharpenFilterMacroAction() {
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new SharpenFilter().apply(input);
    }

}
