/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie.MacroActions;

import cosc202.andie.*;

import cosc202.andie.ImageOperation;
import cosc202.andie.MacroAction;
import cosc202.andie.SharpenFilter;
import java.awt.image.BufferedImage;

/**
 *
 * @author winnie
 */
public class ResizeMacroAction implements ImageOperation, MacroAction {

    private double scale;

    private static final long serialVersionUID = 1L;

    public ResizeMacroAction(double scale) {
        this.scale = scale;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {

        return new ResizeOperation(scale).apply(input);
    }

}
