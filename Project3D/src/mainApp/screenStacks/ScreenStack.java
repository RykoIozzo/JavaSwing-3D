package mainApp.screenStacks;

import mainApp.GameEngine;
import mainApp.frames.AspectFrame;
import mainApp.listeners.ScreenStackListener;
import mainApp.windows.EyeWindow;
import mainApp.windows.WindowTDC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

public class ScreenStack extends ScreenStackTDC {
    HashMap<String, WindowTDC> screenMap = new HashMap<String, WindowTDC>();
    WindowTDC currentScreen;

    public ScreenStack(){
        super(new CardLayout());
        this.setPreferredSize(new Dimension(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT));
        this.addListeners();
        this.setupKeyBinds();
        addGameWindow();
    }

    private void addListeners(){
        ScreenStackListener listener = new ScreenStackListener(this, frame);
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
        screenMap.put("0", new EyeWindow(new GameEngine()));
        this.add(screenMap.get("0"), "0");
        currentScreen = screenMap.get("0");
    }

    @Override
    public void mouseMovement(int x, int y) {
        currentScreen.mouseMovement(x,y);
    }

    @Override
    public void handleClick(int x, int y) {
        currentScreen.handleClick(x, y);
    }

    @Override
    public void doGameTick() {
        super.doGameTick();
        currentScreen.doGameTick();
    }

    @Override
    public void triggerHeldInput(int key) {
        currentScreen.triggerHeldInput(key);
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
