package org.firstinspires.ftc.teamcode.autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Intake;
import org.firstinspires.ftc.teamcode.Shooter;
import org.firstinspires.ftc.teamcode.TeleopPoseManager;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Configurable
@Autonomous(name = "\uD83D\uDD35 blueAutoDepot")
public class blueAutoDepot extends LinearOpMode {
    //define poses
    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);
    public static double FIRST_FLOWER_Y = 50.6335;
    public static double FIRST_FLOWER_X = 5.5;
    public static double SECOND_FLOWER_Y = 131.5;
    public static double SECOND_FLOWER_X = 40.2;
    public static double SHIMMY_OFFSET_BACKWARD = 2;
    public static double SHIMMY_OFFSET_FORWARD_FIRST_FLOWER = 1.1;
    public static double SHIMMY_OFFSET_FORWARD_SECOND_FLOWER = 0.6;

    public static double DEPOT_TIMEOUT_TIME_MS = 2500;


    public static double SECOND_SHOOT_Y = 131.5;
    public static double SECOND_SHOOT_X = 52.72;

    public static double SHOOT_SECOND_FLOWER_ANGLE = 261;
    public static double FIRST_REV_UP_WAIT_TIME_MS = 1850;
    public static double SECOND_REV_UP_WAIT_TIME_MS = 400;
    public static double THIRD_REV_UP_WAIT_TIME_MS = 400;
    public static double FOURTH_REV_UP_WAIT_TIME_MS = 400;
    public static double TIP_WAIT_TIME_MS = 1000;
    public static double SHOOTING_WAIT_TIME_MS = 1150;
    public static double SHOOTING_WAIT_TIME_MS_2 = 1250;

    public static double FIRST_FLOWER_WAIT_TIME_MS = 750;
    public static double SECOND_FLOWER_WAIT_TIME_MS = 750;
    public static double FIRST_FLOWER_DROP_RAMP_WAIT_TIME_MS = 300;

    private final Pose start = poseFactory.of(55, 11.26, 0);
    private final Pose goToIntakeDepot = poseFactory.of(0, 9.0866, 90);
    private final Pose goToIntakeDepotControl1 = poseFactory.of(0, 28.3869, 0);
    private final Pose goToShootDepot = poseFactory.of(SECOND_SHOOT_X, SECOND_SHOOT_Y, SHOOT_SECOND_FLOWER_ANGLE);
    private final Pose goToShootDepotControl1 = poseFactory.of(9.9955, 53.4613, 0);
    private final Pose goToShootDepotControl2 = poseFactory.of(45.7864, 118.876, 0);
    private final Pose goToShootDepotSegment2Start = poseFactory.of(52.72, 131.5, 0);
    private final Pose goToShootDepotSegment2End = poseFactory.of(52.72, 131.5, SHOOT_SECOND_FLOWER_ANGLE);
    private final Pose goToFirstFlower = poseFactory.of(FIRST_FLOWER_X, FIRST_FLOWER_Y, 0);
    private final Pose goToFirstFlowerControl1 = poseFactory.of(18.9832, 91.4957, 0);
    private final Pose goToFirstFlowerSegment2Start = poseFactory.of(17.2658, 50.6335, 0);
    private final Pose goToFirstFlowerSegment2End = poseFactory.of(17.2658, 50.6335, 0);
    private final Pose intakeFirstFlower = poseFactory.of(17.2658, FIRST_FLOWER_Y, 0);
    private final Pose shimmyBackFirstFlower = poseFactory.of(FIRST_FLOWER_X + SHIMMY_OFFSET_BACKWARD, FIRST_FLOWER_Y,0);
    private final Pose shimmyForwardFirstFlower = poseFactory.of(FIRST_FLOWER_X - SHIMMY_OFFSET_FORWARD_FIRST_FLOWER, FIRST_FLOWER_Y, 0);
    private final Pose backUpFromFirstFlower = poseFactory.of(17.5657, 50.63, 0);
    private final Pose goToShootFirstFlower = poseFactory.of(SECOND_SHOOT_X, SECOND_SHOOT_Y, SHOOT_SECOND_FLOWER_ANGLE);
    private final Pose goToShootFirstFlowerControl1 = poseFactory.of(13.2552, 80.9501, 0);
    private final Pose goToShootFirstFlowerSegment2Start = poseFactory.of(52.72, 131.5, 0);
    private final Pose goToShootFirstFlowerSegment2End = poseFactory.of(52.72, 131.5, SHOOT_SECOND_FLOWER_ANGLE);
    private final Pose intakeSecondFlowerStart = poseFactory.of(52.72, 131.5, SHOOT_SECOND_FLOWER_ANGLE);
    private final Pose intakeSecondFlower = poseFactory.of(SECOND_FLOWER_X, SECOND_FLOWER_Y, 270);
    private final Pose intakeSecondFlowerControl1 = poseFactory.of(48.2351, 111.8873, 0);
    private final Pose shimmyBackSecondFlower = poseFactory.of(SECOND_FLOWER_X, SECOND_FLOWER_Y - SHIMMY_OFFSET_BACKWARD, 270);
    private final Pose shimmyForwardSecondFlower = poseFactory.of(SECOND_FLOWER_X, SECOND_FLOWER_Y + SHIMMY_OFFSET_FORWARD_SECOND_FLOWER, 270);
    private final Pose goToShootSecondFlowerStart = poseFactory.of(40.2, 132.1, 270);
    private final Pose goToShootSecondFlower = poseFactory.of(SECOND_SHOOT_X, SECOND_SHOOT_Y, SHOOT_SECOND_FLOWER_ANGLE);
    private final Pose goToShootSecondFlowerControl1 = poseFactory.of(52.0167, 119.8707, 0);
    private final Pose park = poseFactory.of(10.232, 118.4468, 175.1916);
    private final Pose parkControl1 = poseFactory.of(52.0519, 114.9289, 0);

    //initialize paths from poses

    public Path goToIntakeDepot() {
        return Paths.curve(start, goToIntakeDepotControl1, goToIntakeDepot).constant(goToIntakeDepot);
    }

    public Path goToShootDepot() {
        return Paths.curve(goToIntakeDepot, goToShootDepotControl1, goToShootDepotControl2, goToShootDepot).heading(Interpolator.piecewise().until(0.8016, Interpolator.tangent).until(1, Interpolator.linear(goToShootDepotSegment2Start, goToShootDepotSegment2End)));
    }

    public Path goToIntakeFirstFlower() {
        return Paths.curve(goToShootDepot, goToFirstFlowerControl1, goToFirstFlower).heading(Interpolator.piecewise().until(0.7989, Interpolator.tangent).until(1, Interpolator.linear(goToFirstFlowerSegment2Start, goToFirstFlowerSegment2End)));
    }

    public Path intakeFirstFlower() {
        return Paths.line(goToFirstFlower, intakeFirstFlower).constant(intakeFirstFlower);
    }

    public Path pushForwardFirstFlower() {
        return Paths.line(intakeFirstFlower, shimmyForwardFirstFlower).constant(shimmyForwardFirstFlower);
    }

    public Path shimmeyBackFirstFlower() {
        return Paths.line(shimmyForwardFirstFlower, shimmyBackFirstFlower).constant(shimmyBackFirstFlower);
    }

    public Path shimmeyForwardFirstFlower() {
        return Paths.line(shimmyBackFirstFlower, shimmyForwardFirstFlower).constant(shimmyForwardFirstFlower);
    }

    public Path backUpFromFirstFlower() {
        return Paths.line(shimmyForwardFirstFlower, backUpFromFirstFlower).tangent();
    }

    public Path goToShootFirstFlower() {
        return Paths.curve(backUpFromFirstFlower, goToShootFirstFlowerControl1, goToShootFirstFlower).heading(Interpolator.piecewise().until(0.8, Interpolator.tangent).until(1, Interpolator.linear(goToShootFirstFlowerSegment2Start, goToShootFirstFlowerSegment2End)));
    }

    public Path intakeSecondFlower() {
        return Paths.curve(intakeSecondFlowerStart, intakeSecondFlowerControl1, intakeSecondFlower).linear(intakeSecondFlowerStart, intakeSecondFlower);
    }

    public Path pushForwardSecondFlower() {
        return Paths.line(intakeSecondFlower, shimmyForwardSecondFlower).constant(shimmyForwardSecondFlower);
    }

    public Path shimmeyBackSecondFlower() {
        return Paths.line(shimmyForwardSecondFlower, shimmyBackSecondFlower).constant(shimmyBackSecondFlower);
    }

    public Path shimmeyForwardSecondFlower() {
        return Paths.line(shimmyBackSecondFlower, shimmyForwardSecondFlower).constant(shimmyForwardSecondFlower);
    }

    public Path goToShootSecondFlower() {
        return Paths.curve(goToShootSecondFlowerStart, goToShootSecondFlowerControl1, goToShootSecondFlower).linear(goToShootSecondFlowerStart, goToShootSecondFlower);
    }

    public Path park() {
        return Paths.curve(goToShootSecondFlower, parkControl1, park).tangent();
    }

    @Override
    public void runOpMode() {
        //Since the scheduler is static, we need to reset it before each OpMode
        //so commands don't carry over from one OpMode to the next
        Scheduler.reset();

        // Initialize hardware
        Shooter shooter = new Shooter(this);
        Intake intake = new Intake(this);

        //initialize follower
        Follower follower = Constants.create(hardwareMap);
        follower.setPose(start);


        Command autoSequence =
                parallel(
                        TeleopPoseManager.initializeTeleop(TeleopPoseManager.Team.BLUE, follower.pose()),
                        sequential(
                                //shoot preloads
                                shooter.setRPM(2200),
                                shooter.setHood(0.195),
                                shooter.openGate(),
                                waitMs(FIRST_REV_UP_WAIT_TIME_MS),
                                intake.turnOnIntakeSlow(),
                                waitMs(SHOOTING_WAIT_TIME_MS),
                                shooter.closeGate(),

                                //go to intake depot and turn on intake in the middle of the path
                                parallel(
                                        race(follow(follower, goToIntakeDepot()),
                                                waitMs(DEPOT_TIMEOUT_TIME_MS)
                                        ),
                                        sequential(
                                                waitMs(DEPOT_TIMEOUT_TIME_MS/3),
                                                intake.turnOnIntake())

                                ),

                                //go to shoot depot
                                parallel(
                                        follow(follower, goToShootDepot()),
                                        shooter.setRPM(2180),
                                        shooter.setHood(0.195)
                                ),
                                intake.turnOffIntake(),
                                //shoot depot
                                shooter.openGate(),
                                waitMs(TIP_WAIT_TIME_MS),
                                waitMs(SECOND_REV_UP_WAIT_TIME_MS),
                                intake.turnOnIntake(),
                                waitMs(SHOOTING_WAIT_TIME_MS_2),
                                shooter.closeGate(),

                                //go to intake first flower
                                parallel(follow(follower, goToIntakeFirstFlower()),
                                        sequential(
//                                waitMs(2000),
                                                intake.putDownRampHalfway())
                                ),
                                intake.putDownRamp(),
                                waitMs(FIRST_FLOWER_DROP_RAMP_WAIT_TIME_MS),
                                follow(follower, intakeFirstFlower()),
                                //turn on intake and wait for balls to be intaked
                                intake.turnOnIntake(),
                                race(
                                        follow(follower, pushForwardFirstFlower()),
                                        waitMs(FIRST_FLOWER_WAIT_TIME_MS)),
                                //shimmey
                                follow(follower,shimmeyBackFirstFlower()),
                                race(
                                    follow(follower, shimmeyForwardFirstFlower()),
                                    waitMs(FIRST_FLOWER_WAIT_TIME_MS)),


                                //go to shoot first flower
                                follow(follower, backUpFromFirstFlower()),
                                follow(follower, goToShootFirstFlower()),
                                intake.turnOffIntake(),

                                //shoot first flower
                                shooter.setRPM(2180),
                                shooter.setHood(0.195),
                                shooter.openGate(),
                                waitMs(THIRD_REV_UP_WAIT_TIME_MS),
                                intake.turnOnIntake(),
                                waitMs(SHOOTING_WAIT_TIME_MS_2),
                                shooter.closeGate(),

                                //go to intake second flower
                                follow(follower, intakeSecondFlower()),
                                //turn on intake and wait to intake balls
                                intake.turnOnIntake(),
                                //shimmey
//                                follow(follower, shimmeyBackSecondFlower()),
                                race(
                                        follow(follower, pushForwardSecondFlower()),
                                        waitMs(SECOND_FLOWER_WAIT_TIME_MS)),
                                follow(follower,shimmeyBackSecondFlower()),
                                race(
                                        follow(follower, shimmeyForwardSecondFlower()),
                                        waitMs(SECOND_FLOWER_WAIT_TIME_MS)),



                                //go to shoot second flower
                                follow(follower, goToShootSecondFlower()),
                                intake.turnOffIntake(),

                                //shoot second flower
                                shooter.setRPM(2180),
                                shooter.setHood(0.195),
                                shooter.openGate(),
                                waitMs(FOURTH_REV_UP_WAIT_TIME_MS),
                                intake.turnOnIntake(),
                                waitMs(SHOOTING_WAIT_TIME_MS),
                                shooter.closeGate(),

                                //goes to park
                                follow(follower, park())
                        )
                );

        JoinedTelemetry joinedTelemetry = new JoinedTelemetry(PanelsTelemetry.INSTANCE.getFtcTelemetry(), telemetry);

        waitForStart();

        // Schedule the sequence when the OpMode starts
        schedule(autoSequence);
        while (opModeIsActive()) {
            //update the follower
            follower.update();

            // Run the scheduler each loop
            Scheduler.execute();

            //telemetry
            joinedTelemetry.addData("shooter velocity", shooter.shooterLeftGetVelocity());

            //TODO: comment this to see regression velocity
//            joinedTelemetry.addData("target velocity", Shooter.staticRPM * Shooter.SHOOTER_GEAR_REDUCTION);
            //TODO: uncomment this to see regression velocity
            joinedTelemetry.addData("target velocity", shooter.currentTargetRPMTicksPerSecond * Shooter.TICKS_PER_SECOND_TO_RPM);
            joinedTelemetry.update();

        }
    }
}
