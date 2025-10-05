package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.ServoEx;
public class GateSubsystem extends SubsystemBase {
    private final ServoEx gateServo;
    private static final double CLOSED_POS = 0.5;
    private static final double OPEN_POS = 1.0;
    public GateSubsystem(HardwareMap hardwareMap) {
        gateServo = new ServoEx(hardwareMap, "stopper");
    }
    public void feedBall() {
        gateServo.set(OPEN_POS);
    }

    public void holdBall() {
        gateServo.set(CLOSED_POS);
    }
}
