/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie.MacroActions;


import cosc202.andie.FlipOperation;
import cosc202.andie.ImageOperation;
import cosc202.andie.MacroAction;
import java.awt.image.BufferedImage;

/**
 *
 * @author winnie
 */
public class FlipMacroAction implements ImageOperation, MacroAction {

    private static final long serialVersionUID = 1L;
    private boolean hori;

    public FlipMacroAction(boolean hori) {
        this.hori = hori;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new FlipOperation(hori).apply(input);
    }

    
}
