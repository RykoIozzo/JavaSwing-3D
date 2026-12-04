package mainApp.screens;

import mainApp.GameEngine;
import mainApp.frames.AspectFrame;
import mainApp.windows.EyeWindow;
import mainApp.windows.WindowListener;

import javax.swing.*;
import java.awt.*;

/**
 * Class: ScreenTDC
 * <br> Purpose:
 * <br> Description: Repaints every GameTick
 */
public class ScreenTDC extends JPanel {
    private GameEngine gameEngine;

    public ScreenTDC(){
        super(new CardLayout());
        this.setPreferredSize(new Dimension(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT));
    }

    public GameEngine extractGameEngine(){
        return gameEngine;
    }
}
