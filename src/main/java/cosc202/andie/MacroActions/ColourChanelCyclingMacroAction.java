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
    public class ColourChanelCyclingMacroAction implements MacroAction, java.io.Serializable {
    private String argbRequest;

    public ColourChanelCyclingMacroAction(String argbRequest) {
        this.argbRequest = argbRequest;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new ColourChanelCycling(argbRequest).apply(input);
    }

}

