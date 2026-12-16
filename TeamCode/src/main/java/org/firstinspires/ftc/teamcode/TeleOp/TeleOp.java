package org.firstinspires.ftc.teamcode.TeleOp;

import static android.os.Build.VERSION_CODES.P;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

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
    GamepadEx gmp1;

    //----------------------------------------subsistems--------------------------------------------
    IntakeSubsystem intake;
    StopperSubsystem stopper;
    TurretSubsystem turret;
//    FlowerSubsystem flower;
    //----------------------------------------------------------------------------------------------
    private ElapsedTime timer;

    boolean start= false, shooting=false;

    double angle;
    double P=100, F=10;

    @Override
    public void initialize(){

//        flower = new FlowerSubsystem(hardwareMap);
//        flower.initPosition();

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

        driveSubsystem.setDefaultCommand(robotCentric);
        intake= new IntakeSubsystem(hardwareMap);
        stopper= new StopperSubsystem(hardwareMap);

        turret.shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turret.shooter2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        turret.shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.shooter2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        timer= new ElapsedTime();

        //-------------------------------------------controls---------------------------------------

//        gmp1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
//                .whenPressed(new ParallelCommandGroup(
//                        new InstantCommand(()-> stopper.ALLOW()),
//                        new InstantCommand(()-> shooting= true)
//                ))
//                .whenReleased(new ParallelCommandGroup(
//                        new InstantCommand(()-> stopper.STOP()),
//                        new InstantCommand(()-> shooting= false)
//                ));

        gmp1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(new ParallelCommandGroup(
                        new InstantCommand(()-> intake.startIntake())/*,
                        new InstantCommand(()-> intake.setIntakePos(angle))*/
                ))
                .whenReleased(new ParallelCommandGroup(
                        new InstantCommand(()-> intake.stopIntake())/*,
                        new InstantCommand(()-> intake.setIntakePos(Constante.PUSH))*/
                ));

       // gmp1.getGamepadButton(GamepadKeys.Button.PS).whenPressed(
               // new SequentialCommandGroup(
                        //new InstantCommand(() -> driveSubsystem.resetPinpoint()),
                     //   new WaitCommand(100),
                        //new InstantCommand(() -> driveSubsystem.pinpoint.resetPosAndIMU())
               // )
       // );

//        gmp1.getGamepadButton(GamepadKeys.Button.CIRCLE)
//                .toggleWhenPressed(
//                        new InstantCommand(() -> flower.openFlower()),
//                        new InstantCommand(() -> flower.closeFlower())
//                );

        //driveSubsystem.pinpoint.resetPosAndIMU();

        telemetry.addData("Status", "INITIALIZED");
        telemetry.update();
    }

    public void waitCommand(double millis){
        timer.reset();
        while(timer.milliseconds() < millis);
        timer.reset();
    }

    Thread t = new Thread(() -> {

        turret.startMotor();
        stopper.ALLOW();
        waitCommand(2000);
//        Thread.sleep(2000);
        intake.shootingIntake();
        waitCommand(1250);
        turret.stopMotor();
        intake.stopIntake();
        stopper.STOP();
    });

    @Override
    public void run(){
        super.run();
        if(!start) {
            start = true;
            schedule(new ParallelCommandGroup(
//                    new InstantCommand(() -> intake.setIntakePos(Constante.PUSH)),
                    new InstantCommand(() -> stopper.STOP())
//                    new InstantCommand(() -> turret.startMotor())
            ));

        }

        /*if(shooting){
            angle= Constante.PUSH;
        } else{
            angle= Constante.TAKE;
        }*/

        if(gamepad1.leftBumperWasReleased() && !t.isAlive()){
            t.start();
        }

        telemetry.addData("random", "mergi pls, chiar daca nu ai picioare");

        telemetry.addData(" ", " ");

        telemetry.addData("Target Velocity", 1400);
        telemetry.addData("Current Velocity", turret.shooter.getVelocity());
        telemetry.addData("Velocity Error", turret.getVelocityError());

        telemetry.addData(" ", " ");

        telemetry.addData("thread(shoot)", t.isAlive());

//        telemetry.addData("Target Velocity", 4000);
//        telemetry.addData("Current Velocity", turret.getPolenVelocity());
//        telemetry.addData("Velocity Error", turret.getVelocityError());

        telemetry.update();
    }
}
