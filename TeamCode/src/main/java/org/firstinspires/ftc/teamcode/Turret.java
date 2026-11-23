package org.firstinspires.ftc.teamcode;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Vector;
import com.pedropathing.math.Vector2D;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
public class Turret {
    //two continuous servos for rotation
    public Servo leftCont;
    public Servo rightCont;
    public IMU imu;
    private double botHeading;
    private OpMode opMode;
    public static double AUTO_ALIGN_TURN_POWER_MULTIPLIER_MIDPOINT = 0.45;
    public Turret(OpMode linearopmode)
    {
        this.opMode = linearopmode;
        leftCont = opMode.hardwareMap.get(Servo.class, "leftcont");
        rightCont = opMode.hardwareMap.get(Servo.class, "rightcont");

        imu = opMode.hardwareMap.get(IMU.class, "imu");

        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP));
        // actually set the parameters
        imu.initialize(parameters);
    }

    public void resetIMU(){
        imu.resetYaw();
    }

    public void updateIMU(){
        botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }

}
