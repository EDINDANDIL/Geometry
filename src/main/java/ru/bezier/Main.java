package ru.bezier;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class Main extends JFrame implements MouseListener {
    private final BufferedImage image;
    private final WritableRaster writableRaster;
    private int width = 1000;
    private int height = 700;

    private final int[] whitePixel = {255, 255, 255};
    private final int[] blackPixel = {0, 0, 0};

    public Main() {
        setTitle("Кривые Безье");
        setBounds(100, 50, width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        writableRaster = image.getRaster();
        clear();
        addMouseListener(this);

        task3();
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        if (image != null) {
            g.drawImage(image, 0, 0, null);
        }
    }

    private void clear() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                writableRaster.setPixel(x, y, whitePixel);
            }
        }
    }

    private int sign(int x) {return Integer.compare(x, 0);}

    public void line(int x1, int y1, int x2, int y2) {
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);

        if (dx >= dy) {
            if (x1 > x2) {
                int t = x1;
                x1 = x2;
                x2 = t;

                t = y1;
                y1 = y2;
                y2 = t;
            }

            int err = 0;
            int dErr = dy;
            int y = y1;
            int dirY = sign(y2 - y1);

            for (int x = x1; x <= x2; x++) {
                writableRaster.setPixel(x, y, blackPixel);
                err += dErr;
                if (err + err >= dx) {
                    y += dirY;
                    err -= dx;
                }
            }
        } else {
            if (y1 > y2) {
                int t = x1;
                x1 = x2;
                x2 = t;

                t = y1;
                y1 = y2;
                y2 = t;
            }

            int err = 0;
            int dErr = dx;
            int x = x1;
            int dirX = sign(x2 - x1);

            for (int y = y1; y <= y2; y++) {
                writableRaster.setPixel(x, y, blackPixel);
                err += dErr;
                if (err + err >= dy) {
                    x += dirX;
                    err -= dy;
                }
            }
        }
    }

    public void bezie(Point[] points) {
        int oldBx = points[0].x;
        int oldBy = points[0].y;

        for (int i = 1; i <= 1000; i++) {
            double t = i / 1000.0;

            int bx = (int) (
                    (1 - t) * (1 - t) * (1 - t) * points[0].x +
                    3 * t * (1 - t) * (1 - t) * points[1].x +
                    3 * t * t * (1 - t) * points[2].x +
                    t * t * t * points[3].x
            );

            int by = (int) (
                    (1 - t) * (1 - t) * (1 - t) * points[0].y +
                    3 * t * (1 - t) * (1 - t) * points[1].y +
                    3 * t * t * (1 - t) * points[2].y +
                    t * t * t * points[3].y
            );

            line(oldBx, oldBy, bx, by);
            oldBx = bx;
            oldBy = by;
        }
    }

    private void drawSegment(Point p0, Point p1, Point p2, Point p3) {
        Point[] pts = new Point[4];
        pts[0] = p0;
        pts[1] = p1;
        pts[2] = p2;
        pts[3] = p3;
        bezie(pts);
    }

    private void task1() {
        int cx = width / 2;
        int cy = height / 2;
        int rr = 95;
        double k = 0.5522847498;

        int d = (int) (rr * k);

        drawSegment(
                new Point(cx, cy - rr),
                new Point(cx + d, cy - rr),
                new Point(cx + rr, cy - d),
                new Point(cx + rr, cy)
        );

        drawSegment(
                new Point(cx + rr, cy),
                new Point(cx + rr, cy + d),
                new Point(cx + d, cy + rr),
                new Point(cx, cy + rr)
        );

        drawSegment(
                new Point(cx, cy + rr),
                new Point(cx - d, cy + rr),
                new Point(cx - rr, cy + d),
                new Point(cx - rr, cy)
        );

        drawSegment(
                new Point(cx - rr, cy),
                new Point(cx - rr, cy - d),
                new Point(cx - d, cy - rr),
                new Point(cx, cy - rr)
        );
    }

    private void task2() {
        int cx = width / 2;
        int cy = height / 2;
        drawSegment(
                new Point(cx, cy),
                new Point(cx - 70, cy - 70),
                new Point(cx - 70, cy - 140),
                new Point(cx, cy - 140)
        );

        drawSegment(
                new Point(cx, cy - 140),
                new Point(cx + 70, cy - 140),
                new Point(cx + 70, cy - 70),
                new Point(cx, cy)
        );

        drawSegment(
                new Point(cx, cy),
                new Point(cx + 70, cy + 70),
                new Point(cx + 70, cy + 140),
                new Point(cx, cy + 140)
        );

        drawSegment(
                new Point(cx, cy + 140),
                new Point(cx - 70, cy + 140),
                new Point(cx - 70, cy + 70),
                new Point(cx, cy)
        );
    }

    private void task3() {
        int cx = width / 2;
        int cy = height / 2;
        drawSegment(
                new Point(cx, cy - 140),
                new Point(cx, cy - 80),
                new Point(cx - 60, cy + 20),
                new Point(cx - 60, cy + 100)
        );

        drawSegment(
                new Point(cx - 60, cy + 100),
                new Point(cx - 60, cy + 140),
                new Point(cx + 60, cy + 140),
                new Point(cx + 60, cy + 100)
        );

        drawSegment(
                new Point(cx + 60, cy + 100),
                new Point(cx + 60, cy + 20),
                new Point(cx, cy - 80),
                new Point(cx, cy - 140)
        );
    }

    private void task4() {
        int cx = width / 2;
        int cy = height / 2;
        drawSegment(
                new Point(cx - 70, cy - 60),
                new Point(cx - 70, cy - 10),
                new Point(cx - 140, cy + 50),
                new Point(cx - 140, cy + 110)
        );

        drawSegment(
                new Point(cx - 140, cy + 110),
                new Point(cx - 140, cy + 175),
                new Point(cx, cy + 175),
                new Point(cx, cy + 110)
        );

        drawSegment(
                new Point(cx, cy + 110),
                new Point(cx, cy + 50),
                new Point(cx - 70, cy - 10),
                new Point(cx - 70, cy - 60)
        );
    }

    private void task5() {
        int cx = width / 2;
        int cy = height / 2;
        drawSegment(
                new Point(cx, cy - 10),
                new Point(cx - 60, cy + 5),
                new Point(cx - 60, cy - 140),
                new Point(cx + 80, cy - 70)
        );

        drawSegment(
                new Point(cx + 80, cy - 70),
                new Point(cx + 125, cy - 45),
                new Point(cx + 100, cy + 40),
                new Point(cx + 30, cy + 70)
        );

        drawSegment(
                new Point(cx + 30, cy + 70),
                new Point(cx + 10, cy + 80),
                new Point(cx - 10, cy + 95),
                new Point(cx - 25, cy + 110)
        );

        drawSegment(
                new Point(cx - 25, cy + 110),
                new Point(cx - 40, cy + 115),
                new Point(cx - 60, cy + 20),
                new Point(cx, cy - 10)
        );
    }

    public static void main(String[] args) {
        new Main();
    }

    @Override
    public void mouseClicked(MouseEvent e) { }

    @Override
    public void mousePressed(MouseEvent e) { }

    @Override
    public void mouseReleased(MouseEvent e) { }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }
}