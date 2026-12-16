
package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class TurretSubsystem extends SubsystemBase {

    public DcMotorEx shooter, shooter2;
    public Servo adjust;
    public double adjustPosition = 0.30;

    public TurretSubsystem(HardwareMap hardwareMap) {
        super();

        shooter=hardwareMap.get(DcMotorEx.class, "SHOOTRIGHT");
        shooter2=hardwareMap.get(DcMotorEx.class, "SHOOTLEFT");
        adjust=hardwareMap.get(Servo.class, "ADJUST");

        shooter.setDirection(DcMotor.Direction.FORWARD);
        shooter2.setDirection(DcMotor.Direction.REVERSE);
        adjust.setPosition(adjustPosition);
    }

    public void startMotor() {
        shooter.setVelocity(1350);
        shooter2.setVelocity(1350);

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
