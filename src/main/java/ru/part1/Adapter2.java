package ru.part1;


import ru.handlers.MouseHandler;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class Adapter2 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {
    }

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        WritableRaster writableRaster = image.getRaster();
        int[] pixel = new int[3];

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                writableRaster.getPixel(x, y, pixel);

                pixel[0] = Math.min(255, (int) (1.1 * pixel[0]));
                pixel[1] = Math.min(255, (int) (1.1 * pixel[1]));
                pixel[2] = Math.min(255, (int) (1.1 * pixel[2]));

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

