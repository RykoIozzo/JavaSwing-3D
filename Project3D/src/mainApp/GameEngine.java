package mainApp;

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
}
