package ru;

import ru.handlers.MouseHandler;



import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

class Main extends JFrame implements MouseListener {

    BufferedImage bufferedImage;
    private final MouseHandler mouserHandler;

    public Main(String title, MouseHandler mouseHandler) throws HeadlessException, IOException {
        super(title);
        this.mouserHandler = mouseHandler;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        bufferedImage = ImageIO.read(new File("C:\\Users\\Vasya\\IdeaProjects\\Geometry\\src\\main\\resources\\IMAGES\\nature.png"));
        setSize(bufferedImage.getWidth(), bufferedImage.getHeight());
        addMouseListener(this);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawImage(bufferedImage, 50, 50, null);
    }

    @Override
    public void mouseClicked(MouseEvent e) {mouserHandler.handleMouseClick(e, bufferedImage);}

    @Override
    public void mousePressed(MouseEvent e) {
        mouserHandler.handleMousePress(e, bufferedImage);
        repaint();
    }
    @Override
    public void mouseReleased(MouseEvent e) {mouserHandler.handleMouseRelease(e, bufferedImage);}
    @Override
    public void mouseEntered(MouseEvent e) {mouserHandler.handleMouseEnter(e, bufferedImage);}
    @Override
    public void mouseExited(MouseEvent e) {mouserHandler.handleMouseExit(e, bufferedImage);}
}