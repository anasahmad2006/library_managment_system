package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoundedPanel extends JPanel {
    private int cornerRadius;
    private Color baseColor;
    private Color hoverColor;

    public RoundedPanel(int radius) {
        this.cornerRadius = radius;
        setOpaque(false);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (baseColor == null) baseColor = getBackground();


                hoverColor = new Color(
                        Math.min(baseColor.getRed() + 25, 255),
                        Math.min(baseColor.getGreen() + 25, 255),
                        Math.min(baseColor.getBlue() + 25, 255)
                );

                setBackground(hoverColor);
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (baseColor != null) {
                    setBackground(baseColor);
                    repaint();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graphics = (Graphics2D) g;


        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        graphics.setColor(getBackground());
        graphics.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
    }
}