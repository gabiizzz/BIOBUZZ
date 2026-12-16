package org.firstinspires.ftc.teamcode.teste;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(group = "TESTE", name = "Shooterupdeit")
public class ShooterUpdeit extends OpMode {
    DcMotorEx shooter;
    DcMotorEx shooter2;
    DcMotorEx transfer;
    public double rpm = 1000;
    @Override
    public void init() {
        shooter=hardwareMap.get(DcMotorEx.class, "SHOOTRIGHT");
        shooter2=hardwareMap.get(DcMotorEx.class, "SHOOTLEFT");
        transfer=hardwareMap.get(DcMotorEx.class, "TRANSFER");

        shooter.setDirection(DcMotor.Direction.FORWARD);
        shooter2.setDirection(DcMotor.Direction.REVERSE);
        transfer.setDirection(DcMotor.Direction.FORWARD);

        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooter2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        telemetry.addLine("initialized");
        telemetry.update();
    }
    @Override
    public void loop() {
        if (gamepad1.dpadUpWasReleased()) {
            rpm+=100;
        }
        if (gamepad1.dpadDownWasReleased()) {
            rpm-=100;
        }

        if (gamepad1.rightBumperWasPressed()) {
            shooter.setVelocity(rpm);
            shooter2.setVelocity(rpm);
            transfer.setPower(1);

        }
        if (gamepad1.leftBumperWasPressed()) {
            shooter.setVelocity(0);
            shooter2.setVelocity(0);
            transfer.setPower(0);
        }

        telemetry.addData("RPM", rpm);
        telemetry.addData("Encoder Velocity", shooter.getVelocity());
        telemetry.update();
    }
}