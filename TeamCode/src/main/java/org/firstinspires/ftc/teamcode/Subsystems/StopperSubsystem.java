package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class StopperSubsystem extends SubsystemBase{

    public ServoEx stpPolen;

    public StopperSubsystem(HardwareMap hardwareMap){
        super();

        stpPolen= new ServoEx(hardwareMap, "STOPPERPOLEN");
        stpPolen.setInverted(true);
    }

    public void STOP(){
        stpPolen.set(Constante.polenSTOP);
    }

    public void ALLOW(){
        stpPolen.set(Constante.polenALLOW);
    }
}
