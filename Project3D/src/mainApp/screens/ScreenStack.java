package mainApp.screens;

import mainApp.GameEngine;
import mainApp.frames.AspectFrame;
import mainApp.listeners.ScreenStackListener;
import mainApp.windows.EyeWindow;
import mainApp.windows.WindowTDC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

public class ScreenStack extends ScreenTDC{
    HashMap<String, WindowTDC> windowMap = new HashMap<String, WindowTDC>();
    WindowTDC currentWindow;
    String currentKey = "0";

    public ScreenStack(){
        super(new CardLayout());
        this.setPreferredSize(new Dimension(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT));
        this.addListeners();
        this.setupKeyBinds();
        addGameWindow();
    }

    private void addListeners(){
        ScreenStackListener listener = new ScreenStackListener(this);
        this.addMouseListener(listener);
        this.addMouseMotionListener(listener);
        this.addKeyListener(listener);
        Timer timer = new Timer(AspectFrame.DELAY_MS, listener);
        timer.start();
    }

    public void goToScreen(int index){
        CardLayout cl = (CardLayout)(this.getLayout());
        cl.show(this, "" + index);
    }

    private void addGameWindow(){
        windowMap.put("0", new EyeWindow(new GameEngine()));
        this.add(windowMap.get("0"), "0");
        currentWindow = windowMap.get("0");
    }

    @Override
    public void mouseMovement(int x, int y) {
        currentWindow.mouseMovement(x,y);
    }

    @Override
    public void handleClick(int x, int y) {
        currentWindow.handleClick(x, y);
    }

    @Override
    public void doGameTick() {
        super.doGameTick();
        currentWindow.doGameTick();
    }

    @Override
    public void triggerHeldInput(int key) {
        currentWindow.triggerHeldInput(key);
    }

    public void keyPressed(int keyCode, int modifiers) {
        System.out.println(keyCode);
    }

    public void keyTyped(char keyChar) {
        System.out.println(keyChar);
    }

    private void setupKeyBinds() {
        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('r'), "rotateTower");
        this.getActionMap().put("rotateTower", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("r");
            }
        });
    }


    //REKEYBIND VIA KEY PRESSED
    ////this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyCode, modifiers), "rotateTower");
}
