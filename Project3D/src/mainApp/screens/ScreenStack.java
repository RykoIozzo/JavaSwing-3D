package mainApp.screens;

import mainApp.GameEngine;
import mainApp.frames.AspectFrame;
import mainApp.listeners.ScreenStackKeyListener;
import mainApp.listeners.ScreenStackMouseListener;
import mainApp.windows.EyeWindow;
import mainApp.windows.WindowListenerMy;
import mainApp.windows.WindowTDC;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class ScreenStack extends ScreenTDC{

    HashMap<String, WindowTDC> windowMap = new HashMap<String, WindowTDC>();
    WindowTDC currentWindow;
    String currentKey = "0";

    public ScreenStack(){
        super(new CardLayout());
        this.setPreferredSize(new Dimension(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT));
        this.addListeners();
        addGameWindow();
    }

    private void addListeners(){
        ScreenStackMouseListener mouseListener = new ScreenStackMouseListener(this);
        this.addMouseListener(mouseListener);
        this.addMouseMotionListener(mouseListener);
        this.addKeyListener(new ScreenStackKeyListener(this));
    }

    private void addKeyListenerX(){

    }

    public void goToScreen(int index){
        CardLayout cl = (CardLayout)(this.getLayout());
        cl.show(this, "" + index);
    }

    private void addGameWindow(){
        windowMap.put("0", new EyeWindow(new GameEngine()));
        WindowListenerMy advanceListener = new WindowListenerMy(windowMap.get("0"));
        Timer timer = new Timer(AspectFrame.DELAY_MS, advanceListener);
        timer.start();
        this.add(windowMap.get("0"), "0");



        currentWindow = windowMap.get("0");
    }

    @Override
    public void mouseMovement(int x, int y) {
        currentWindow.mouseMovement(x,y);
    }

    @Override
    public void handleClick(int x, int y) {
//        if(x > this.getWidth() / 2){
//            System.out.println("Outer");
//            goFullscreen();
//        }
//        else{
//            goWindowed();
//        }
        currentWindow.handleClick(x, y);
    }
}
