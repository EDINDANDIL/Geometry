package ru.part2;


import ru.handlers.MouseHandler;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class Adapter3 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {
    }

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        WritableRaster writableRaster = image.getRaster();
        int[] pixel = new int[3];

        int stripeWidth = 20;
        int gapWidth = 20;
        int H = image.getHeight();
        int W = image.getWidth();
        int centerX = W / 2;
        int centerY = H / 2;
        int radius = H / 4;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                writableRaster.getPixel(x, y, pixel);

                double dx = x - centerX;
                double dy = y - centerY;
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance <= radius) {
                    pixel[0] = 255;
                    pixel[1] = 110;
                    pixel[2] = 0;
                }
                else if ((x % (stripeWidth + gapWidth) < stripeWidth) && Math.abs(y - H / 2) <= H / 4) {
                    pixel[0] = 130;
                    pixel[1] = 203;
                    pixel[2] = 69;
                }

                writableRaster.setPixel(x, y, pixel);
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


