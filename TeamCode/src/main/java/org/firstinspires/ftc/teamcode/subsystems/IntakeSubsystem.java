package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.ServoEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class IntakeSubsystem extends SubsystemBase {
    private final MotorEx intakeMotor;
    private final ServoEx stopperServo;
    /**
     * Creates a new IntakeSubsystem.
     */
    public IntakeSubsystem(HardwareMap hardwareMap) {
        intakeMotor = new MotorEx(hardwareMap, "intake");
        stopperServo = new ServoEx(hardwareMap, "stopper");
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }

    public void setDutyCycle(double dc) {
        intakeMotor.set(dc);
    }

    public void stopMotor() {
        intakeMotor.stopMotor();
    }

    public void unlockTransfer() {
        stopperServo.set(1.0);
    }

    public void lockTransfer() {
        stopperServo.set(0.5);
    }
}