package mainApp;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;

public class GameEngine {
    private Player player;

    public static final double DEFAULT_MOUSE_SENSITIVITY = 1.0 / 360.0;
    public static final double DEFAULT_MOUSE_ACEL = 2;
    private boolean enableMouseAcel = true;

    private HashMap<String, ArrayList<String>> inputToAction = new HashMap<String, ArrayList<String>>();

    public GameEngine(){
        player = new Player();
    }

    //Internal


    //Internal Interfacing
    public void doGameTick(){
    }

    public double getTheta(){
        return player.getTheta();
    }

    public double getPhi(){
        return player.getPhi();
    }


    //Interfacing
    public void mouseMovement(int x, int y) {
        player.rotateTheta(x * DEFAULT_MOUSE_SENSITIVITY);
        player.rotatePhi(y * DEFAULT_MOUSE_SENSITIVITY);
    }

    public void handleClick(int x, int y) {
    }

    public void keyPressed(int keyCode, int modifiers) {
        System.out.println(KeyStroke.getKeyStroke(keyCode, modifiers).toString());
    }

    public void keyTyped(char keyChar) {
    }


    public void enableDefaultKeyBinds(){
        inputToAction = new HashMap<String, ArrayList<String>>();
//        inputToAction.put(KeyStroke.getKeyStroke('w',0).getKeyChar(),"goUp");
//        inputToAction.put(KeyStroke.getKeyStroke('a',0).getKeyChar(),"goUp");
//        inputToAction.put(KeyStroke.getKeyStroke('s').getKeyChar(),"goUp");
//        inputToAction.put(KeyStroke.getKeyStroke('d').getKeyChar(),"goUp");

    }
}
