package mainApp.windows;

import mainApp.GameEngine;

import java.awt.*;

public class EyeWindow extends WindowTDC {
    private GameEngine gameEngine;

    public EyeWindow(GameEngine gameEngine){
        System.out.println("Created Window");
        this.gameEngine = gameEngine;
    }

    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.fillRect(0,0,this.getWidth() / 2, this.getHeight());
        g2.setColor(Color.RED);
        g2.drawRect(300 + gameEngine.getX(),300 + gameEngine.getY(),2,2);
        g2.fillRect(300 + ((int) (Math.cos(gameEngine.getTheta()) * 100))+ gameEngine.getX(), 300 + ((int) (Math.sin(gameEngine.getTheta()) * 100)) + gameEngine.getY(), 10, 10);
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
        //this.repaint();
    }

    @Override
    public void triggerHeldInput(int key) {
        gameEngine.triggerHeldInput(key);
    }
}
