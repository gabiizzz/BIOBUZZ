//package org.firstinspires.ftc.teamcode.teste;
//
//import com.pedropathing.follower.Follower;
//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.pedropathing.drivetrain.DrivePowers;
//import com.pedropathing.follower.ManualDrive;
//
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//
//@TeleOp(name = "teleop nou pedro 3")
//@Disabled
//public class teleop_idk extends OpMode {
//
//    private Follower follower;
//
//    @Override
//    public void init() {
//        follower = Constants.create(hardwareMap);
//    }
//
//    @Override
//    public void loop() {
//        DrivePowers powers = ManualDrive.fieldCentric(
//                -gamepad1.left_stick_y,
//                -gamepad1.left_stick_x,
//                gamepad1.right_stick_x,
//                follower.pose().heading()
//        );
//
//        ManualDrive.driveOrHold(follower, powers);
//        follower.update();
//    }
//}