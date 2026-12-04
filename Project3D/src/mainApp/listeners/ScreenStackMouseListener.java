package mainApp.listeners;

import mainApp.screens.ScreenStack;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class ScreenStackMouseListener implements MouseMotionListener, MouseListener{

    private ScreenStack screenStack;
    private int x;
    private int y;

    public ScreenStackMouseListener(ScreenStack screenStack){
        this.screenStack = screenStack;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        screenStack.handleClick(e.getX(), e.getY());
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        x = e.getX();
        y = e.getY();
        screenStack.requestFocus();
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        int prevX = x;
        int prevY = y;
        x = e.getX();
        y = e.getY();
        screenStack.mouseMovement(x - prevX, y - prevY);
    }
}
