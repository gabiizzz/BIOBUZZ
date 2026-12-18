package org.firstinspires.ftc.teamcode.teste;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@TeleOp
public class pinpoin extends CommandOpMode{

    public GoBildaPinpointDriver pinpoint;

    @Override
    public void initialize() {
        pinpoint= hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
        //pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        // pinpoint.setOffsets(0, 0, DistanceUnit.INCH);

        pinpoint.resetPosAndIMU();
        pinpoint.recalibrateIMU();
    }

    @Override
    public void run(){
        super.run();

        pinpoint.update();

        telemetry.addData("angle: ", pinpoint.getHeading(AngleUnit.DEGREES));
        telemetry.addData("X: ", pinpoint.getEncoderX());
        telemetry.addData("Y: ", pinpoint.getEncoderY());
        telemetry.addData("Device ID", pinpoint.getDeviceID());
        telemetry.addData("Version", pinpoint.getDeviceVersion());
        telemetry.addData("Status", pinpoint.getDeviceStatus());
        telemetry.addData("Loop Time", pinpoint.getLoopTime());
        telemetry.update();
    }
}
