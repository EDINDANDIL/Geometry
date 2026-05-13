package ru.part3;

import ru.handlers.MouseHandler;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class Adapter1 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {}

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        WritableRaster writableRaster = image.getRaster();
        int[] pixel = new int[3];
        int[] nextPixel = new int[3];

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth() - 1; x++) {
                writableRaster.getPixel(x, y, pixel);
                writableRaster.getPixel(x + 1, y, nextPixel);

                pixel[0] = Math.max(0, Math.min(255, pixel[0] - nextPixel[0] + 128));
                pixel[1] = Math.max(0, Math.min(255, pixel[1] - nextPixel[1] + 128));
                pixel[2] = Math.max(0, Math.min(255, pixel[2] - nextPixel[2] + 128));

                writableRaster.setPixel(x, y, pixel);
            }
        }
    }

    @Override
    public void handleMouseRelease(MouseEvent e, BufferedImage image) {
    }

    @Override
    public void handleMouseEnter(MouseEvent e, BufferedImage image) {
    }

    @Override
    public void handleMouseExit(MouseEvent e, BufferedImage image) {
    }
}
