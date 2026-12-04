package mainApp.windows;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class EyeMouseListener implements MouseListener, MouseMotionListener {

    private EyeWindow window;
    private int x;
    private int y;
    boolean motionTrackingActivated = false;

    public EyeMouseListener(EyeWindow window){
        this.window = window;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        motionTrackingActivated = true;
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        x = e.getX();
        y = e.getY();
        motionTrackingActivated = true;
    }

    @Override
    public void mouseExited(MouseEvent e) {
        motionTrackingActivated = false;
    }

    @Override
    public void mouseDragged(MouseEvent e) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if(motionTrackingActivated) {
            int prevX = x;
            int prevY = y;
            x = e.getX();
            y = e.getY();
            window.mouseMovement(x - prevX, y - prevY);
        }
    }
}
