package mainApp.listeners;

import mainApp.screens.ScreenStack;
import mainApp.screens.ScreenTDC;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class ScreenStackKeyListener implements KeyListener {
    private ScreenStack screenStack;

    public ScreenStackKeyListener(ScreenStack screen){
        screenStack = screen;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        System.out.println("TYPED");
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("PRESSED");
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
