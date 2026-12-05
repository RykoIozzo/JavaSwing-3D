package mainApp.windows;

import javax.swing.*;

/**
 * Purpose: Windows are what Makes the GameEngine Visable and allows the player to Connect to the GameEngine
 */
public abstract class WindowTDC extends JComponent{

    public abstract void mouseMovement(int x, int y);
    public abstract void handleClick(int x, int y);
    public abstract void doGameTick();
    public abstract void triggerHeldInput(int key);
}
