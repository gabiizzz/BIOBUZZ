
package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class TurretSubsystem extends SubsystemBase {

    public DcMotorEx mPolen;

    public TurretSubsystem(HardwareMap hardwareMap) {
        super();

        mPolen = hardwareMap.get(DcMotorEx.class, "FLYWHEELPOLEN");
    }

    public void startPolenMotor() {
        mPolen.setVelocity(4000);
    }

    public double getPolenVelocity() {
        return mPolen.getVelocity();
    }

    public double getVelocityError() {
        return 4000 - mPolen.getVelocity();
    }
}
