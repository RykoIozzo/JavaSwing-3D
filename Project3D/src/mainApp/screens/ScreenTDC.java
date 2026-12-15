package mainApp.screens;

import javax.swing.*;
import java.awt.*;

public abstract class ScreenTDC extends JPanel {
    public ScreenTDC(LayoutManager layout){
        super(layout);
    }
    public ScreenTDC(){
        super( new BorderLayout() );
    }

    public abstract void mouseMovement(int x, int y);
    public abstract void handleClick(int x, int y);
    public abstract void doGameTick();
    public abstract void triggerHeldInput(int key);

    @Override
    public void setBounds(int x, int y, int width , int height){
        super.setBounds(x,y,width,height);
    }
}
