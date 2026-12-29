package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Servo;

public class IndicatorLight {
    private OpMode opMode;
    private Servo indicatorLight;
    public static final double INDICATOR_LIGHT_OFF = 0.000;
    public static final double INDICATOR_LIGHT_RED = 0.277;
    public static final double INDICATOR_LIGHT_ORANGE = 0.333;
    public static final double INDICATOR_LIGHT_YELLOW = 0.388;
    public static final double INDICATOR_LIGHT_SAGE = 0.444;
    public static final double INDICATOR_LIGHT_GREEN = 0.500;
    public static final double INDICATOR_LIGHT_AZURE = 0.555;
    public static final double INDICATOR_LIGHT_BLUE = 0.611;
    public static final double INDICATOR_LIGHT_INDIGO = 0.666;
    public static final double INDICATOR_LIGHT_PURPLE = 0.722;
    public static final double INDICATOR_LIGHT_WHITE = 1.000;
    private double currentColor = 0.0;

    public IndicatorLight(OpMode linearopmode){
        this.opMode = linearopmode;
        indicatorLight = opMode.hardwareMap.get(Servo.class, "light");
    }

    public void setIndicatorLight(double color){
        indicatorLight.setPosition(color);
    }

    public void setRGB() {
        indicatorLight.setPosition(0.277 + (currentColor % 0.723));
        currentColor += 0.0005;
    }
}