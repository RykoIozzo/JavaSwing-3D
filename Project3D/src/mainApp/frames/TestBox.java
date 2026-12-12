package mainApp.frames;

import javax.swing.*;
import java.awt.*;

public class TestBox extends JPanel {

    int transparency = 255;

    public TestBox(){
        super( new BorderLayout());
        setBackground(new Color(255, 255, 255, (int) transparency));
    }

    public void tick(){

        if (transparency >= 10) {
            transparency -= 5;
        }
        else{
            transparency = 0;
        }
        setBackground(new Color(0, 0, 0, (int) transparency));
    }
}
