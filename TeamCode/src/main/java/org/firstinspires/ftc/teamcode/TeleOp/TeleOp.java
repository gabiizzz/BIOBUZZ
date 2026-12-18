package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Commands.FieldCentric;
import org.firstinspires.ftc.teamcode.Commands.RobotCentric;
import org.firstinspires.ftc.teamcode.Subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.StopperSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.TurretSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlowerSubsystem;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(group = "TELEOP", name = "TELEOP")
public class TeleOp extends CommandOpMode{

    //-------------------------------------------drive----------------------------------------------
    DriveSubsystem driveSubsystem;
    RobotCentric robotCentric;
    FieldCentric fieldCentric;
    GamepadEx gmp1;

    //----------------------------------------subsistems--------------------------------------------
    IntakeSubsystem intake;
    StopperSubsystem stopper;
    TurretSubsystem turret;

    FlowerSubsystem flower;
    //----------------------------------------------------------------------------------------------
    private ElapsedTime timer;

    boolean start= false;
    double P=100, F=10;
    String shoot;

    @Override
    public void initialize(){

        flower = new FlowerSubsystem(hardwareMap);
        flower.initPosition();

        turret = new TurretSubsystem(hardwareMap);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);

        driveSubsystem= new DriveSubsystem(hardwareMap);
        gmp1= new GamepadEx(gamepad1);
        robotCentric= new RobotCentric(
                driveSubsystem,
                gmp1::getLeftX,
                gmp1::getLeftY,
                gmp1::getRightX
        );
        //driveSubsystem.setDefaultCommand(robotCentric);
        driveSubsystem.setDefaultCommand(robotCentric);
        driveSubsystem.resetPinpoint();

        intake= new IntakeSubsystem(hardwareMap);
        stopper= new StopperSubsystem(hardwareMap);

        turret.shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turret.shooter2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        turret.shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.shooter2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        turret.shooter2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);


        //-------------------------------------------controls---------------------------------------

        //if fara thread, uncomment
//        gmp1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
//                .whenPressed(new InstantCommand(()-> stopper.ALLOW()))
//                .whenReleased(new InstantCommand(()-> stopper.STOP()));

        gmp1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(new InstantCommand(()-> intake.startIntake()))
                .whenReleased(new InstantCommand(()-> intake.stopIntake()));

        gmp1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whenPressed(new InstantCommand(()-> stopper.ALLOW()))
                .whenReleased(new InstantCommand(()-> stopper.STOP()));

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
        

        driveSubsystem.resetPinpoint();
        driveSubsystem.pinpoint.update();

        telemetry.addData("Status", "INITIALIZED");
        telemetry.update();
    }



    //if shooter continuu, comment
//    Thread t = new Thread(() -> {
//
//        turret.startMotor();
//        stopper.ALLOW();
//        waitCommand(2000);
//        intake.shootingIntake();
//        waitCommand(1250);
//        turret.stopMotor();
//        intake.stopIntake();
//        stopper.STOP();
//    });

    @Override
    public void run(){
        super.run();

        if(!start) {
            start = true;
            schedule(new ParallelCommandGroup(new InstantCommand(()-> stopper.STOP())));
        }

        schedule(
                new InstantCommand(()-> turret.startMotor())
        );


        //if fara thread, uncomment
//        if(gamepad1.leftBumperWasReleased() && !t.isAlive()){
//            t.start();
//        }

//        telemetry.addData("random", "mergi pls, chiar daca nu ai picioare");
//
//        telemetry.addData(" ", " ");
//
//        telemetry.addData("Target Velocity", 1350);
//        telemetry.addData("Current Velocity", turret.shooter.getVelocity());
//        telemetry.addData("Current Velocity", turret.shooter2.getVelocity());
//        telemetry.addData("Velocity Error", turret.getVelocityError());
//
//        telemetry.addData(" ", " ");

        //if fara thread, uncomment
//        if(t.isAlive()){
//            shoot= "mmmm POLEN:3";
//        } else{
//            shoot= "nu:(";
//        }
//        telemetry.addData("Shooting", shoot);
//
//        telemetry.addData("angle: ",driveSubsystem.pinpoint.getHeading(AngleUnit.DEGREES));
//        telemetry.addData("X: ",driveSubsystem.pinpoint.getEncoderX());
//        telemetry.addData("Y: ",driveSubsystem.pinpoint.getEncoderY());
//
//        telemetry.update();
    }
}