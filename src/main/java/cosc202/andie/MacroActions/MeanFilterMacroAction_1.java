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
    public class MeanFilterMacroAction_1 implements MacroAction, java.io.Serializable {
    private int radius;

    public MeanFilterMacroAction_1(int radius) {
        this.radius = radius;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        return new MeanFilter(radius).apply(input);
    }


}

