package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDController {

    protected final double P;
    protected final double I;
    protected final double D;

    protected double integralSum = 0;
    protected double lastError = 0;

    ElapsedTime timer;
    public PIDController(double P, double I, double D){
        this.timer = new ElapsedTime();

        this.P = P;
        this.I = I;
        this.D = D;
    }

    public double updateLoop(double targetAngle, double currentAngle){

        double bearing = targetAngle - currentAngle;

        integralSum += bearing * timer.seconds();

        double derivative = (bearing-lastError)/timer.seconds();

        double output = (bearing * P) + (integralSum * I) + (derivative * D);

        lastError = bearing;
        timer.reset();

        return output;
    }
}
