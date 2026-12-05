package mainApp.launchers;

import java.util.HashMap;

public class TestCode {

    public static void main(String[] args){
        HashMap<Integer, Integer> test = new HashMap<>();
        test.put(1,1);
        System.out.println(test.containsKey(1));
    }
}
