package org.firstinspires.ftc.teamcode;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
public class Turret {
    //two continuous servos for rotation
    public CRServo turretLeft;
    public CRServo turretRight;
    public DcMotorEx turretEncoder;
    public IMU imu;
    private double botHeading;
    private OpMode opMode;
    private Gamepad currentGamepad = new Gamepad();
    private Gamepad previousGamepad = new Gamepad();
    public Turret(OpMode linearopmode)
    {
        //spinning servos clockwise will turn the turret counterclockwise so they are reversed
        this.opMode = linearopmode;

        turretLeft = opMode.hardwareMap.get(CRServo.class, "leftcont");
        turretRight = opMode.hardwareMap.get(CRServo.class, "rightcont");
        turretEncoder = opMode.hardwareMap.get(DcMotorEx.class, "encoder");

        turretLeft.setDirection(CRServo.Direction.REVERSE);
        turretRight.setDirection(CRServo.Direction.REVERSE);

        turretEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretEncoder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

    }



    public double calculateTurretAngle(){

    }


    public void resetRotation(){
        turretEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    public void testTurn(Gamepad gmpd){
        turretRight.setPower(gmpd.right_stick_x/2);
        turretLeft.setPower(gmpd.right_stick_x/2);
    }

}
