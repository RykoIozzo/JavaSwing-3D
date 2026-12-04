package mainApp.screens;

import mainApp.GameEngine;
import mainApp.frames.AspectFrame;
import mainApp.windows.EyeWindow;
import mainApp.windows.WindowListener;
import mainApp.windows.WindowTDC;

import javax.swing.*;
import java.awt.*;

public class GameScreen extends ScreenTDC{

    WindowTDC eyeWindow;
    public GameScreen(){
        super();
        addGameWindow();
    }

    private void addGameWindow(){
        eyeWindow = new EyeWindow(new GameEngine());
        WindowListener advanceListener = new WindowListener(eyeWindow);
        Timer timer = new Timer(AspectFrame.DELAY_MS, advanceListener);
        timer.start();
        this.add(eyeWindow, "0");
    }

    public void paintComponent(Graphics g) {
        eyeWindow.repaint();
    }
}
