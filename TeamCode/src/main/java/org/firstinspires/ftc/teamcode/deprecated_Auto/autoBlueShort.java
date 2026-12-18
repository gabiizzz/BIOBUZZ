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
public class autoBlueShort extends CommandOpMode{
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(131.7949, 8.8568, -90);
    private final Pose path1 = poseFactory.of(82.5, 8.7881, -90); // TUNE Y (same as RedLong)
    private final Pose path1Control1 = poseFactory.of(100.9275, 37.6651, 0);
    private final Pose point2Start = poseFactory.of(82.5, 8.7881, -90); // TUNE Y (same as the other)
    private final Pose point2 = poseFactory.of(133.5475, 26.3509, 0);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).constant(path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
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
                        new InstantCommand(()-> follower.follow(path1())),
                        // wait for tip
                        new WaitCommand(7000),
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
                        new InstantCommand(()-> follower.follow(path2()))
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
