package mainApp.screens.screenCards;

import mainApp.GameEngine;
import mainApp.interpretor.GameInterpreter;
import mainApp.windows.EyeWindow;

import javax.swing.*;

public class GameScreen extends ScreenCardTDC {

    //Base
    JLayeredPane layeredPane;
    GameEngine gameEngine;

    //Components
    EyeWindow eyeWindow;

    //

    public GameScreen(){
        super();
        layeredPane = new JLayeredPane();
        gameEngine = new GameEngine();
        interpreter = new GameInterpreter(gameEngine);
        eyeWindow = new EyeWindow(gameEngine);
        layeredPane.add(eyeWindow, JLayeredPane.DEFAULT_LAYER);
        this.add(layeredPane);
    }

    @Override
    public void mouseMovement(int x, int y) {
        eyeWindow.mouseMovement(x,y);
    }

    @Override
    public void handleClick(int x, int y) {
        eyeWindow.handleClick(x,y);
    }

    @Override
    public void doGameTick() {
        interpreter.doGameTick();
        gameEngine.doGameTick();
        this.repaint();
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x,y,width,height);
        eyeWindow.setBounds(x,y,width,height);
    }
}
