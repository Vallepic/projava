package projava;

import java.awt.image.BufferedImage;
import java.awt.Color;
import javax.swing.*;

public class SampleForm2 {

    public static void main(String[] args){
        var frame = new JFrame("drawing");

        var label = new JLabel("test");
        frame.add(label);
        var image = new BufferedImage(600,400, BufferedImage.TYPE_INT_RGB);
        label.setIcon(new ImageIcon(image));

        var graphic = image.createGraphics();

        graphic.drawLine(0,0,600,400);

        graphic.setColor(java.awt.Color.RED);
        graphic.fillRect(300,200,150,100);

        graphic.drawLine(600,0,0,400);

        graphic.setColor(Color.blue);
        graphic.fillOval(100,100,100,100);
        label.repaint();

        frame.pack();
        frame.setVisible(true);
    }
}
