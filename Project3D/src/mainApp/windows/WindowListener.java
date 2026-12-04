package mainApp.windows;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WindowListener implements ActionListener {
    private WindowTDC window;

    public WindowListener(WindowTDC window){
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        window.doGameTick();
        //System.out.println("TICK");
    }
}
