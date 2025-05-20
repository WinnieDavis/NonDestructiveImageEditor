/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie.MacroActions;

import cosc202.andie.*;
import cosc202.andie.DrawOperations.DrawLineOperation;
import cosc202.andie.DrawOperations.DrawOvalOperation;
import cosc202.andie.DrawOperations.DrawRectangleOperation;

import cosc202.andie.ImageOperation;
import cosc202.andie.MacroAction;
import cosc202.andie.SharpenFilter;
import java.awt.Color;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

/**
 *
 * @author winnie
 */
public class DrawMacroAction implements ImageOperation, MacroAction {

    private Integer x, y, w, h, textSize;
    private String shape, pendingText;
    private Color color, textBoxCol;
    private Point start, end;

    private static final long serialVersionUID = 1L;

    public DrawMacroAction(String shape, Integer x, Integer y, Integer w, Integer  h,  Color color, Point start, Point end, Color textBoxCol, Integer textSize, String pendingText) {
        this.shape = shape;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.start = start;
        this.end = end;
        this.color = color;
        this.textBoxCol = textBoxCol;
        this.textSize = textSize;
        this.pendingText = pendingText;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {
        if(shape != null){
        switch (shape) {
            case "rectangle":
                return new DrawRectangleOperation(new Rectangle(x, y, w, h), color).apply(input);
            case "oval":
                return new DrawOvalOperation(new Rectangle(x, y, w, h), color).apply(input);
            case "line":
                return new DrawLineOperation(start, end, color).apply(input);
            default:
                break;
        }
        } 
        return new TextBoxOperation(pendingText, x, y, color, textBoxCol, textSize).apply(input);

}   

}
