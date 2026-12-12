package mainApp.screens.screenCards;

import mainApp.GameEngine;
import mainApp.windows.EyeWindow;

import javax.swing.*;

public class GameScreen extends ScreenCardTDC {

    JLayeredPane layeredPane;
    GameEngine gameEngine;

    EyeWindow eyeWindow;
    public GameScreen(){
        super();
        layeredPane = new JLayeredPane();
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
        eyeWindow.doGameTick();
    }

    @Override
    public void triggerHeldInput(int key) {
        eyeWindow.triggerHeldInput(key);
    }

    public void initializeComponents(){
        //Initialization
        gameEngine = new GameEngine();
        eyeWindow = new EyeWindow(gameEngine);


        //Windows
        System.out.println(this.getWidth());
        System.out.println(this.getHeight());
//        eyeWindow.setBounds(0,0,this.getWidth(),this.getHeight());
        layeredPane.add(eyeWindow, JLayeredPane.DEFAULT_LAYER);


        //Menus


        //Final
        this.add(layeredPane);
    }
}
