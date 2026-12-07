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

    private HashMap<Integer, ArrayList<String>> inputToAction = new HashMap<>();
    private HashSet<String> actionPlan = new HashSet<String>();

    public GameEngine(){
        player = new Player();
        enableDefaultKeyBinds();
    }

    //Internal


    //Internal Interfacing
    public void doGameTick(){
        sanatizeActionPlan();
        performActionPlan();
        actionPlan.clear();


        player.updatePosition();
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

    public void triggerHeldInput(int key) {
        if(!isKeyIgnored(key)) {
            for(String methodName : inputToAction.get(key) ){
                actionPlan.add(methodName);
            }
        }
    }

    /**
     * //TODO
     * EX turn plan Up and Plan Left into UP-LEFT
     *
     * EX if toggle sprint is OFF, Combine  Shift and Foward, into sprint
     *    If toggle sprint ON, if sprinting turn walk into run
     */
    public void sanatizeActionPlan(){

    }

    public void performActionPlan(){
        for(String methodName : actionPlan ){
            stringToAction(methodName);
        }
    }

    public void stringToAction(String methodName){
        if (methodName.equals("Up")){
            this.up();
        }
        else if (methodName.equals("Left")){
            left();
        }
        else if (methodName.equals("Down")){
            down();
        }
        else if (methodName.equals("Right")){
            right();
        }
    }

    public void up(){
        player.shove(0 , -1 , 0);
    }

    public void left(){
        player.shove(-1 , 0 , 0);
    }

    public void down(){
        player.shove(0 , 1 , 0);
    }

    public void right(){
        player.shove(1 , 0 , 0);
    }


    public void enableDefaultKeyBinds(){
        inputToAction = new HashMap<Integer, ArrayList<String>>();
        addKeyBind(87,"Up");
        addKeyBind(65,"Left");
        addKeyBind(83,"Down");
        addKeyBind(68,"Right");
    }

    public void addKeyBind(int val, String methodName){
        if(inputToAction.containsKey(val)){
            if(!inputToAction.get(val).contains(methodName)){
                inputToAction.get(val).add(methodName);
            }
        }
        else{
            ArrayList<String> array = new ArrayList<>();
            array.add(methodName);
            inputToAction.put(val, array);
        }
    }

    public int getX(){
        return (int) player.getX();
    }

    public int getY(){
        return (int) player.getY();
    }

    public boolean isKeyIgnored(int key){
        ArrayList<String> array = inputToAction.get(key);
        return array == null || array.size() == 0;
    }
}
