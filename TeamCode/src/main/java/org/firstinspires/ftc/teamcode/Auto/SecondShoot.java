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

            AUTONOMIE CARE MERGE IN CAZUL IN CARE INCEPETI DIN PARTEA UNDE TREBUIE SA ASTEPTATI
            MERGE SI PE ROSU SI PE ALBASTRU PT CA E MIRRORED TERENUL

*/

@Autonomous(group = "AUTO", name = "SHOOT_SECOND")
public class SecondShoot extends CommandOpMode {
    // -------------------------------------SUBSYSTEMS--------------------------------------------------
    Follower follower;
    IntakeSubsystem intake;
    TurretSubsystem turret;
    StopperSubsystem stopper;

    // ---------------------------------------POSES-----------------------------------------------------
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(78.1898, 6.7136, 270);
    private final Pose park = poseFactory.of(100, 35, 180);
    // -------------------------------------------------------------------------------------------------
    public Path Park() {
        return Paths.line(start, park).linear(start, park);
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
                        new WaitCommand(8000),
                        //new InstantCommand(()-> follower.follow(path1())),
                        new InstantCommand(()-> stopper.ALLOW()),
                        new WaitCommand(800),
                        new InstantCommand(()-> intake.startIntake()),
                        new WaitCommand(3000),
                        new InstantCommand(()-> stopper.STOP()),
                        new InstantCommand(()-> follower.follow(Park())),
                        new WaitCommand(500),
                        new ParallelCommandGroup(
                                new InstantCommand(()-> stopper.STOP()),
                                new InstantCommand(()-> intake.stopIntake())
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