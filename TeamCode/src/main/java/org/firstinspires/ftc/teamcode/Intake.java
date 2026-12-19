
package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.parallel;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

@Configurable
public class Intake {
    // front is relative to the direction that the intake is facing

    //ignoring nectar for meet 1
//    private DcMotor nectarTransferFront;
//    private DcMotor nectarTransferTop;
    private DcMotor pollenIntake;
    private DcMotor pollenTransfer;
    private Servo rampLeft;
    private Servo rampRight;

    //constant variables for ramp
    public static double RAMP_UP_POSITION = 0.54;
    public static double RAMP_MIDDLE_POSITION = 0.2;
    public static double RAMP_DOWN_POSITION = 0;
    //public NormalizedColorSensor colors;
    double hue;

    //gamepad variables for toggling ramp mode
    private Gamepad currentGamepad = new Gamepad();
    private Gamepad previousGamepad = new Gamepad();
    private boolean rampMode = false;

    public static final double INTAKE_SPEED = 1; // change this to speed up or slow down intakes
    public static double SHOOTING_INTAKE_SPEED = 1; //lower shooting power so the PIDF can compensate
    public static double SHOOTING_TRANSFER_SPEED = 0.8; //lower shooting power so the PIDF can compensate

    private OpMode opMode;

    public Intake(OpMode opmode)
    {
        opMode = opmode;
//        nectarTransferFront = opMode.hardwareMap.get(DcMotor.class, "nectarFront");
//        nectarTransferTop = opMode.hardwareMap.get(DcMotor.class, "nectarTop");
        pollenIntake = opMode.hardwareMap.get(DcMotor.class, "intake");
        pollenTransfer = opMode.hardwareMap.get(DcMotor.class, "transfer");

        rampLeft = opMode.hardwareMap.get(Servo.class, "flowerrampleft");
        rampRight = opMode.hardwareMap.get(Servo.class, "flowerrampright");

//        rampRight.setDirection(Servo.Direction.REVERSE);

        setRampPosition(RAMP_UP_POSITION);
        //colors = opmode.hardwareMap.get()

//        pollenIntake.setDirection(DcMotorSimple.Direction.REVERSE);
//        pollenTransfer.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void intakePollen()
    {
            pollenIntake.setPower(INTAKE_SPEED);
            pollenTransfer.setPower(INTAKE_SPEED/2); //reduce transfer to reduce wear
//            pollenTransfer.setPower(INTAKE_SPEED);
    }

    public void intakePollenShooting(){
        pollenIntake.setPower(SHOOTING_INTAKE_SPEED);
        pollenTransfer.setPower(SHOOTING_TRANSFER_SPEED); //speed up transfer when shooting
    }

    public void outtakePollen()
    {
        pollenIntake.setPower(-INTAKE_SPEED);
        pollenTransfer.setPower(-INTAKE_SPEED);
    }

    public void turnOffPollen()
    {
        pollenIntake.setPower(0);
        pollenTransfer.setPower(0);
    }

    public void updateGamepad(Gamepad gamepad){
        previousGamepad.copy(currentGamepad);
        currentGamepad.copy(gamepad);
    }

    public void setRampPosition(double position){
        rampLeft.setPosition(position);
        rampRight.setPosition(position);
    }

    public void toggleRampMode(Gamepad gamepad){
        if (currentGamepad.dpad_down && !previousGamepad.dpad_down){ //change this to change toggle button
            rampMode = !rampMode;
        }

        if (rampMode){
            setRampPosition(RAMP_DOWN_POSITION);
        }
        else{
            setRampPosition(RAMP_UP_POSITION);
        }
    }
    public boolean isRampModeOn(){
        return rampMode;
    }

    //AUTO COMMANDS

    public Command putDownRamp(){
        return instant(() -> setRampPosition(RAMP_DOWN_POSITION));
    }

    public Command putDownRampHalfway(){
        return instant(() -> setRampPosition(RAMP_MIDDLE_POSITION));
    }

    public Command putUpRamp(){
        return instant(() -> setRampPosition(RAMP_UP_POSITION));
    }

    public Command turnOnIntake(){
        return parallel(
                instant(() -> pollenIntake.setPower(INTAKE_SPEED)),
                instant(() -> pollenTransfer.setPower(INTAKE_SPEED))
        );
    }

    public Command turnOnIntakeSlow(){
        return parallel(
                instant(() -> pollenIntake.setPower(SHOOTING_INTAKE_SPEED)),
                instant(() -> pollenTransfer.setPower(SHOOTING_INTAKE_SPEED))
        );
    }


    public Command turnOnTransfer(double speed) {
        return instant(() -> pollenTransfer.setPower(speed));
    }

    public Command turnOffIntake(){
        return parallel(
                instant(() -> pollenIntake.setPower(0)),
                instant(() -> pollenTransfer.setPower(0))
        );
    }
//    public void intakeNectar()
//    {
//        nectarTransferFront.setPower(INTAKE_SPEED);
//        nectarTransferTop.setPower(INTAKE_SPEED);
//    }
//
//    public void outtakeNectar()
//    {
//        nectarTransferFront.setPower(-INTAKE_SPEED);
//        nectarTransferTop.setPower(-INTAKE_SPEED);
//    }
//
//    public void turnOffNectar()
//    {
//       nectarTransferFront.setPower(0);
//       nectarTransferTop.setPower(0);
//    }

}
