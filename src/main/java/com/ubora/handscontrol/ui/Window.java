/** 
 
package com.ubora.handscontrol.ui;

import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;


public class Window {

    public Window() {
        HighGui.namedWindow("Original");
        HighGui.namedWindow("Gris");
    }

    public void show(String name, Mat img) {
        HighGui.imshow(name, img);
    }

    public void close() {
        HighGui.destroyAllWindows();
    }
}
*/
package com.ubora.handscontrol.ui;

import org.opencv.core.Mat;


import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;


public class Window {

    private JFrame frame;
    private JLabel label;

    public Window(String title) {
        frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        label = new JLabel();
        frame.getContentPane().add(label);

        frame.setSize(800, 600);
        frame.setVisible(true);
    }

    public void show(Mat mat) {
        Image img = toBufferedImage(mat);
        if (img != null) {
            label.setIcon(new ImageIcon(img));
        }
    }

    private Image toBufferedImage(Mat m) {

        int type = BufferedImage.TYPE_3BYTE_BGR;

        if (m.channels() == 1) {
            type = BufferedImage.TYPE_BYTE_GRAY;
        }

        byte[] data = new byte[m.rows() * m.cols() * m.channels()];
        m.get(0, 0, data);

        BufferedImage img =
            new BufferedImage(m.cols(), m.rows(), type);

        img.getRaster().setDataElements(0, 0,
                m.cols(), m.rows(), data);

        return img;
    }

    public void close() {
        frame.dispose();
    }
}
