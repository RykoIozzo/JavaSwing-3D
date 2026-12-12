package mainApp.launchers;

import mainApp.frames.AspectFrame;
import mainApp.screens.screenStacks.ScreenStack;

import java.awt.*;

import static java.awt.GraphicsDevice.WindowTranslucency.TRANSLUCENT;

public class MainLauncher {

    public static void main(String[] args){
        GraphicsEnvironment ge =
                GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();

        //If translucent windows aren't supported, exit.
        if (!gd.isWindowTranslucencySupported(TRANSLUCENT)) {
            System.err.println(
                    "Translucency is not supported");
            System.exit(0);
        }


        AspectFrame fram = new AspectFrame(false);
        ScreenStack screenStack = new ScreenStack();
        fram.addScreen(screenStack);
        fram.spawnFrame();
    }
}
