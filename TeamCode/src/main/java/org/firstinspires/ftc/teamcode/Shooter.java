package org.firstinspires.ftc.teamcode;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;

import android.hardware.Sensor;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.TouchSensor;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.Range;

@Configurable
public class Shooter {
    private OpMode opMode;

    private DcMotor shooterLeft;
    private DcMotor shooterRight;
    private VoltageSensor voltageSensor;
    LowPassFilter voltageLowPassFilter = new LowPassFilter(0.5);

    public static double staticRPM = 1935;
    private Servo gate;
    private Servo hood;
    private boolean isOn = false;

    //RPM CONTROL
    public boolean passedRPMThreshold = false; //boolean for once the shooter reaches velocity

    public static double RPM_TO_TICKS_PER_SECOND = 28.0 / 60.0; //divide rpm by 60 to get rotations per second, then multiply by 28 since that's the ticks per revolution
    public static double TICKS_PER_SECOND_TO_RPM = 60.0 / 28.0; //inverse of above
    public static double SHOOTER_GEAR_REDUCTION = 2.0;

    public double currentTargetRPMTicksPerSecond = REGRESSION_RESTING_RPM * RPM_TO_TICKS_PER_SECOND * SHOOTER_GEAR_REDUCTION;
    public static double TARGET_RPM_TOLERANCE = 10;
    public static double LOWER_THRESHOLD_RPM_OFFSET = 80;

    //.setVelocity PIDF values
    public static double P = 25;
    public static double I = 0;
    public static double D = 0;
    public static double F = 12;

    //TODO: TUNE THE KV AND KS VALUES BELOW
    public PIDController shooterPID = new PIDController(0, 0 ,0, 0,0);

    //gate variables
    public static double GATE_OPEN_POSITION = 0.17;
    public static double GATE_CLOSED_POSITION = 0;

    //hood variables
    public static double HOOD_OFFSET = 0.00; //offset so the hood is in the right place
    public static double HOOD_MAX_POSITION = 0.36;

    //regression variables
    public static double REGRESSION_RPM_OFFSET = 15;
    public static double REGRESSION_HOOD_OFFSET = 0.01;
    public static double REGRESSION_RESTING_RPM = 1500; //lower rpm to keep the shooter running at

    //shooter position offset for autoalign
    public static double POLLEN_X_OFFSET = 0;
    public static double POLLEN_Y_OFFSET = 3.25;



    //Gamepads for rising edge detector
    private Gamepad currentGamepad = new Gamepad();
    private Gamepad previousGamepad = new Gamepad();

    public Shooter(LinearOpMode opMode)
    {
        shooterLeft = opMode.hardwareMap.get(DcMotor.class, "shooterleft");
        shooterRight = opMode.hardwareMap.get(DcMotor.class, "shooterright");

        gate = opMode.hardwareMap.get(Servo.class, "gate");

        voltageSensor = opMode.hardwareMap.voltageSensor.iterator().next();

        //no more adjustable hood
//        hood = opMode.hardwareMap.get(Servo.class, "hood");

        //reverse hood so increase in position increases hood
//        hood.setDirection(Servo.Direction.REVERSE);
        //reset hood down to 0
//        setHoodPosition(0);

        //reverse gate so open is positive direction
        gate.setDirection(Servo.Direction.REVERSE);

        //open gate
        gate.setPosition(GATE_OPEN_POSITION);

        //reset right motor so both motors spin forward with a power of 1
        shooterLeft.setDirection(DcMotorSimple.Direction.REVERSE);

        //reset encoders on initialization
        shooterRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooterLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        shooterRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


//        ((DcMotorEx) shooterLeft).setVelocityPIDFCoefficients(P, I, D, F);
//        ((DcMotorEx) shooterRight).setVelocityPIDFCoefficients(P, I, D, F);
    }
    public void updateShooterVelocity(){
        double outputVoltage = shooterPID.updateLoop(currentTargetRPMTicksPerSecond, ((DcMotorEx) shooterLeft).getVelocity());

        setVoltage(outputVoltage);

//        ((DcMotorEx) shooterRight).setVelocity(currentTargetRPMTicksPerSecond);
//        ((DcMotorEx) shooterLeft).setVelocity(currentTargetRPMTicksPerSecond);
    }
    public void turnOff(){
        shooterRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooterLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        ((DcMotorEx) shooterRight).setVelocity(0);
        ((DcMotorEx) shooterLeft).setVelocity(0);
    }
    public void turnOffRestingRpm(){
        shooterRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooterLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        ((DcMotorEx) shooterRight).setVelocity(REGRESSION_RESTING_RPM * RPM_TO_TICKS_PER_SECOND);
        ((DcMotorEx) shooterLeft).setVelocity(REGRESSION_RESTING_RPM * RPM_TO_TICKS_PER_SECOND);
    }

