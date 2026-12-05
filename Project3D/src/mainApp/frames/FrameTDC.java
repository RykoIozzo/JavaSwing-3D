package mainApp.frames;

import mainApp.screens.ScreenTDC;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Class: FrameTDC
 * <br> Purpose: Contains The Screen, Does not Change with GameTick
 * <br> Restrictions: tdcFrames can't be initialized
 */
public abstract class FrameTDC extends JPanel{

    private JFrame frame;
    protected ScreenTDC screen;
    private boolean isFullscreen = false;

    private int windowedWidth = AspectFrame.PROGRAM_WIDTH;
    private int windowedHeight = AspectFrame.PROGRAM_HEIGHT;
    private int windowedX = (int) ((getScreenWidth() - windowedWidth) * .5);
    private int windowedY = (int) ((getScreenHeight() - windowedHeight) * .5) - TAB_HEIGHT;

    //TODO Create Diagnostic to Confirm these numbers
    public static final int OVERESTIMATE = 14;
    public static final int TAB_HEIGHT = 23;

    private Cursor defaultCursor;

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
        defaultCursor = frame.getContentPane().getCursor();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        if(isFullscreen){
            frame.setSize(getScreenWidth(), getScreenHeight());
            frame.setUndecorated(true);
        }
        else{
            frame.setSize(windowedWidth, windowedHeight);
            //TODO Fake FullScreen
            frame.setBounds(windowedX, windowedY, windowedWidth, windowedHeight);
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
            this.setPreferredSize(new Dimension(getScreenWidth() - 200, getScreenHeight() - 200));
        }
        else{
            this.setPreferredSize(new Dimension(windowedWidth - OVERESTIMATE, windowedHeight - OVERESTIMATE - TAB_HEIGHT));
        }
    }

    private void saveBounds(){
        windowedWidth = frame.getWidth();
        windowedHeight = frame.getHeight();
        windowedX = frame.getX();
        windowedY = frame.getY();
    }
    public void goFullscreen(){
        saveBounds();
        spawnNewFrame(true);
    }
    public void goWindowed(){
        spawnNewFrame(false);
    }
    public void toggleFullscreen(){
        if(isFullscreen){
            goWindowed();
            resetCursor();
        }
        else{
            goFullscreen();
            removeCursor();
        }
    }

    public abstract void addScreen(ScreenTDC screen);

    public boolean isFullscreen(){
        return isFullscreen;
    }


    public void setCursor(BufferedImage image, Point point, String name){
        Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(image, point, name);
        frame.getContentPane().setCursor(blankCursor);
    }
    public void removeCursor(){
        //setCursor(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB), new Point(1, 1), "invisibleCursor");
    }
    public void resetCursor(){
        frame.getContentPane().setCursor(defaultCursor);
    }
}
