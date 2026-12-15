package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

public class TurretPIDController {

    private final double P;
    private final double I;
    private final double D;

    private double integralSum = 0;
    private double lastError = 0;

    ElapsedTime timer;
    public TurretPIDController(double P, double I, double D){
        this.timer = new ElapsedTime();

        this.P = P;
        this.I = I;
        this.D = D;
    }

    public double updateLoop(double targetAngle, double currentAngle){

        double bearing = targetAngle - currentAngle;

        bearing = ((bearing + 180) % 360 + 360) % 360 - 180;

        integralSum += bearing * timer.seconds();

        double derivative = (bearing-lastError)/timer.seconds();

        double output = (bearing * P) + (integralSum * I) + (derivative * D);

        lastError = bearing;
        timer.reset();

        return output;
    }
}
