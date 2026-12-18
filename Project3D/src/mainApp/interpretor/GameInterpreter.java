package mainApp.interpretor;

import mainApp.GameEngine;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GameInterpreter extends CardInterpreterTDC {
    private GameEngine engine;

    private HashMap<Integer, Integer> inputsHeld = new HashMap<Integer, Integer>();

    private HashMap<Integer, ArrayList<String>> inputToAction = new HashMap<>();
    private HashSet<String> actionPlan = new HashSet<String>();

    public GameInterpreter(GameEngine engine){
        this.engine = engine;
    }


    @Override
    public void doGameTick() {
        addHeldToActionPlan();

        sanatizeActionPlan();
        performActionPlan();
        actionPlan.clear();
    }

    private void addHeldToActionPlan() {
        for(Integer key : inputsHeld.keySet()){
            inputsHeld.replace(key, inputsHeld.get(key) + 1);
            if(!isKeyIgnored(key)) {
                for(String methodName : inputToAction.get(key) ){
                    actionPlan.add(methodName);
                }
            }
        }
    }

    public boolean isKeyIgnored(int key){
        ArrayList<String> array = inputToAction.get(key);
        return array == null || array.size() == 0;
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

    /**
     * //TODO
     * EX turn plan Up and Plan Left into UP-LEFT
     *
     * EX if toggle sprint is OFF, Combine  Shift and Foward, into sprint
     *    If toggle sprint ON, if sprinting turn walk into run
     *
     *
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
            engine.walk(Math.PI / 2.0);
        }
        else if (methodName.equals("Left")){
            engine.walk(Math.PI);
        }
        else if (methodName.equals("Down")){
            engine.walk(Math.PI * 1.5);
        }
        else if (methodName.equals("Right")){
            engine.walk(0);
        }
    }






    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if(!inputsHeld.containsKey(keyCode)){
            inputsHeld.put(keyCode, 0);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        inputsHeld.remove(keyCode);
    }
}
