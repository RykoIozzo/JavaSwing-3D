package mainApp.launchers;

import mainApp.frames.AspectFrame;
import mainApp.screens.GameScreen;
import mainApp.screens.ScreenTDC;

public class MainLauncher {

    public static void main(String[] args){
        AspectFrame fram = new AspectFrame(false);
        fram.giveScreen( new GameScreen());
        fram.spawnFrame();
    }
}
