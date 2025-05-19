/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.Serializable;

/**
 * An image operation that draws text at a specific location on the image.
 * <p>
 * This supports optional background color behind the text, as well as basic
 * font styling like size. Text will be centered on the given (x, y) point.
 * </p>
 * <p>
 * The operation uses anti-aliasing for smoother rendering.
 * </p>
 *
 * @author kimda337
 */
public class TextBoxOperation implements ImageOperation, Serializable {

    private String text;
    private int x, y;
    private Color textColor;
    private Color backgroundColor;
    private int fontSize;

    /**
     * Create a new TextBoxOperation.
     *
     * @param text The text to draw.
     * @param x Horizontal center of the text.
     * @param y Vertical center of the text.
     * @param textColor The color of the text.
     * @param backgroundColor Optional background color. Can be null.
     * @param fontSize Font size in points.
     */
    public TextBoxOperation(String text, int x, int y, Color textColor, Color backgroundColor, int fontSize) {
        this.text = text;
        this.x = x;
        this.y = y;
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.fontSize = fontSize;
    }

    /**
     * Apply the operation to draw the text on a new copy of the input image.
     *
     * @param input The source image to modify.
     * @return A new image with the text drawn.
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        BufferedImage newImage = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());
        Graphics2D g = newImage.createGraphics();
        g.drawImage(input, 0, 0, null);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setFont(new Font("Helvetica Neue", Font.PLAIN, fontSize));
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(text) + 1;
        int textHeight = fm.getHeight();
        int textX = x - textWidth / 2;
        int textY = y + textHeight / 2 - fm.getDescent();

        if (backgroundColor != null) {
            g.setColor(backgroundColor);
            g.fillRect(textX, textY - textHeight + fm.getDescent(), textWidth, textHeight);
        }
        g.setColor(textColor);
        g.drawString(text, textX, textY);
        g.dispose();
        return newImage;
    }
}
