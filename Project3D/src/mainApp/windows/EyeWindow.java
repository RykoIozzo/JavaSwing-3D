package mainApp.windows;

import mainApp.GameEngine;
import mainApp.listeners.ScreenStackKeyListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class EyeWindow extends WindowTDC {
    private GameEngine gameEngine;

    public EyeWindow(GameEngine gameEngine){
        System.out.println("Created Window");
        this.gameEngine = gameEngine;
        setupKeyBinds();
    }

    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.fillRect(0,0,this.getWidth() / 2, this.getHeight());
        g2.setColor(Color.RED);
        g2.drawRect(300,300,2,2);
        g2.fillRect(300 + ((int) (Math.cos(gameEngine.getTheta()) * 100)), 300 + ((int) (Math.sin(gameEngine.getTheta()) * 100)), 10, 10);

    }

    private void setupKeyBinds() {
        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('r'), "rotateTower");
        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('R'), "rotateTower");
        this.getActionMap().put("rotateTower", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //System.out.println("r");
            }
        });
    }

    @Override
    public void mouseMovement(int x, int y) {
        gameEngine.mouseMovement(x,y);
    }

    @Override
    public void handleClick(int x, int y) {
    }

    @Override
    public void doGameTick() {
        gameEngine.doGameTick();
        this.repaint();
    }
}
