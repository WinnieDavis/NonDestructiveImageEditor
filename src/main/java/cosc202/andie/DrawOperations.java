/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

/**
 *
 * @author tkwk0
 */
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.Serializable;

public class DrawOperations {

    public static class DrawRectangleOperation implements ImageOperation, Serializable {
        private Rectangle rect;
        private Color color;

        public DrawRectangleOperation(Rectangle rect, Color color) {
            this.rect = rect;
            this.color = color;
        }

        @Override
        public BufferedImage apply(BufferedImage input) {
            Graphics2D g = input.createGraphics();
            g.setColor(color);
            g.fillRect(rect.x, rect.y, rect.width, rect.height);
            g.dispose();
            return input;
        }
    }

    public static class DrawOvalOperation implements ImageOperation, Serializable {
        private Rectangle rect;
        private Color color;

        public DrawOvalOperation(Rectangle rect, Color color) {
            this.rect = rect;
            this.color = color;
        }

        @Override
        public BufferedImage apply(BufferedImage input) {
            Graphics2D g = input.createGraphics();
            g.setColor(color);
            g.fillOval(rect.x, rect.y, rect.width, rect.height);
            g.dispose();
            return input;
        }
    }

    public static class DrawLineOperation implements ImageOperation, Serializable {
        private Point start, end;
        private Color color;

        public DrawLineOperation(Point start, Point end, Color color) {
            this.start = start;
            this.end = end;
            this.color = color;
        }

        @Override
        public BufferedImage apply(BufferedImage input) {
            Graphics2D g = input.createGraphics();
            g.setColor(color);
            g.drawLine(start.x, start.y, end.x, end.y);
            g.dispose();
            return input;
        }
    }
}
