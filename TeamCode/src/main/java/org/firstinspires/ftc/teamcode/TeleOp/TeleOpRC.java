package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Commands.FieldCentric;
import org.firstinspires.ftc.teamcode.Commands.RobotCentric;
import org.firstinspires.ftc.teamcode.Subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlowerSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.StopperSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.TurretSubsystem;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(group = "TELEOP", name = "ROBOT_CENTRIC")
public class TeleOpRC extends CommandOpMode{

    //-------------------------------------------drive----------------------------------------------
    DriveSubsystem driveSubsystem;
    RobotCentric robotCentric;
    GamepadEx gmp1;

    //----------------------------------------subsistems--------------------------------------------
    IntakeSubsystem intake;
    StopperSubsystem stopper;
    TurretSubsystem turret;

    FlowerSubsystem flower;
    //----------------------------------------------------------------------------------------------

    boolean start= false;
    double P=100, F=10;
    String shoot;

    @Override
    public void initialize(){

        turret = new TurretSubsystem(hardwareMap);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);

        driveSubsystem= new DriveSubsystem(hardwareMap);
        gmp1= new GamepadEx(gamepad1);
//        robotCentric= new RobotCentric(
//                driveSubsystem,
//                gmp1::getLeftX,
//                gmp1::getLeftY,
//                gmp1::getRightX
//        );
        robotCentric = new RobotCentric(
                driveSubsystem,
                gmp1::getLeftX,
                gmp1::getLeftY,
                gmp1::getRightX
        );
        driveSubsystem.pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, 80, 80, AngleUnit.RADIANS, 0));

        //driveSubsystem.setDefaultCommand(robotCentric);
        driveSubsystem.setDefaultCommand(robotCentric);
        driveSubsystem.resetPinpoint();

        intake= new IntakeSubsystem(hardwareMap);
        stopper= new StopperSubsystem(hardwareMap);
        flower= new FlowerSubsystem(hardwareMap);

        turret.shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turret.shooter2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        turret.shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.shooter2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        turret.shooter2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        //-------------------------------------------controls---------------------------------------

        gmp1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(new InstantCommand(()-> intake.startIntake()))
                .whenReleased(new InstantCommand(()-> intake.stopIntake()));

        gmp1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whenPressed(new InstantCommand(()-> stopper.ALLOW()))
                .whenReleased(new InstantCommand(()-> stopper.STOP()));

        gmp1.getGamepadButton(GamepadKeys.Button.TRIANGLE)
                .whenPressed(new InstantCommand(()-> intake.spitIntake()))
                .whenReleased(new InstantCommand(()-> intake.stopIntake()));

        gmp1.getGamepadButton(GamepadKeys.Button.PS)
                .whenPressed(
                        new SequentialCommandGroup(
                                new InstantCommand(() -> driveSubsystem.resetPinpoint()),
                                new WaitCommand(100),
                                new InstantCommand(() -> driveSubsystem.pinpoint.resetPosAndIMU())
                        )
                );
        gmp1.getGamepadButton(GamepadKeys.Button.CIRCLE)
                .toggleWhenPressed(
                        new InstantCommand(() -> flower.openFlower()),
                        new InstantCommand(() -> flower.closeFlower())
                );


        driveSubsystem.pinpoint.resetPosAndIMU();

        telemetry.addData("Status", "INITIALIZED");
        telemetry.update();
    }

    @Override
    public void run(){
        super.run();

        if(!start) {
            start = true;
            schedule(new ParallelCommandGroup(new InstantCommand(()-> stopper.STOP())));
        }

        driveSubsystem.pinpoint.update();

        schedule(
                new InstantCommand(()-> turret.startMotor())
        );

        telemetry.addData("PINPOINT HEADING:", driveSubsystem.pinpoint.getHeading(AngleUnit.DEGREES));
        telemetry.update();
    }
}