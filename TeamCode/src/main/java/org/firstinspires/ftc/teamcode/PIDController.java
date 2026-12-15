package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDController {

    private final double P;
    private final double I;
    private final double D;

    private double integralSum = 0;
    private double lastError = 0;

    ElapsedTime timer;
    public PIDController(double P, double I, double D){
        this.timer = new ElapsedTime();

        this.P = P;
        this.I = I;
        this.D = D;
    }

    public double updateLoop(double target, double current){

        double error = target - current;

        integralSum += error * timer.seconds();

        double derivative = (error-lastError)/timer.seconds();

        double output = (error * P) + (integralSum * I) + (derivative * D);

        lastError = error;
        timer.reset();

        return output;
    }
}
