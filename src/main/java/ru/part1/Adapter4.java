package ru.part1;


import ru.handlers.MouseHandler;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.stream.IntStream;

public class Adapter4 implements MouseHandler {
    @Override
    public void handleMouseClick(MouseEvent e, BufferedImage image) {}

    @Override
    public void handleMousePress(MouseEvent e, BufferedImage image) {
        drawGreenHistogramOnImage(image);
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

    private void drawGreenHistogramOnImage(BufferedImage image) {
        int[] greenHist = new int[256];
        WritableRaster raster = image.getRaster();
        int[] pixel = new int[3];

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                raster.getPixel(x, y, pixel);
                int green = pixel[1];
                greenHist[green]++;
            }
        }

        int max = IntStream.of(greenHist).max().getAsInt();

        Graphics2D g = image.createGraphics();

        int histWidth = image.getWidth() / 2;
        int histHeight = image.getHeight() / 2;

        int offsetX = 0;
        int offsetY = 0;

        g.setColor(Color.GREEN);

        for (int i = 0; i < 256; i++) {
            int barHeight = (int) ((double) greenHist[i] / max * histHeight);
            int x = offsetX + i * histWidth / 256;
            int y = offsetY + histHeight - barHeight;
            int nextX = offsetX + (i + 1) * histWidth / 256;
            int barWidth = Math.max(1, nextX - x);
            g.fillRect(x, y, barWidth, barHeight);
        }
        g.dispose();
    }
}
