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
public class GaussianBlurMacroAction implements ImageOperation, MacroAction {

    private static final long serialVersionUID = 1L;
    private int radius;

    public GaussianBlurMacroAction(int radius) {
        this.radius = radius;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new GaussianBlur(radius).apply(input);
    }

}
