package ru.part4;

import ru.handlers.MouseHandler;

import javax.imageio.ImageIO;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.File;
import java.io.IOException;

public class Adapter1 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {

    }

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        try {
            BufferedImage winterImage = ImageIO.read(new File("C:\\Users\\Vasya\\IdeaProjects\\Geometry\\src\\main\\resources\\IMAGES\\winter.png"));
            mixImages(image, winterImage);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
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

    private void mixImages(BufferedImage natureImage, BufferedImage winterImage) {
        WritableRaster natureRaster = natureImage.getRaster();
        WritableRaster winterRaster = winterImage.getRaster();

        int width = natureImage.getWidth();
        int height = natureImage.getHeight();
        int third = width / 3;

        int[] naturePixel = new int[3];
        int[] winterPixel = new int[3];
        int[] resultPixel = new int[3];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                natureRaster.getPixel(x, y, naturePixel);

                int winterX = x * winterImage.getWidth() / width;
                int winterY = y * winterImage.getHeight() / height;
                winterRaster.getPixel(winterX, winterY, winterPixel);

                if (x < third) {
                    resultPixel[0] = naturePixel[0];
                    resultPixel[1] = naturePixel[1];
                    resultPixel[2] = naturePixel[2];
                } else if (x < 2 * third) {
                    double winterAlpha = (double) (x - third) / third;
                    double natureAlpha = 1.0 - winterAlpha;

                    resultPixel[0] = (int) (naturePixel[0] * natureAlpha + winterPixel[0] * winterAlpha);
                    resultPixel[1] = (int) (naturePixel[1] * natureAlpha + winterPixel[1] * winterAlpha);
                    resultPixel[2] = (int) (naturePixel[2] * natureAlpha + winterPixel[2] * winterAlpha);
                } else {
                    resultPixel[0] = winterPixel[0];
                    resultPixel[1] = winterPixel[1];
                    resultPixel[2] = winterPixel[2];
                }

                natureRaster.setPixel(x, y, resultPixel);
            }
        }
    }
}
