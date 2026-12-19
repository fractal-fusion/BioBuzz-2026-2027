package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDController {

    protected final double P;
    protected final double I;
    protected final double D;

    protected double integralSum = 0;
    protected double lastError = 0;

    protected double kV;
    protected double kS;

    ElapsedTime timer;
    public PIDController(double P, double I, double D, double kV, double kS){
        this.timer = new ElapsedTime();

        this.P = P;
        this.I = I;
        this.D = D;

        this.kV = kV;
        this.kS = kS;
    }

    public double updateLoop(double target, double current){

        double error = target - current;

        integralSum += error * timer.seconds();

        double derivative = (error-lastError)/timer.seconds();

        double output = (error * P) + (integralSum * I) + (derivative * D) + (target * kV) + kS;

        lastError = error;
        timer.reset();

        return output;
    }
}
