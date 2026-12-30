package org.firstinspires.ftc.teamcode;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Configurable
@TeleOp(name = "productionOpmode")
public class productionOpmode extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        //panels telemetry
        JoinedTelemetry joinedTelemetry = new JoinedTelemetry(PanelsTelemetry.INSTANCE.getFtcTelemetry(), telemetry);

        //manual hood variables //TODO: REMOVE
        double increment = 0.01;
        double testPosition = 0;
        boolean pressed = false;



        //initialize subsystems
        Intake intake = new Intake(this);
        Shooter shooter = new Shooter(this);
        Drivetrain drivetrain = new Drivetrain( this);
//        Turret turret = new Turret(this);
        IndicatorLight light = new IndicatorLight(this);

        //initialize follower
        Follower follower = Constants.create(hardwareMap);
        follower.setPose(TeleopPoseManager.currentPose);

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()){

            //update follower
            follower.update();

            //GAMEPAD 1 CONTROLS
            if (gamepad1.a){
                //autoalign
//                drivetrain.driveAutoAlign(gamepad1, drivetrain.autoAlignTwoStageProportionalController(-drivetrain.calculateOdoGoalBearing(drivetrain.calculatePollenShooterPose(follower.pose(), Shooter.POLLEN_X_OFFSET, Shooter.POLLEN_Y_OFFSET), drivetrain.getCurrentAutoAlignGoalPose())));
            }
            else if (gamepad1.x){
                drivetrain.resetIMU();
            }
            else{
                drivetrain.drive(gamepad1);
            }

            //relocalization logic
            if (TeleopPoseManager.currentTeam == TeleopPoseManager.Team.RED){
                if (gamepad1.dpad_down){
                    follower.setPose(TeleopPoseManager.RED_BOTTOM_LEFT_POSE);
                }
                else if (gamepad1.dpad_right){
                    follower.setPose(TeleopPoseManager.RED_BOTTOM_RIGHT_POSE);
                }
                else if(gamepad1.dpad_left){
                    follower.setPose(TeleopPoseManager.RED_TOP_LEFT_POSE);
                }
                else if(gamepad1.dpad_up){
                    follower.setPose(TeleopPoseManager.RED_TOP_RIGHT_POSE);
                }
            }
            else if (TeleopPoseManager.currentTeam == TeleopPoseManager.Team.BLUE){
                if (gamepad1.dpad_down){
                    follower.setPose(TeleopPoseManager.BLUE_BOTTOM_LEFT_POSE);
                }
                else if (gamepad1.dpad_right){
                    follower.setPose(TeleopPoseManager.BLUE_BOTTOM_RIGHT_POSE);
                }
                else if(gamepad1.dpad_left){
                    follower.setPose(TeleopPoseManager.BLUE_TOP_LEFT_POSE);
                }
                else if(gamepad1.dpad_up){
                    follower.setPose(TeleopPoseManager.BLUE_TOP_RIGHT_POSE);
                }
            }

            //GAMEPAD 2 CONTROLS
            intake.toggleRampMode(gamepad2);
            shooter.toggleShooter(gamepad2);
            if (gamepad2.a){
                //don't run the intake if its full (disabled)
//                if(!intake.getFull()){
                if (!shooter.isOn()) {
                    intake.intakePollen();
                }
                else {
                    intake.intakePollenShooting();
                }
            }
//                else{
//                    intake.turnOffPollen();
//                }
            else if (gamepad2.b){
                intake.outtakePollen();
            }
            else{
                intake.turnOffPollen();
            }

            //SHOOTER VELOCITY LOGIC
            if (shooter.isOn()){
                //TODO: comment this to turn on regression
                shooter.setTargetRPM(Shooter.staticRPM);

  //             TODO: uncomment this to turn on regression
//                shooter.setTargetRPM(shooter.calculateRPMRegression(drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose())));
//                shooter.setHoodPosition(shooter.calculateHoodRegression(drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose())));

                shooter.updateShooterVelocity();
            }
            else {
//                TODO: uncomment this to turn on regression
//                shooter.setTargetRPM(shooter.calculateRPMRegression(drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose())));
//                shooter.setHoodPosition(shooter.calculateHoodRegression(drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose())));
//                shooter.updateShooterVelocity();

                //TODO: comment this to turn on regression
                shooter.setTargetRPM(0);
                shooter.updateShooterVelocity();

                shooter.setGatePosition(Shooter.GATE_CLOSED_POSITION);
            }

//            manual hood control TODO:REMOVE
//            if(gamepad2.right_bumper && !gamepad2.left_bumper && !pressed){
//                testPosition += increment;
//                pressed = true;
//            }
//            else if (gamepad2.left_bumper && !gamepad2.right_bumper && !pressed){
//                testPosition -= increment;
//                pressed = true;
//            }
//            else if (!gamepad2.right_bumper && !gamepad2.left_bumper && pressed){
//                pressed = false;
//            }
//            testPosition = Math.max(0, Math.min(testPosition, 0.36));
//
//
//            shooter.setHoodPosition(testPosition);

            //TURRETTT
//            turret.updateCurrentAngle();
//            double targetAngle = turret.getTargetAngle(
//                    drivetrain.getCurrentAutoAlignGoalPose(),
//                    drivetrain.calculatePollenShooterPose(follower.pose(), Shooter.POLLEN_X_OFFSET, Shooter.POLLEN_Y_OFFSET)
//            );
//            turret.spinToTargetAngle(targetAngle);

            //light
            if(intake.getFull()){
                light.setIndicatorLight(IndicatorLight.INDICATOR_LIGHT_YELLOW);
            }
            else{
                light.setIndicatorLight(IndicatorLight.INDICATOR_LIGHT_OFF);
            }



//            joinedTelemetry.addData("turret bearing", turret.normalizeAngle(targetAngle - turret.getCurrentAngle()));
            //telemetry
            joinedTelemetry.addData("servopos:", testPosition);

            joinedTelemetry.addData("target rpm", Shooter.staticRPM);
            joinedTelemetry.addData("rpm", shooter.shooterLeftGetVelocity() *  Shooter.TICKS_PER_SECOND_TO_RPM * (1/Shooter.SHOOTER_GEAR_REDUCTION));

            //TODO: comment this to see regression velocity
//            joinedTelemetry.addData("target velocity", Shooter.staticRPM * Shooter.SHOOTER_GEAR_REDUCTION);
            //TODO: uncomment this to see regression velocity
            joinedTelemetry.addData("target velocity", shooter.calculateRPMRegression(drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose())) * Shooter.SHOOTER_GEAR_REDUCTION);

            joinedTelemetry.addData("shooter regression velocity:", shooter.calculateRPMRegression(drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose())));
            joinedTelemetry.addData("shooter regression hood:", shooter.calculateHoodRegression(drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose())));

            joinedTelemetry.addData("current pose:", follower.pose());
            joinedTelemetry.addData("current angle:", Math.toDegrees(follower.pose().heading()));
            joinedTelemetry.addData("current bearing:", Math.toDegrees(drivetrain.calculateOdoGoalBearing(follower.pose(), drivetrain.getCurrentGoalPose())));

            joinedTelemetry.addData("current distance:", drivetrain.calculateOdoGoalDistance(follower.pose(), drivetrain.getCurrentGoalPose()));
            joinedTelemetry.addData("currentGoal", drivetrain.getCurrentGoalPose());


            //update everything

            //update all telemetry
            joinedTelemetry.update();
//            panelsTelemetry.update(telemetry);

            //update drivetrain imu for field centric
            drivetrain.updateIMU();


            //shooter updates
            //automatically opens gate when shooter passes threshold and rumble controller
            shooter.controlGate(gamepad2);

            shooter.updateGamepad(gamepad2);
            shooter.updateShooterThreshold();

            //intake updates
            intake.updateGamepad(gamepad2);
            intake.updateFull();

            //drivetrain updates
            drivetrain.updateCurrentGoalPose(follower.pose());

            //update follower on panels
            Drawing.drawDebug(follower);
        }
    }
}
