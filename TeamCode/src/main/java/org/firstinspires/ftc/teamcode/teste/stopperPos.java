package org.firstinspires.ftc.teamcode.teste;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Constante;
import org.firstinspires.ftc.teamcode.Subsystems.StopperSubsystem;

@TeleOp(name = "STOPPERTEST")
@Disabled
public class stopperPos extends OpMode{
    StopperSubsystem stopper;
    double pos=0;
    //STOPPERPOLEN=0.54 STOP 0.42 ALLOW

    @Override
    public void init() {
        stopper= new StopperSubsystem(hardwareMap);

        telemetry.addData("Status:", "Initialized:D");
        telemetry.update();
    }

    @Override
    public void loop() {
        if(gamepad1.dpadUpWasReleased()) pos+=0.01;
        if(gamepad1.dpadDownWasReleased()) pos-=0.01;

//        stoppers.stpPolen.set(pos);
//        stoppers.stpNectar.set(pos);

        if(gamepad1.rightBumperWasPressed()) stopper.stpPolen.set(Constante.polenSTOP);
        if(gamepad1.rightBumperWasReleased()) stopper.stpPolen.set(Constante.polenALLOW);

        telemetry.addData("stopper Polen", stopper.stpPolen.get());
        telemetry.addData("position val", pos);
        telemetry.update();
    }
}
