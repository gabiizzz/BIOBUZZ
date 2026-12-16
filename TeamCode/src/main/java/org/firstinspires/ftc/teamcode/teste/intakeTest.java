package org.firstinspires.ftc.teamcode.teste;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

@TeleOp(group = "TESTE", name = "intake test")
public class intakeTest extends OpMode{

    IntakeSubsystem intake;

    double pos=0;

    @Override
    public void init() {
        intake= new IntakeSubsystem(hardwareMap);
    }

    @Override
    public void loop() {
        if(gamepad1.circle) intake.mIntake.set(1);
        else intake.mIntake.set(0);

        if(gamepad1.square) intake.transfer.set(1);
        else intake.transfer.set(0);

        if(gamepad1.dpadUpWasReleased())
            pos+=0.01;
        if(gamepad1.dpadDownWasReleased())
            pos-=0.01;

        intake.intakeLeft.set(pos);

        telemetry.addData("pos", pos);
        telemetry.addData("Left servoPos", intake.intakeLeft.get());
        telemetry.update();
    }
}
