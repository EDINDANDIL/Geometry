package ru.part4;

import ru.handlers.MouseHandler;

import javax.imageio.ImageIO;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.File;
import java.io.IOException;

public class Adapter2 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {

    }

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {

        WritableRaster raster = image.getRaster();
        int[] pixel = new int[3];

        int width = image.getWidth();
        int height = image.getHeight();

        int centerX = width / 2;
        int centerY = height / 2;

        double startRadius = height / 12.0;

        double maxDistanceX = Math.max(centerX, width - centerX);
        double maxDistanceY = Math.max(centerY, height - centerY);
        double maxRadius = Math.sqrt(maxDistanceX * maxDistanceX + maxDistanceY * maxDistanceY);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                raster.getPixel(x, y, pixel);

                double dx = x - centerX;
                double dy = y - centerY;
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance > startRadius) {
                    double t = (distance - startRadius) / (maxRadius - startRadius);
                    t *= 1.5;
                    t = Math.max(0, Math.min(1, t));

                    pixel[0] = (int) (pixel[0] * (1 - t) + 255 * t);
                    pixel[1] = (int) (pixel[1] * (1 - t) + 255 * t);
                    pixel[2] = (int) (pixel[2] * (1 - t) + 255 * t);

                    raster.setPixel(x, y, pixel);
                }
            }
        }
    }

    @Override
    public void handleMouseRelease(MouseEvent e, BufferedImage image) {}

    @Override
    public void handleMouseEnter(MouseEvent e, BufferedImage image) {}

    @Override
    public void handleMouseExit(MouseEvent e, BufferedImage image) {}
}
