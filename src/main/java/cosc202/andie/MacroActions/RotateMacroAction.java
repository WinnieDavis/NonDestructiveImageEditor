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
public class RotateMacroAction implements ImageOperation, MacroAction {

    private static final long serialVersionUID = 1L;
    private int angle;

    public RotateMacroAction(int angle) {
        this.angle = angle;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new RotateOperation(angle).apply(input);
    }

    
}
