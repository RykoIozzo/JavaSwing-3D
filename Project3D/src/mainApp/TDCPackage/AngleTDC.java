package mainApp.TDCPackage;

/**
 * Author: Ryko Iozzo
 * <br> Purpose: Angle in Radians contained between 0 and 2PI
 *
 */
public class AngleTDC {
    private static final double FULL_ROTATION = Math.PI * 2;
    double angle;

    public AngleTDC(double angleInput){
        while(angleInput < 0){
            angleInput += FULL_ROTATION;
        }
        angleInput = angleInput % FULL_ROTATION;
        this.angle = angleInput;
    }

    public void addAngle( AngleTDC angleParam){
        this.angle = addAngle(this.angle, angleParam.getAngle());
    }
    private double addAngle(double angleSelf, double angleParam){
        angleSelf += angleParam;
        if (angleSelf < 0){
            angleSelf += FULL_ROTATION;
        }
        else if(angleSelf >= FULL_ROTATION){
            angleSelf -= FULL_ROTATION;
        }
        return angleSelf;
    }

    public double getDistanceTo(AngleTDC angleParam){
        return this.getDistanceTo(this.angle, angleParam.getAngle());
    }

    /**
     *
     * @param anglePrimary
     * @param angleTarget
     * @return Restricted between -PI and PI
     */
    private double getDistanceTo(double anglePrimary, double angleTarget){
        double dist = angleTarget - anglePrimary;
        if(dist > Math.PI){
            return FULL_ROTATION - dist;
        }
        if(dist < Math.PI * -1){
            return FULL_ROTATION + dist;
        }
        return dist;
    }

    public double getAngle(){
        return this.angle;
    }
}
