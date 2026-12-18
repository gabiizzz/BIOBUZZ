package org.firstinspires.ftc.teamcode.deprecated_Auto;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.StopperSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.TurretSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;


@Autonomous
@Disabled
public class autoRedLong extends CommandOpMode{
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.5, 10, -90); // TUNE Y (same as blueShort)
    private final Pose point1 = poseFactory.of(8.0556, 97.0908, 180);
    private final Pose point1Control1 = poseFactory.of(22.7364, 19.0586, 0);
    private final Pose point1Control2 = poseFactory.of(44.7258, 103.519, 0);

    public Path path1() {
        return Paths.curve(start, point1Control1, point1Control2, point1).linear(start, point1);
    }

    Follower follower;
    IntakeSubsystem intake;
    TurretSubsystem turret;
    StopperSubsystem stopper;



    @Override
    public void initialize() {
        //      flower = new FlowerSubsystem(hardwareMap);
        //      flower.initPosition();

        follower = Constants.create(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap);
        turret = new TurretSubsystem(hardwareMap);
        stopper = new StopperSubsystem(hardwareMap);

        follower.setPose(start);
        stopper.STOP();

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(100, 0, 0, 10);
        turret.shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        turret.shooter2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        // waitForStart(); // needs to be checked if ok; Gemini says it's wrong

        schedule(
                new SequentialCommandGroup(
                        // shoot
                        new InstantCommand(()-> turret.startMotor()),
                        new InstantCommand(()-> stopper.ALLOW()),
                        new WaitCommand(2000),
                        new InstantCommand(()-> intake.shootingIntake()),
                        new WaitCommand(1250),

                        // stop
                        new ParallelCommandGroup(
                                new InstantCommand(()-> intake.stopIntake()),
                                new InstantCommand(()-> stopper.STOP()),
                                new InstantCommand(()-> turret.stopMotor())
                        ),
                        // park
                        new InstantCommand(()-> follower.follow(path1()))
                )
        );
    }
    @Override
    public void run() {
        super.run();
        follower.update();
        telemetry.update();
    }
}
