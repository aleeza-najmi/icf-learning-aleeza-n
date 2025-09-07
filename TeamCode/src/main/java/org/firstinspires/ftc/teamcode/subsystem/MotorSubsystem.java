package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;

public class MotorSubsystem extends SubsystemBase {
    private final Motor m_motor;
    /**
     * Creates a new ExampleSubsystem.
     */
    public MotorSubsystem(HardwareMap hardwareMap) {
        m_motor = new Motor(hardwareMap, "motor");
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }

    public void setSpeed(double speed) {
        m_motor.set(speed);
    }
}