    //multiply everything by shooter gear reduction so RPM dictates the speed of the flywheel, not the motor
    public void setTargetRPM(double RPM) {
        currentTargetRPMTicksPerSecond = RPM * RPM_TO_TICKS_PER_SECOND * SHOOTER_GEAR_REDUCTION;
    }
    public boolean atTargetVelocity() {
        return ((DcMotorEx) shooterLeft).getVelocity() >= currentTargetRPMTicksPerSecond - (TARGET_RPM_TOLERANCE * RPM_TO_TICKS_PER_SECOND * SHOOTER_GEAR_REDUCTION)
                && ((DcMotorEx) shooterRight).getVelocity() >= currentTargetRPMTicksPerSecond - (TARGET_RPM_TOLERANCE * RPM_TO_TICKS_PER_SECOND * SHOOTER_GEAR_REDUCTION);
    }
    public boolean atLowerThresholdVelocity() {
        return ((DcMotorEx) shooterLeft).getVelocity() <= (currentTargetRPMTicksPerSecond - (LOWER_THRESHOLD_RPM_OFFSET * RPM_TO_TICKS_PER_SECOND * SHOOTER_GEAR_REDUCTION))
                && ((DcMotorEx) shooterRight).getVelocity() <= (currentTargetRPMTicksPerSecond - (LOWER_THRESHOLD_RPM_OFFSET * RPM_TO_TICKS_PER_SECOND * SHOOTER_GEAR_REDUCTION));
    }

    public void updateShooterThreshold(){
//        opMode.telemetry.addData("passed threshold", passedThreshold);
        if (atTargetVelocity()) {
            passedRPMThreshold = true;
        } else if (atLowerThresholdVelocity()) {
            passedRPMThreshold = false;
        }
    }

    public double getVoltage(){
        return voltageLowPassFilter.filter(voltageSensor.getVoltage());
//        return voltageSensor.getVoltage();
    }

    public void setVoltage(double targetVoltage){
        shooterRight.setPower(targetVoltage/getVoltage());
        shooterLeft.setPower(targetVoltage/getVoltage());
    }

    public void turnOnShooterPower()
    {
        shooterLeft.setPower(0.75);
        shooterRight.setPower(0.75);
    }
    public void turnOffShootingPower()
    {
        shooterLeft.setPower(0);
        shooterRight.setPower(0);
    }

    //GATE METHODS
    public void setGatePosition(double position){
        gate.setPosition(position);
    }
    public void controlGate(Gamepad gamepad){
        if (isOn && passedRPMThreshold){
            gate.setPosition(GATE_OPEN_POSITION);
            gamepad.rumbleBlips(1);
        }
    }

    //HOOD METHODS

    public void setHoodPosition(double position){
        hood.setPosition(position + HOOD_OFFSET);
    }
    public void updateGamepad(Gamepad gamepad){
        previousGamepad.copy(currentGamepad);
        currentGamepad.copy(gamepad);
    }

    //regression calculation methods
    public double calculateRPMRegression(double distance){
//        return Range.clip(-0.00124949 * Math.pow(distance, 4) + 0.196928 * Math.pow(distance, 3) - 11.30138 * Math.pow(distance, 2) + 291.32578 * distance - 874.21005, 2000, 2300) + REGRESSION_RPM_OFFSET
        return Range.clip(-0.00292313 * Math.pow(distance, 4) + 0.48883 * Math.pow(distance, 3) - 29.99342 * Math.pow(distance, 2) + 811.5082 * distance - 6182.62549, 2000, 2300) + REGRESSION_RPM_OFFSET;
    }

    public double calculateHoodRegression(double distance){
        return Range.clip(3.07166e-7 * Math.pow(distance, 4) - 0.000060692 * Math.pow(distance, 3) + 0.00435651 * Math.pow(distance, 2) - 0.130321 * distance + 1.45948, 0.08, 0.2) + REGRESSION_HOOD_OFFSET;
    }

    //variable getters
    public boolean isOn(){
        return isOn;
    }

    public double shooterLeftGetVelocity() {
        return (((DcMotorEx) shooterLeft).getVelocity());
    }

    public double shooterRightGetVelocity() {
        return (((DcMotorEx) shooterRight).getVelocity());
    }

    //                         |
    // Shooter Motor controls  |
    //                        \ /

    public void toggleShooter(Gamepad gamepad)
    {
        if (currentGamepad.x && !previousGamepad.x){
            isOn = !isOn;
        }
    }

    private static class LowPassFilter {
        private double filterGain;
        private double smoothedValue = 0;

        public LowPassFilter(double gain){
            this.filterGain = gain;
        }

        public double filter(double newValue){
            smoothedValue = (filterGain * newValue) + ((1 - filterGain) * smoothedValue);
            return smoothedValue;
        }
    }

    //AUTO COMMANDS

    public Command setRPM(double target) {
        return sequential(
                instant(() -> setTargetRPM(target)),
                instant(this::updateShooterVelocity)
        );
    }

    public Command setHood(double target){
        return instant(() -> setHoodPosition(target));
    }

    public Command openGate(){
        return instant(() -> gate.setPosition(GATE_OPEN_POSITION));
    }

    public Command closeGate(){
        return instant(() -> gate.setPosition(GATE_CLOSED_POSITION));
    }

}
