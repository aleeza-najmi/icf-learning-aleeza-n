package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.utils.MathUtil;
import org.firstinspires.ftc.teamcode.utils.ShooterSpeedLookup;

import java.util.ArrayList;
import java.util.List;

public class ShooterSubsystem extends SubsystemBase {
    private MotorEx shooterMotor1;
    private MotorEx shooterMotor2;
    private double desiredSpeed;
    /**
     * Creates a new ShooterSubsystem.
     */
    public ShooterSubsystem(HardwareMap hardwareMap) {
        desiredSpeed = 0.0;

        shooterMotor1 = new MotorEx(hardwareMap, "shooter1");
        shooterMotor2 = new MotorEx(hardwareMap, "shooter2");

        shooterMotor1.setVelocity(desiredSpeed);
        shooterMotor2.setVelocity(desiredSpeed);

        shooterMotor1.setRunMode(Motor.RunMode.VelocityControl);
        shooterMotor2.setRunMode(Motor.RunMode.VelocityControl);

        shooterMotor1.setVeloCoefficients(0.01, 0.0, 0.0);
        shooterMotor2.setVeloCoefficients(0.01, 0.0, 0.0);

        shooterMotor1.setInverted(true);
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }

    public void setDesiredSpeed(double speed) {
        shooterMotor1.setVelocity(speed);
        shooterMotor2.setVelocity(speed);
    }

    public void setDesiredSpeeds(double speed1, double speed2) {
        shooterMotor1.setVelocity(speed1);
        shooterMotor2.setVelocity(speed2);
    }

    public void setDesiredSpeedFromLookup(double distance) {
        List<Double> speeds = ShooterSpeedLookup.getShooterSpeeds(distance);
        shooterMotor1.setVelocity(speeds.get(0));
        shooterMotor2.setVelocity(speeds.get(1));
    }

    public double getDesiredSpeed() { return desiredSpeed; }

    public double getShooterSpeed() {
        return (shooterMotor1.getVelocity() + shooterMotor2.getVelocity())/2;
    }

    public boolean isShooterAtSpeed() {
        return MathUtil.withinTolerance(MathUtil.average(new double[]{shooterMotor1.getVelocity(),
                shooterMotor2.getVelocity()}), desiredSpeed, 20.0);

    }
}