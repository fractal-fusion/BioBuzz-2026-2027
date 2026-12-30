package org.firstinspires.ftc.teamcode;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.TouchSensor;

public class Turret {
    //two continuous servos for rotation
    public CRServo turretLeft;
    public CRServo turretRight;
    public DcMotorEx turretEncoder;

    private TouchSensor limitSwitch;


    //0.0075
    private TurretPIDController turretPID = new TurretPIDController(0.004, 0, 0, 0.03);
    public double zeroTurretPower = -0.13;
    public double currentAngle = 0;
    private double encoderRotationsPerTurretRotation = 5;
    //private TouchSensor magnetSensor;
    //private ColorSensor colorSensor;
    private OpMode opMode;
    private Gamepad currentGamepad = new Gamepad();
    private Gamepad previousGamepad = new Gamepad();

    class TurretPIDController extends PIDController{

        public double secondaryP = 0.004;
        public double secondaryPThreshold = 10;


        public TurretPIDController(double P, double I, double D, double kS){
            super(P, I, D, 0, kS);
        }

        @Override
        public double updateLoop(double target, double current){

            double bearing = target - current;

            while(bearing < -180){
                bearing += 360;
            }
            while (bearing > 180){
                bearing -= 360;
            }

//            integralSum += bearing * timer.seconds();
//
//            double derivative = (bearing-lastError)/timer.seconds();

//            double output = (bearing * P) + (integralSum * I) + (derivative * D);
            double output;

            if (Math.abs(bearing) > secondaryPThreshold){
                output = bearing * P;
            }
            else{
                output = bearing * secondaryP;
            }

            lastError = bearing;
            timer.reset();

            //for some reason there is higher static friction when turning counterclockwise
            if (Math.signum(bearing) < 0){
                return output - 0.095;
            }
            else{
                return output + kS;
            }
        }
    }

    public Turret(OpMode linearopmode)
    {
        //spinning servos clockwise will turn the turret counterclockwise so they are reversed
        this.opMode = linearopmode;

        turretLeft = opMode.hardwareMap.get(CRServo.class, "leftturret");
        turretRight = opMode.hardwareMap.get(CRServo.class, "rightturret");
        turretEncoder = opMode.hardwareMap.get(DcMotorEx.class, "transfer"); //shares an encoder port with this motor

        limitSwitch = opMode.hardwareMap.get(TouchSensor.class, "limitswitch");

        turretLeft.setDirection(CRServo.Direction.REVERSE);
        turretRight.setDirection(CRServo.Direction.REVERSE);

        //zero turret on init
        resetRotation();

//        turretEncoder.setDirection(DcMotorSimple.Direction.REVERSE);
        turretEncoder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);



        //create sensors
        //magnetSensor = opMode.hardwareMap.get(TouchSensor.class, "magnetsensor");
        //colorSensor = opMode.hardwareMap.get(ColorSensor.class, "colorsensor");
    }


    public void setPower(double power){
        turretRight.setPower(power);
        turretLeft.setPower(power);
    }
    public void spinToTargetAngle(double targetAngle){
        double output = turretPID.updateLoop(targetAngle, currentAngle);


        turretRight.setPower(output);
        turretLeft.setPower(output);
    }

    public void updateCurrentAngle(){
        currentAngle = ((((-turretEncoder.getCurrentPosition() / (4000 * encoderRotationsPerTurretRotation)) * 360) % 360) + 360) % 360;
    }

    public double getCurrentAngle(){
        return currentAngle;
    }
    public double getTargetAngle(Pose goalPose, Pose robotPose){
        double vectorY = goalPose.y() - robotPose.y();
        double vectorX = goalPose.x() - robotPose.x();

        return Math.toDegrees(Math.atan2(vectorY, vectorX)) - Math.toDegrees(robotPose.heading());
    }
    public double normalizeAngle(double angle){
        return ((angle + 180) % 360 + 360) % 360 - 180;
    }

    public void resetRotation(){
        while (!limitSwitch.isPressed()){
            setPower(zeroTurretPower);
        }

        setPower(0);
        currentAngle = 0;
        turretEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    public void testTurn(Gamepad gmpd){
        turretRight.setPower(gmpd.right_stick_x/2);
        turretLeft.setPower(gmpd.right_stick_x/2);
    }
    /*public void zero()
    {
        turretLeft.setPower(0.5);
        turretRight.setPower(0.5);
        while(true)
        {
            if (magnetSensor.isPressed())
            {
                break;
            }
        }
        turretRight.setPower(0);
        turretLeft.setPower(0);
        resetRotation();
    }*/

}
