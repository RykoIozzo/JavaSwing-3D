package mainApp.frames;

import javax.swing.*;
import java.awt.*;

public class TestBox extends JPanel {

    int transparency = 255;
    boolean fadeOut = true;

    public TestBox(){
        super( new BorderLayout());
        setBackground(new Color(255, 255, 255, (int) transparency));
    }

    public void tick(){

        if(fadeOut){
            if(transparency >= 10){
                transparency -= 4;
            }
            else{
                fadeOut = false;
            }
        }
        else{
            if(transparency <= 245){
                transparency += 4;
            }
            else{
                fadeOut = true;
            }
        }
        setBackground(new Color(0, 0, 0, (int) transparency));
    }
}
