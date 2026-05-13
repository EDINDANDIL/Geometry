package ru.part1;



import ru.handlers.MouseHandler;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class Adapter3 implements MouseHandler {

    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {
    }

    private void applyColorStripes(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        int stripWidth = width / 3;

        WritableRaster raster = image.getRaster();
        int[] pixel = new int[3];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                raster.getPixel(x, y, pixel);

                int brightness = (pixel[0] + pixel[1] + pixel[2]) / 3;

                if (x < stripWidth) {
                    pixel[0] = brightness;
                    pixel[1] = 0;
                    pixel[2] = 0;
                } else if (x < 2 * stripWidth) {
                    pixel[0] = 0;
                    pixel[1] = brightness;
                    pixel[2] = 0;
                } else {
                    pixel[0] = 0;
                    pixel[1] = 0;
                    pixel[2] = brightness;
                }

                pixel[0] = Math.max(0, Math.min(255, pixel[0]));
                pixel[1] = Math.max(0, Math.min(255, pixel[1]));
                pixel[2] = Math.max(0, Math.min(255, pixel[2]));

                raster.setPixel(x, y, pixel);
            }
        }
    }
    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        applyColorStripes(image);
    }

    @Override
    public void handleMouseRelease(MouseEvent e, BufferedImage image) {}

    @Override
    public void handleMouseEnter(MouseEvent e, BufferedImage image) {}

    @Override
    public void handleMouseExit(MouseEvent e, BufferedImage image) {}
}