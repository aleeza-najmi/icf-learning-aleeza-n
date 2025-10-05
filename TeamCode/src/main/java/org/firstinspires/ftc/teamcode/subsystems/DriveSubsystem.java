package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

public class DriveSubsystem extends SubsystemBase {
    static Follower follower;

    

    public DriveSubsystem(HardwareMap hMap) {

        follower = Constants.createFollower(hMap);
        
    }

    @Override
    public void periodic() {

    }
    
    public void drive(Gamepad gamepad, boolean isRobotCentric) {
        follower.setTeleOpDrive(-gamepad.left_stick_y, -gamepad.left_stick_x, -gamepad.right_stick_x, isRobotCentric);
        follower.update();
    }

    public static Pose getFollowerPose() {
        return follower.getPose();
    }

    public double getFollowerHeading() {
        return follower.getPose().getHeading();
    }

}
