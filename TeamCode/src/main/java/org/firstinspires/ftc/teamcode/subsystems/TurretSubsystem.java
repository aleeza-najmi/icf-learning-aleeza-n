package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.ServoEx;

public class TurretSubsystem extends SubsystemBase {
    private final ServoEx turretServo1;
    private final ServoEx turretServo2;
    private boolean updateTurretPeriodically;
    /**
     * Creates a new ExampleSubsystem.
     */
    public TurretSubsystem(HardwareMap hardwareMap) {
        turretServo1 = new ServoEx(hardwareMap, "turret1");
        turretServo2 = new ServoEx(hardwareMap, "turret2");
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
        if (updateTurretPeriodically) {
            setTurretAngleFromRobotState(DriveSubsystem.getFollowerPose());
        }
    }

    private void setServosPosition(double pos) {
        turretServo1.set(pos);
        turretServo2.set(pos);
    }

    public void setTurretAngle(double degrees) {
        // degrees * GEAR_RATIO / TICK_PER_DEGREE
        double degreesToPosConverted = degrees * (1.0/4.0) /(360.0*5.0);
        setServosPosition(degreesToPosConverted);
    }

    public void setTurretAngleFromRobotState(Pose robotState) {
        // degrees * GEAR_RATIO / TICK_PER_DEGREE
        double degreesToPosConverted = robotState.getHeading() * (1.0/4.0) / (360.0*5.0);
        setServosPosition(degreesToPosConverted);
    }
}