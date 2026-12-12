package mainApp.screens.screenStacks;

import mainApp.frames.FrameTDC;
import mainApp.screens.ScreenTDC;

import java.awt.*;

/**
 * Class: ScreenTDC
 * <br> Purpose:
 * <br> Description: Repaints every GameTick
 */
public abstract class ScreenStackTDC extends ScreenTDC {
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

    public boolean isFullscreen(){
        return frame.isFullscreen();
    }
}
