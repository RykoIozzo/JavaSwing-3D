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

    public static final double DEFAULT_MOVE_SPEED = 3;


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

    public void updatePosition(){
        x += xVel;
        y += yVel;
        z += zVel;
    }

    public void setVel(int x, int y, int z){
        xVel = x;
        yVel = y;
        zVel = z;
    }

    public void shove(int x, int y, int z){
        this.x += x;
        this.y += y;
        this.z += z;
    }

    public double getMoveSpeed(){
        return DEFAULT_MOVE_SPEED;
    }

    public void walk(double direction){
        xVel = Math.cos(direction) * getMoveSpeed();
        yVel = Math.sin(direction) * getMoveSpeed();
    }
}
