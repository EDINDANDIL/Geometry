package ru.part3;

import ru.handlers.MouseHandler;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class Adapter3 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {}

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        WritableRaster raster = image.getRaster();

        int[] pixel = new int[3];

        for (int y = 0; y < image.getHeight(); y ++) {
            for (int x = 0; x< image.getWidth(); x ++) {
                raster.getPixel(x, y, pixel);
                int brightness = (pixel[0] + pixel[1] + pixel[2]) / 3;
                int gray;
                if (brightness < 64) {
                    gray = 0;
                } else if (brightness < 128) {
                    gray = 85;
                } else if (brightness < 192) {
                    gray = 170;
                } else {
                    gray = 255;
                }
                pixel[0] = gray;
                pixel[1] = gray;
                pixel[2] = gray;

                raster.setPixel(x, y, pixel);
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
