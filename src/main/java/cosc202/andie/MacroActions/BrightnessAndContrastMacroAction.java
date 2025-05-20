/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie.MacroActions;

import cosc202.andie.BrightnessAndContrast;
import cosc202.andie.MacroAction;
import java.awt.image.BufferedImage;

/**
 *
 * @author claybyrne
 */
public class BrightnessAndContrastMacroAction implements MacroAction, java.io.Serializable {
    private int brightness;
    private int contrast;
    public BrightnessAndContrastMacroAction(int brightness, int contrast) {
        this.brightness = brightness;
        this.contrast = contrast;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new BrightnessAndContrast(brightness, contrast).apply(input);
    }
}
    

