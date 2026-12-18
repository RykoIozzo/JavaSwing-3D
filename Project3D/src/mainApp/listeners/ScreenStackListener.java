package mainApp.listeners;

import mainApp.frames.FrameTDC;
import mainApp.screens.screenStacks.ScreenStack;

import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

/**
 * Class: ScreenStackListener
 * <br> Purpose: Translates Inputs into something GameEngine can read
 */
public class ScreenStackListener implements KeyListener, ActionListener, MouseListener, MouseMotionListener {

    private ScreenStack screenStack;

    private int x;
    private int y;
    private int prevX;
    private int prevY;

    private int cursorBehavior = 0;
    public static final int CURSOR_UNRESTRICTED = 0;
    public static final int CURSOR_RESTRICTED = 1;
    public static final int CURSOR_BOUND = 2;

    public ScreenStackListener(ScreenStack screen, FrameTDC frame){
        screenStack = screen;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        screenStack.keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        screenStack.keyReleased(e);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        screenStack.handleClick(e);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        screenStack.mousePressed(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        screenStack.mouseReleased();
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        prevX = e.getX();
        prevY = e.getY();
        screenStack.requestFocus();
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        mouseMoved(e);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        int prevX = x;
        int prevY = y;
        x = e.getXOnScreen();
        y = e.getYOnScreen();
        if (cursorBehavior == CURSOR_BOUND) {
            prevX = getScreenStackCenterX();
            prevY = getScreenStackCenterY();
            try {
                (new Robot()).mouseMove(prevX, prevY);
            }
            catch (AWTException ex) {
            }
        }
        screenStack.mouseMovement(x - prevX, y - prevY);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        screenStack.doGameTick();
    }

    protected int getScreenStackCenterX(){
        int screenWidth = screenStack.getWidth();
        int screenX = screenStack.getX();
        return screenX + screenWidth / 2;
    }

    protected int getScreenStackCenterY(){
        int screenHeight = screenStack.getHeight();
        int screenY = screenStack.getY();
        return screenY + screenHeight / 2;
    }

    public void setCursorBehavior(int behavior){
        cursorBehavior = behavior;
    }
}
