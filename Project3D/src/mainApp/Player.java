package mainApp;

public class Player {
    //Position
    private double x;
    private double y;
    private double z;
    private double xVel;
    private double yVel;
    private double zVel;

    //Rotation
    private double theta;
    private double phi;
    private double roll;


    public Player(){

    }

    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }
    public double getZ(){
        return z;
    }

    public void rotateTheta(double amount) {
        theta += amount;
    }

    public void rotatePhi(double amount) {
        phi += amount;
    }

    public double getTheta() {
        return theta;
    }

    public double getPhi() {
        return phi;
    }
}
