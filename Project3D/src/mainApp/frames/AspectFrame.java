package mainApp.frames;

import mainApp.GameEngine;
import mainApp.screens.ScreenTDC;
import mainApp.windows.EyeWindow;
import mainApp.windows.WindowListener;

import javax.swing.*;
import java.awt.*;

/**
 * class: TowerDefenceMain
 * Purpose: Create a JWindow with an internal Panel that always follows the ASPECT_RATIO and then put UI in that panel location
 */
public class AspectFrame extends FrameTDC{
    public static final int[] ASPECT_RATIO = {4 , 3};
    public static final int PROGRAM_WIDTH =  1190;
    public static final int PROGRAM_HEIGHT = (int)(((double) PROGRAM_WIDTH) / ASPECT_RATIO[0] * ASPECT_RATIO[1]);
    public static final int DELAY_MS = 30;

    private JPanel topBorder;
    private JPanel bottomBorder;
    private JPanel leftBorder;
    private JPanel rightBorder;

    public AspectFrame(){
        this(false);
    }
    public AspectFrame(boolean isFullscreen){
        super(isFullscreen);
        if(isFullscreen){
            this.setPreferredSize(new Dimension(getScreenWidth(), getScreenHeight()));
        }
        else{
            this.setPreferredSize(new Dimension(PROGRAM_WIDTH, PROGRAM_HEIGHT));
        }
        this.setLayout(new BorderLayout());
        this.addBorders();
        this.addScreen();
    }

    @Override
    public void paintComponent(Graphics g) {
        this.resizeBorders();
        this.screen.revalidate();
        this.revalidate();
    }

    private JPanel generateBorder(){
        JPanel ret = new JPanel();
        ret.setBackground(Color.black);
        ret.setPreferredSize( new Dimension(1 ,1));
        return ret;
    }
    private void addBorders(){
        this.topBorder = this.generateBorder();
        this.bottomBorder = this.generateBorder();
        this.leftBorder = this.generateBorder();
        this.rightBorder = this.generateBorder();
        this.add(topBorder, BorderLayout.NORTH);
        this.add(bottomBorder, BorderLayout.SOUTH);
        this.add(leftBorder, BorderLayout.WEST);
        this.add(rightBorder, BorderLayout.EAST);
    }

    private void addScreen(){
        if(screen != null){
            this.add(this.screen, BorderLayout.CENTER);
        }
    }

    private boolean isWindowTooTall(){
        return (this.getWidthAspect() < this.getHeightAspect());
    }
    private boolean isWindowTooWide(){
        return (this.getWidthAspect() > this.getHeightAspect());
    }
    private double getWidthAspect(){
        return (this.getWidth() * 1.0) / ASPECT_RATIO[0];
    }
    private double getHeightAspect(){
        return (this.getHeight() * 1.0) / ASPECT_RATIO[1];
    }
    private double getTruncatedRemainder( double inputDouble){
        int truncatedVal = (int) inputDouble;
        return inputDouble - truncatedVal;
    }
    private void resizeBorders(){
        if (this.isWindowTooTall()){
            double halfSurplus = (this.getHeight() - (this.getWidthAspect() * ASPECT_RATIO[1])) / 2.0;
            double potentialLoss = getTruncatedRemainder(halfSurplus) * 2;
            int topRoundingBuffer = 0;
            int bottomRoundingBuffer = 0;

            if(potentialLoss >= 1.5){
                topRoundingBuffer = 1;
                bottomRoundingBuffer = 1;
            }
            else if (potentialLoss >= .5){
                topRoundingBuffer = 1;
            }

            this.screen.setPreferredSize( new Dimension(this.getWidth(), (int) (this.getHeight() - (halfSurplus * 2))));
            this.topBorder.setPreferredSize( new Dimension(1, ((int) halfSurplus) + topRoundingBuffer));
            this.bottomBorder.setPreferredSize( new Dimension(1, ((int) halfSurplus) + bottomRoundingBuffer));
            this.leftBorder.setPreferredSize( new Dimension(1,1));
            this.rightBorder.setPreferredSize( new Dimension(1,1));
        }
        else if (this.isWindowTooWide()){
            double halfSurplus = (this.getWidth() - (this.getHeightAspect() * ASPECT_RATIO[0])) / 2.0;
            double potentialLoss = getTruncatedRemainder(halfSurplus) * 2;
            int leftRoundingBuffer = 0;
            int rightRoundingBuffer = 0;

            if(potentialLoss >= 1.5){
                leftRoundingBuffer = 1;
                rightRoundingBuffer = 1;
            }
            else if (potentialLoss >= .5){
                rightRoundingBuffer = 1;
            }

            this.topBorder.setPreferredSize( new Dimension(1,1 ));
            this.bottomBorder.setPreferredSize( new Dimension(1,1));
            this.leftBorder.setPreferredSize( new Dimension(((int) halfSurplus) + leftRoundingBuffer,1));
            this.rightBorder.setPreferredSize( new Dimension(((int) halfSurplus) + rightRoundingBuffer,1));
        }

        //ELSE(Window follows Ratio)
        else{
            this.topBorder.setPreferredSize( new Dimension(1,1));
            this.bottomBorder.setPreferredSize( new Dimension(1,1));
            this.leftBorder.setPreferredSize( new Dimension(1,1));
            this.rightBorder.setPreferredSize( new Dimension(1,1));
        }
    }
}

