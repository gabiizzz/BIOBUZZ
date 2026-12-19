package org.firstinspires.ftc.teamcode.Subsystems;

import static org.firstinspires.ftc.teamcode.Subsystems.Constante.downFlower;
import static org.firstinspires.ftc.teamcode.Subsystems.Constante.upflower;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerSubsystem extends SubsystemBase {

    private ServoEx flower;

    public FlowerSubsystem(HardwareMap hardwareMap) {
        super();

        flower = new ServoEx(hardwareMap, "FLOWER");
        flower.setInverted(true);

    }

    public void setPosForFlower(double pos) {
        flower.set(pos);
    }

    public void initPosition() {
        flower.set(upflower);
    }

    public void openFlower() {
        flower.set(downFlower);
    }

    public void closeFlower() {
        flower.set(upflower);
    }
}
