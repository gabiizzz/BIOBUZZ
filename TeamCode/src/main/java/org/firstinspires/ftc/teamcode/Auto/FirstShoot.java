package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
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

/*

            AUTONOMIE CARE MERGE IN CAZUL IN CARE INCEPETI DIN PARTE UNDE TREBUIE SA ARUNCATI PRIMII
            MERGE SI PE ROSU SI PE ALBASTRU PT CA E MIRRORED TERENUL

*/


@Autonomous(group = "AUTO", name = "SHOOT_FIRST")
public class FirstShoot extends CommandOpMode {
// -------------------------------------SUBSYSTEMS--------------------------------------------------
    Follower follower;
    IntakeSubsystem intake;
    TurretSubsystem turret;
    StopperSubsystem stopper;

// ---------------------------------------POSES-----------------------------------------------------
private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 270);
    private final Pose stack = poseFactory.of(14, 7.5, 240);
    private final Pose stackControl1 = poseFactory.of(25.7994, 13.7443, 0);
    private final Pose takeStackStart = poseFactory.of(14, 7.5, 240);
    private final Pose takeStack = poseFactory.of(6.3591, 7.5, 240);
    private final Pose shootStackStart = poseFactory.of(6.3591, 7.5, 260);
    private final Pose shootStack = poseFactory.of(56, 8, 270);
    private final Pose point4Start = poseFactory.of(56, 8, 270);
    private final Pose point4 = poseFactory.of(56, 58, 0);
// -------------------------------------------------------------------------------------------------
public Path stack() {
    return Paths.curve(start, stackControl1, stack).linear(start, stack);
}

    public Path takeStack() {
        return Paths.line(takeStackStart, takeStack).linear(takeStackStart, takeStack);
    }

    public Path shootStack() {
        return Paths.line(shootStackStart, shootStack).linear(shootStackStart, shootStack);
    }

    public Path Park() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }
// -------------------------------------------------------------------------------------------------

    @Override
    public void initialize() {
        follower = Constants.create(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap);
        turret = new TurretSubsystem(hardwareMap);
        stopper = new StopperSubsystem(hardwareMap);

        follower.setPose(start);
        stopper.STOP();

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(100, 0, 0, 10);
        turret.shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        turret.shooter2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        schedule(
                new SequentialCommandGroup(
                        new InstantCommand(()-> turret.startMotor()),
                        new WaitCommand(2000),
                        //new InstantCommand(()-> follower.follow(path1())),
                        new InstantCommand(()-> stopper.ALLOW()),
                        new WaitCommand(800),
                        new InstantCommand(()-> intake.startIntake()),
                        new WaitCommand(3000),
                        new InstantCommand(()-> stopper.STOP()),
                        new InstantCommand(()-> follower.follow(stack())),
                        new WaitCommand(500),
                        new InstantCommand(()-> follower.follow(takeStack())),
                        new WaitCommand(500),
                        new ParallelCommandGroup(
                                new InstantCommand(()-> intake.stopIntake()),
                                new InstantCommand(()-> follower.follow(shootStack()))
                        ),
                        new WaitCommand(500),
                        new ParallelCommandGroup(
                                new InstantCommand(()-> stopper.ALLOW()),
                                new InstantCommand(()-> intake.startIntake())
                        ),
                        new WaitCommand(2000),
                        new ParallelCommandGroup(
                                new InstantCommand(()-> stopper.STOP()),
                                new InstantCommand(()-> intake.stopIntake()),
                                new InstantCommand(()-> follower.follow(Park()))
                        )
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
