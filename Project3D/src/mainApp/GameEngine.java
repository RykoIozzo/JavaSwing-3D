package mainApp;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GameEngine {
    private Player player;

    public static final double DEFAULT_MOUSE_SENSITIVITY = 1.0 / 360.0;
    public static final double DEFAULT_MOUSE_ACEL = 2;
    private boolean enableMouseAcel = true;

    public GameEngine(){
        player = new Player();
    }

    //Internal


    //Internal Interfacing
    public void doGameTick(){
        player.updatePosition();
    }

    public double getTheta(){
        return player.getTheta();
    }

    public double getPhi(){
        return player.getPhi();
    }


    //Interfacing
    public void mouseMovement(double x, double y) {
        player.rotateTheta(x * DEFAULT_MOUSE_SENSITIVITY);
        player.rotatePhi(y * DEFAULT_MOUSE_SENSITIVITY);
    }

    public void walk(double direction){
        //Adjust for camera
        player.walk(direction);
    }


    public int getX(){
        return (int) player.getX();
    }

    public int getY(){
        return (int) player.getY();
    }
}
