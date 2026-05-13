package ru.handlers;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public interface MouseHandler {
    void handleMouseClick(MouseEvent e, BufferedImage image);
    void handleMousePress(MouseEvent e, BufferedImage image);
    void handleMouseRelease(MouseEvent e, BufferedImage image);
    void handleMouseEnter(MouseEvent e, BufferedImage image);
    void handleMouseExit(MouseEvent e, BufferedImage image);
}