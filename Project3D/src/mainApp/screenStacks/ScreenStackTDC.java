package mainApp.screenStacks;

import mainApp.frames.FrameTDC;

import javax.swing.*;
import java.awt.*;

/**
 * Class: ScreenTDC
 * <br> Purpose:
 * <br> Description: Repaints every GameTick
 */
public abstract class ScreenStackTDC extends JPanel {
    protected FrameTDC frame;

    public ScreenStackTDC(LayoutManager layout){
        super(layout);
    }
    public ScreenStackTDC(){
        super();
    }

    public void setFrame(FrameTDC frame){
        this.frame = frame;
    }

    public void goFullscreen(){
        frame.goFullscreen();
    }
    public void goWindowed(){
        frame.goWindowed();
    }

    public void tog(){frame.toggleFullscreen();}

    public abstract void mouseMovement(int x, int y);
    public abstract void handleClick(int x, int y);
    public void doGameTick(){}
    public abstract void triggerHeldInput(int key);

    public boolean isFullscreen(){
        return frame.isFullscreen();
    }
}
