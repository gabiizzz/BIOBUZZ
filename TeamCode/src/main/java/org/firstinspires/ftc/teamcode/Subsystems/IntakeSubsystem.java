package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class IntakeSubsystem extends SubsystemBase{

    public Motor mIntake, transfer;
    public ServoEx intakeLeft;

    public IntakeSubsystem(HardwareMap hardwareMap){
        super();

        mIntake= new Motor(hardwareMap, "INTAKE");
        mIntake.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        mIntake.setInverted(true);

        transfer = new Motor(hardwareMap, "TRANSFER");//transfer
        transfer.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        transfer.setInverted(false); //when true schimbat ca sa nu intra bile in trasfer(backwards)

        intakeLeft= new ServoEx(hardwareMap, "INTLEFT");
        intakeLeft.set(Constante.intakeSUS);
    }

    public void startIntake(){
        mIntake.set(1);
        transfer.set(0.5);
        intakeLeft.set(Constante.intakeLASATJOS);
    }
    public void shootingIntake(){
        mIntake.set(1);
        transfer.set(0.6);
        intakeLeft.set(Constante.intakeSUS);
    }

    public void stopIntake(){
        mIntake.set(0);
        transfer.set(0);
        intakeLeft.set(Constante.intakeSUS);
    }
    public void spitIntake(){
        mIntake.set(-1);
        transfer.set(0);
        intakeLeft.set(Constante.intakeSUS);
    }

}
