package ru.part3;

import ru.handlers.MouseHandler;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class Adapter4 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {

    }

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        WritableRaster writableRaster = image.getRaster();
        int[] pixel = new int[3];

        int[] min = {255, 255, 255};
        int[] max = {0, 0, 0};

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                writableRaster.getPixel(x, y, pixel);
                for (int c = 0; c < 3; c++) {
                    min[c] = Math.min(min[c], pixel[c]);
                    max[c] = Math.max(max[c], pixel[c]);
                }
            }
        }

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                writableRaster.getPixel(x, y, pixel);

                for (int c = 0; c < 3; c++) {
                    int range = max[c] - min[c];
                    if (range > 0) {
                        pixel[c] = (pixel[c] - min[c]) * 255 / range;
                        pixel[c] = Math.min(255, Math.max(0, pixel[c]));
                    }
                }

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
