package mainApp.launchers;

import mainApp.frames.AspectFrame;
import mainApp.screenStacks.ScreenStack;

public class MainLauncher {

    public static void main(String[] args){
        AspectFrame fram = new AspectFrame(false);
        fram.addScreen( new ScreenStack());
        fram.spawnFrame();
    }
}
