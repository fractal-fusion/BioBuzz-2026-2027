package org.firstinspires.ftc.teamcode;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

@Configurable
@TeleOp(name = "testOpmode")
public class testOpmode extends LinearOpMode {

    public static String testServo1Name = "testservo1";
    public static String testServo2Name = "testservo2";
    public static String testMotor1Name = "testmotor1";
    public static String testMotor2Name = "testmotor2";
    public static String testMotor3Name = "testmotor3";
    public static String testMotor4Name = "testmotor4";


    public static String testServoName = "gate";

    public double testPosition = 0;
    public double increment = 0.01;
    boolean pressed = false;



    Servo testServo1;
    //CRServo testServo2;
    DcMotor testMotor1;
    DcMotor testMotor2;
    DcMotor testMotor3;
    DcMotor testMotor4;
    Servo testServo;

    @Override
    public void runOpMode() throws InterruptedException {

        //Intake intake = new Intake(this);

        //Shooter shooter = new Shooter(this);
        //Drivetrain drivetrain = new Drivetrain( this);
        //Intake intake = new Intake(this);
//        Turret turret = new Turret(this);

        testServo1 = hardwareMap.get(Servo.class, testServo1Name);
//        testServo2 = hardwareMap.get(CRServo.class, testServo2Name);
////
//        testMotor1 = hardwareMap.get(DcMotor.class, testMotor1Name);
//        testMotor2 = hardwareMap.get(DcMotor.class, testMotor2Name);
//        testMotor3 = hardwareMap.get(DcMotor.class, testMotor3Name);
//        testMotor4 = hardwareMap.get(DcMotor.class, testMotor4Name);
//        testMotor4.setDirection(DcMotorSimple.Direction.REVERSE);


        //testServo = hardwareMap.get(Servo.class, testServoName);

        //testServo.setDirection(Servo.Direction.REVERSE);


        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()){
//            turret.updateCurrentAngle();
//            turret.spinToTargetAngle(180);
//            turret.testTurn(gamepad1);

//            telemetry.addData("current angle", turret.getCurrentAngle());
//            telemetry.addData("bearing degrees",  180-turret.getCurrentAngle());
//            telemetry.update();
//            drivetrain.drive(gamepad1);

//            if (gamepad1.a){
//                intake.intakePollen();
//            }
//            else if (gamepad1.b) {
//                intake.outtakePollen();
//            }
//            else
//            {
//                intake.turnOffPollen();
//            }
//
//            if (gamepad1.x)
//            {
//                shooter.turnOnShooter();
//            }
//            else if(gamepad1.y)
//            {
//                shooter.turnOffShooting();
//            }

            //gamepad1 dpad up to set the shooter position back to zero
//            if (gamepad1.dpad_up)
//            {
//                shooter.setHoodPosition(0);
//            }

//            if (gamepad1.a)
//            {
//                testMotor1.setPower(1);
//            }
//            else
//            {
//                testMotor1.setPower(0);
//            }
//            if (gamepad1.b)
//            {
//                testMotor2.setPower(1);
//            }
//            else
//            {
//                testMotor2.setPower(0);
//            }
//            if (gamepad1.x)
//            {
//                testMotor3.setPower(1);
//                testMotor4.setPower(1);
//            }
//            else
//            {
//                testMotor3.setPower(0);
//                testMotor4.setPower(0);
//            }
//            if (gamepad1.dpad_left)
//            {
//                testMotor1.setPower(1);
//            }
//            else if (gamepad1.dpad_down)
//            {
//                testMotor2.setPower(1);
//            }
//            else if (gamepad1.dpad_right)
//            {
//                testMotor3.setPower(1);
//            }
//            else if (gamepad1.dpad_up)
//            {
//                testMotor4.setPower(1);
//            }
//            else
//            {
//                testMotor1.setPower(0);
//                testMotor2.setPower(0);
//                testMotor3.setPower(0);
//                testMotor4.setPower(0);
//            }

            //turns turret with gmpd 2 right stick
//            turret.testTurn(gamepad2);
//
//           if (gamepad1.dpad_up){
//                turret.spinToTargetAngle(180);
//            }
//
//            if (gamepad1.dpad_down)
//            {
//                //turret.zero();
//            }
//
//            telemetry.addData("turretTurnRate:", gamepad2.right_stick_x);
//            telemetry.addData("currentAngle:", turret.getCurrentAngle());
//
//            turret.updateCurrentAngle();
//

            if(gamepad1.right_bumper && !gamepad1.left_bumper && !pressed){
                testPosition += increment;
                pressed = true;
            }
            else if (gamepad1.left_bumper && !gamepad1.right_bumper && !pressed){
                testPosition -= increment;
                pressed = true;
            }
            else if (!gamepad1.right_bumper && !gamepad1.left_bumper && pressed){
                pressed = false;
            }

            testPosition = Math.max(0, Math.min(testPosition, 1));

            testServo.setPosition(testPosition);

            //telemetry.addData("servopos:", testPosition);
            //telemetry.addData("shooter regression velocity:", shooter.calculateRPMRegression(drivetrain.calculateOdoGoalDistance(new Pose(52.72, 131.5), drivetrain.getCurrentGoalPose())) + Shooter.REGRESSION_RPM_OFFSET);
            //telemetry.addData("shooter regression hood:", shooter.calculateHoodRegression(drivetrain.calculateOdoGoalDistance(new Pose(52.72, 131.5), drivetrain.getCurrentGoalPose()) + Shooter.HOOD_OFFSET));
            //telemetry.update();

        }
    }
}
