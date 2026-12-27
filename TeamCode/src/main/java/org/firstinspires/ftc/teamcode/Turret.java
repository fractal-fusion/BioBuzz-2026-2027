package org.firstinspires.ftc.teamcode;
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

    private TurretPIDController turretPID = new TurretPIDController(0.0075, 0, 0);
    public double currentAngle = 0;
    private double encoderRotationsPerTurretRotation = 5;
    //private TouchSensor magnetSensor;
    //private ColorSensor colorSensor;
    private OpMode opMode;
    private Gamepad currentGamepad = new Gamepad();
    private Gamepad previousGamepad = new Gamepad();

    class TurretPIDController extends PIDController{

        public double secondaryP = 0.013;
        public double secondaryPThreshold = 8;


        public TurretPIDController(double P, double I, double D){
            super(P, I, D, 0 ,0);
        }

        @Override
        public double updateLoop(double target, double current){

            double bearing = target - current;

            if(bearing < -180){
                bearing += 360;
            }
            else if (bearing > 180){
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

            return output;
        }
    }

    public Turret(OpMode linearopmode)
    {
        //spinning servos clockwise will turn the turret counterclockwise so they are reversed
        this.opMode = linearopmode;

        turretLeft = opMode.hardwareMap.get(CRServo.class, "leftturret");
        turretRight = opMode.hardwareMap.get(CRServo.class, "rightturret");
        turretEncoder = opMode.hardwareMap.get(DcMotorEx.class, "transfer"); //shares an encoder port with this motor

        turretLeft.setDirection(CRServo.Direction.REVERSE);
        turretRight.setDirection(CRServo.Direction.REVERSE);

        turretEncoder.setDirection(DcMotorSimple.Direction.REVERSE);
        turretEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        //create sensors
        //magnetSensor = opMode.hardwareMap.get(TouchSensor.class, "magnetsensor");
        //colorSensor = opMode.hardwareMap.get(ColorSensor.class, "colorsensor");
    }

    public void spinToTargetAngle(double targetAngle){
        double output = turretPID.updateLoop(targetAngle, currentAngle);


        turretRight.setPower(output);
        turretLeft.setPower(output);
    }

    public void updateCurrentAngle(){
        currentAngle = ((((turretEncoder.getCurrentPosition() / (4000 * encoderRotationsPerTurretRotation)) * 360) % 360) + 360) % 360;
    }

    public double getCurrentAngle(){
        return currentAngle;
    }
    public void resetRotation(){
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
