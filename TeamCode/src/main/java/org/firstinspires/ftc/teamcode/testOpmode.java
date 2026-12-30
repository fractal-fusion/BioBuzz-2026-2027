package org.firstinspires.ftc.teamcode;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import java.util.List;

@Configurable
@TeleOp(name = "testOpmode")
public class testOpmode extends LinearOpMode {

    public static String testServo1Name = "testservo1";
    public static String testServo2Name = "flowerrampleft";
    public static String testMotor0Name = "testmotor0";
    public static String testMotor1Name = "testmotor1";
    public static String testMotor2Name = "testmotor2";
    public static String testMotor3Name = "testmotor3";


    public static String testServoName = "flowerrampright";

    public double testPosition = 0;
    public double increment = 0.01;
    boolean pressed = false;



    CRServo testServo1;
    Servo testServo2;
    DcMotor testMotor0;
    DcMotor testMotor1;
    DcMotor testMotor2;
    DcMotor testMotor3
            ;
    Servo testServo;

    @Override
    public void runOpMode() throws InterruptedException {

        JoinedTelemetry joinedTelemetry = new JoinedTelemetry(PanelsTelemetry.INSTANCE.getFtcTelemetry(), telemetry);


        //Intake intake = new Intake(this);

        Shooter shooter = new Shooter(this);
        Drivetrain drivetrain = new Drivetrain( this);
        Intake intake = new Intake(this);
        Turret turret = new Turret(this);

//        testServo1 = hardwareMap.get(CRServo.class, testServo1Name);
//        testServo2 = hardwareMap.get(CRServo.class, testServo2Name);
////
//        testMotor0 = hardwareMap.get(DcMotor.class, testMotor0Name);
//        testMotor1 = hardwareMap.get(DcMotor.class, testMotor1Name);
//        testMotor2 = hardwareMap.get(DcMotor.class, testMotor2Name);
//        testMotor3 = hardwareMap.get(DcMotor.class, testMotor3Name);
//        testMotor4.setDirection(DcMotorSimple.Direction.REVERSE);


//        testServo = hardwareMap.get(Servo.class, testServoName);
//        testServo2 = hardwareMap.get(Servo.class, testServo2Name);

//        testServo.setDirection(Servo.Direction.REVERSE);

        //enable bulk caching
        List<LynxModule> allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }

//        turret.resetRotation();

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()){
            joinedTelemetry.addData("target rpm", 1640);
            joinedTelemetry.addData("rpm", shooter.shooterLeftGetVelocity() *  Shooter.TICKS_PER_SECOND_TO_RPM * (1/Shooter.SHOOTER_GEAR_REDUCTION));
            joinedTelemetry.addData("voltage", shooter.getRobotVoltage());
            joinedTelemetry.update();

//            drivetrain.drive(gamepad1);
//            drivetrain.updateIMU();
//            if(gamepad1.x){
//                drivetrain.resetIMU();
//            }
//
//
            shooter.toggleShooter(gamepad2);
            shooter.updateGamepad(gamepad2);
            if(gamepad2.a){
                if(shooter.isOn()){
                    intake.intakePollenShooting();
                }
                else{
                    intake.intakePollen();
                }
            }
            else{
                intake.turnOffPollen();
            }
//
//
            if (shooter.isOn()){
                shooter.setGatePosition(Shooter.GATE_OPEN_POSITION);
                shooter.setTargetRPM(1640);
                shooter.updateShooterVelocity();
            }
            else{
                shooter.setGatePosition(Shooter.GATE_CLOSED_POSITION);
                shooter.setTargetRPM(0);
                shooter.updateShooterVelocity();
            }
//
//            joinedTelemetry.addData("current voltage", shooter.getVoltage());
//            joinedTelemetry.addData("target velocity", shooter.currentTargetRPMTicksPerSecond);
//            joinedTelemetry.addData("current velocity", shooter.shooterLeftGetVelocity());


//            turret.updateCurrentAngle();
//            turret.spinToTargetAngle(180);
//            turret.testTurn(gamepad1);

//            joinedTelemetry.addData("current angle", turret.getCurrentAngle());
//            joinedTelemetry.addData("bearing degrees",  180-turret.getCurrentAngle());
//            joinedTelemetry.update();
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

            //testmotor if else chain
//            if (gamepad1.dpad_left)
//            {
//                //0 is frontleft
//                testMotor0.setPower(1);
//            }
//            else if (gamepad1.dpad_down)
//            {
//                //1 is frontright REVERSE
//                testMotor1.setPower(1);
//            }
//            else if (gamepad1.dpad_right)
//            {
//                //2 is backleft
//                testMotor2.setPower(1);
//            }
//            else if (gamepad1.dpad_up)
//            {
//                //3 is backright REVERSE
//                testMotor3.setPower(1);
//            }
//            else
//            {
//                testMotor0.setPower(0);
//                testMotor1.setPower(0);
//                testMotor2.setPower(0);
//                testMotor3.setPower(0);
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
//
//            if(gamepad1.right_bumper && !gamepad1.left_bumper && !pressed){
//                testPosition += increment;
//                pressed = true;
//            }
//            else if (gamepad1.left_bumper && !gamepad1.right_bumper && !pressed){
//                testPosition -= increment;
//                pressed = true;
//            }
//            else if (!gamepad1.right_bumper && !gamepad1.left_bumper && pressed){
//                pressed = false;
//            }
//
//            testPosition = Math.max(0, Math.min(testPosition, 1));

//            testServo.setPosition(testPosition);
//            testServo2.setPosition(testPosition);

//            joinedTelemetry.addData("servopos:", testPosition);
            //telemetry.addData("shooter regression velocity:", shooter.calculateRPMRegression(drivetrain.calculateOdoGoalDistance(new Pose(52.72, 131.5), drivetrain.getCurrentGoalPose())) + Shooter.REGRESSION_RPM_OFFSET);
            //telemetry.addData("shooter regression hood:", shooter.calculateHoodRegression(drivetrain.calculateOdoGoalDistance(new Pose(52.72, 131.5), drivetrain.getCurrentGoalPose()) + Shooter.HOOD_OFFSET));
//            joinedTelemetry.update();

        }
    }
}
