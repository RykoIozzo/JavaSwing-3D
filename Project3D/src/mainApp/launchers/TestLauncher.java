package mainApp.launchers;

import mainApp.GameEngine;
import mainApp.frames.AspectFrame;
import mainApp.windows.EyeWindow;

import javax.swing.*;
import java.awt.*;

public class TestLauncher {

    public static void main(String args[]) {
        JFrame frame = new JFrame("CSSE220 Project Version Chooser");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT);
        frame.setVisible(true);

        JPanel panel = new JPanel(new CardLayout());
        panel.setPreferredSize(new Dimension(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT));
        frame.add(panel);

        JPanel testPanel = new JPanel();
        testPanel.add(new JLabel("TEster"));
        panel.add(testPanel, "0");



        // Create a JLayeredPane to manage the layering of components.
        JLayeredPane layeredPane = new JLayeredPane();
        panel.add(layeredPane, "1"); // Add the JLayeredPane to the JFrame.

        // Create three colored panels to add to the layered pane.
        JPanel panel1 = createColoredPanel(Color.RED, 100, 100, 200, 200);
        JPanel panel2 = createColoredPanel(Color.GREEN, 150, 150, 200, 200);
        JLabel label1 = new JLabel("darn");
        label1.setBounds(1,1,100,100);
        JLabel label2 = new JLabel("DARN");
        label2.setBounds(30,1,100,100);
        layeredPane.add(label1, JLayeredPane.POPUP_LAYER);
        layeredPane.add(label2, JLayeredPane.POPUP_LAYER);
        JPanel panel3 = createColoredPanel(Color.BLUE, 300, 150, 200, 200);

        // Add the panels to the layered pane with different layer values.
        // The layers determine the stacking order of the panels.
        layeredPane.add(panel1, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(panel2, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(panel3, JLayeredPane.MODAL_LAYER);

        CardLayout cl2 = (CardLayout)(panel.getLayout());
        cl2.show(panel, "1");

    }

    private static JPanel createColoredPanel(Color color, int x, int y, int width, int height) {
        // Create a colored JPanel with specified color and position.
        JPanel panel = new JPanel();
        panel.setBackground(color);
        panel.setBounds(x, y, width, height);
        return panel;
    }
}