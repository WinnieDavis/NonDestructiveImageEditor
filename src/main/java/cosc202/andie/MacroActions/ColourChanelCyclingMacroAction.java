/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.*;
import java.awt.Color;

/**
 *
 * @author winnie
 */
public class ColourChanelCyclingMacroAction implements ImageOperation, MacroAction {

    private static final long serialVersionUID = 1L;
    private String argbRequest;

    public ColourChanelCyclingMacroAction(String argbRequest) {
        this.argbRequest = argbRequest;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        System.out.println("Applying ColourChanelCyclingMacroAction with: " + argbRequest);
        return new ColourChanelCycling(argbRequest).apply(input);
    }

   

}
