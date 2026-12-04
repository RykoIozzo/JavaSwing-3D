package mainApp.frames;

import mainApp.screens.ScreenTDC;

import javax.swing.*;
import java.awt.*;

/**
 * Class: FrameTDC
 * <br> Purpose: Contains The Screen, Does not Change with GameTick
 * <br> Restrictions: tdcFrames can't be initialized
 */
public abstract class FrameTDC extends JPanel{

    private JFrame frame;
    protected ScreenTDC screen;
    private boolean isFullscreen = false;

    FrameTDC(boolean isFullscreen){
        this.isFullscreen = isFullscreen;
    }

    public void spawnFrame(){
        initializeFrame();
        fillFrame(this);
    }

    private void spawnNewFrame(boolean isFullscreen){
        if(frame != null){
            frame.dispose();
        }
        this.isFullscreen = isFullscreen;
        spawnFrame();
    }

    private void initializeFrame(){
        frame = new JFrame("CSSE220 Project Version Chooser");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        if(isFullscreen){
            frame.setSize(getScreenWidth(), getScreenHeight());
            frame.setUndecorated(true);
        }
        else{
            frame.setSize(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT);
        }
        frame.setVisible(true);
    }

    private void fillFrame(JPanel self){
        this.resize();
        frame.add(self);
        this.revalidate();
        frame.pack();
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

    protected void resize(){
        if(isFullscreen){
            this.setPreferredSize(new Dimension(getScreenWidth(), getScreenHeight()));
        }
        else{
            this.setPreferredSize(new Dimension(AspectFrame.PROGRAM_WIDTH, AspectFrame.PROGRAM_HEIGHT));
        }
    }

    public void goFullscreen(){
        spawnNewFrame(true);
    }
    public void goWindowed(){
        spawnNewFrame(false);
    }
    public abstract void addScreen(ScreenTDC screen);


}
