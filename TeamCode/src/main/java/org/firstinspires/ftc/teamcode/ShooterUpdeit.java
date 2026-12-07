package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Shooterupdeit")
public class ShooterUpdeit extends OpMode {
    DcMotorEx shooter;
    public double rpm = 1000;
    @Override
    public void init() {
        shooter=hardwareMap.get(DcMotorEx.class, "FLYWHEELPOLEN");
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        telemetry.addLine("initialized");
        telemetry.update();
    }
    @Override
    public void loop() {
        if (gamepad1.dpadUpWasReleased()) {
            rpm+=10;
        }
        if (gamepad1.dpadDownWasReleased()) {
            rpm-=10;
        }
        shooter.setVelocity(rpm);

        telemetry.addData("RPM", rpm);
        telemetry.addData("Encoder Velocity", shooter.getVelocity());
        telemetry.update();
    }
}