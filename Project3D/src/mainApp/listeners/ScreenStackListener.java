package mainApp.listeners;

import mainApp.TDCPackage.InputTDC;
import mainApp.screens.ScreenStack;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

public class ScreenStackListener implements KeyListener, ActionListener, MouseListener, MouseMotionListener {

    private ScreenStack screenStack;
    private int x;
    private int y;

    private HashMap<Integer, Integer> inputsHeld = new HashMap<Integer, Integer>();

    //TODO Cursor_Overestimate Diagnostic
    public static final int CURSOR_UNDERESTIMATE = 175;

    public ScreenStackListener(ScreenStack screen){
        screenStack = screen;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if(!inputsHeld.containsKey(keyCode)){
            inputsHeld.put(keyCode, 0);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        inputsHeld.remove(keyCode);
        System.exit(0);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        screenStack.handleClick(e.getX(), e.getY());
        screenStack.tog();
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
        mouseMoved(e);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        int prevX = x;
        int prevY = y;
        x = e.getXOnScreen();
        y = e.getYOnScreen();
        
        if (screenStack.isFullscreen()) {
            prevX = getScreenWidth() / 2;
            try {
                (new Robot()).mouseMove(prevX, getScreenHeight() / 2);
            }
            catch (AWTException ex) {
            }
            //x+= (175);
        }
        screenStack.mouseMovement(x - prevX, y - prevY);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        //Tick up Inputs Held
        for(Integer key : inputsHeld.keySet()){
            inputsHeld.replace(key, inputsHeld.get(key) + 1);
            screenStack.triggerHeldInput(key);
        }

        screenStack.doGameTick();
        //System.out.println("TICK");
    }

    protected int getScreenWidth(){
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = (int) Math.ceil(screenSize.getWidth());
        return screenWidth;
    }

    protected int getScreenHeight(){
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = (int) Math.ceil(screenSize.getHeight());
        return screenWidth;
    }
}
