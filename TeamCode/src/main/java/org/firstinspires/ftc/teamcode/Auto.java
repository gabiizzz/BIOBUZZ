package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.Subsystems.DriveSubsystem;

@Autonomous
@SuppressWarnings("unused")
public class Auto extends CommandOpMode{
    public ElapsedTime timer;

    DriveSubsystem driveSubsystem;
    boolean hasTimerReset= false;

    @Override
    public void initialize() {
        driveSubsystem= new DriveSubsystem(hardwareMap);

        timer= new ElapsedTime();
        timer.reset();
//        timer.startTime();
//
//        schedule(
//                new InstantCommand(this::drive)
//        );
    }

    public void drive(){
        if(timer.seconds()<1){
            driveSubsystem.driveRobotCentric(0,0.5,0);
        }else{
            driveSubsystem.driveRobotCentric(0, 0, 0);
        }
    }

    @Override
    public void run(){
        super.run();

        if(!hasTimerReset){
            timer.reset();
            hasTimerReset= true;
            timer.startTime();
        }

        schedule(
                new InstantCommand(()-> drive())
        );

        telemetry.addData("timer", timer.seconds());
        telemetry.update();
    }
}