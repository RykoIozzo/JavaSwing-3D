package mainApp.launchers;

import mainApp.TDCPackage.AngleTDC;
import mainApp.frames.AspectFrame;
import mainApp.listeners.ScreenStackKeyListener;

import javax.swing.*;
import java.awt.*;

public class TestLauncher {

    public static void main(String args[]) {
        JFrame frame = new JFrame("CSSE220 Project Version Chooser");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT);
        frame.setVisible(true);

//        // Create a JLayeredPane to manage the layering of components.
//        JLayeredPane layeredPane = new JLayeredPane();
//        frame.add(layeredPane); // Add the JLayeredPane to the JFrame.
//
//        // Create three colored panels to add to the layered pane.
//        JPanel panel1 = createColoredPanel(Color.RED, 100, 100, 200, 200);
//        JPanel panel2 = createColoredPanel(Color.GREEN, 150, 150, 200, 200);
//        JPanel panel3 = createColoredPanel(Color.BLUE, 200, 200, 200, 200);
//
//        // Add the panels to the layered pane with different layer values.
//        // The layers determine the stacking order of the panels.
//        layeredPane.add(panel1, JLayeredPane.DEFAULT_LAYER);
//        layeredPane.add(panel2, JLayeredPane.PALETTE_LAYER);
//        layeredPane.add(panel3, JLayeredPane.MODAL_LAYER);

        JPanel test = new JPanel();
        frame.addKeyListener(new ScreenStackKeyListener(null));
        frame.add(test);
    }

    private static JPanel createColoredPanel(Color color, int x, int y, int width, int height) {
        // Create a colored JPanel with specified color and position.
        JPanel panel = new JPanel();
        panel.setBackground(color);
        panel.setBounds(x, y, width, height);
        return panel;
    }
}