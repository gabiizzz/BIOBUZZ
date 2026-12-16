
package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class TurretSubsystem extends SubsystemBase {

    public DcMotorEx shooter, shooter2;

    public TurretSubsystem(HardwareMap hardwareMap) {
        super();

        shooter=hardwareMap.get(DcMotorEx.class, "SHOOTRIGHT");
        shooter2=hardwareMap.get(DcMotorEx.class, "SHOOTLEFT");

        shooter.setDirection(DcMotor.Direction.FORWARD);
        shooter2.setDirection(DcMotor.Direction.REVERSE);
    }

    public void startMotor() {
        shooter.setVelocity(1400);
        shooter2.setVelocity(1400);
    }

    public void stopMotor(){
        shooter.setVelocity(0);
        shooter2.setVelocity(0);
    }

    public double getPolenVelocity(){
        return shooter.getVelocity();
    }

    public double getVelocityError() {
        return 1400 - shooter.getVelocity();
    }
}
