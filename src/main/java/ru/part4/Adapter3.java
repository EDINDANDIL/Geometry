package ru.part4;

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
        WritableRaster raster = image.getRaster();
        int[] pixel = new int[3];

        int width = image.getWidth();
        int height = image.getHeight();

        int centerX = width / 2;
        int centerY = height / 2;

        double radiusX = width / 10.0;
        double radiusY = height / 12.0;

        double maxNx = Math.max(centerX, width - centerX) / radiusX;
        double maxNy = Math.max(centerY, height - centerY) / radiusY;
        double maxOvalDistance = Math.sqrt(maxNx * maxNx + maxNy * maxNy);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                raster.getPixel(x, y, pixel);

                double dx = x - centerX;
                double dy = y - centerY;

                double nx = dx / radiusX;
                double ny = dy / radiusY;

                double ovalDistance = Math.sqrt(nx * nx + ny * ny);

                if (ovalDistance > 1.0) {
                    double t = (ovalDistance - 1.0) / (maxOvalDistance - 1.0);
                    t *= 2;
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
    public void handleMouseRelease(MouseEvent e, BufferedImage image) {

    }

    @Override
    public void handleMouseEnter(MouseEvent e, BufferedImage image) {

    }

    @Override
    public void handleMouseExit(MouseEvent e, BufferedImage image) {

    }
}
