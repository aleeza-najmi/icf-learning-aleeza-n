package org.firstinspires.ftc.teamcode.opModes;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.RunCommand;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
//import com.seattlesolvers.solverslib.gamepad;
import org.firstinspires.ftc.teamcode.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.subsystem.MotorSubsystem;

@TeleOp
public class exampleOpMode extends CommandOpMode {
    private MotorSubsystem m_motorSubsystem;
    private IntakeCommand m_intakeCommand;
    private Gamepad m_driver;
    private Button m_intakeButton;
    private Button m_outtakeButton;
    @Override
    public void initialize() {
        m_motorSubsystem = new MotorSubsystem(hardwareMap);
        m_intakeCommand = new IntakeCommand(m_motorSubsystem);
        m_driver = new Gamepad(gamepad1);
        
        m_intakeButton = (new GamepadButton(m_driver,
                GamepadKeys.Button.RIGHT_BUMPER)).whileHeld(m_intakeCommand);

        m_outtakeButton = (new GamepadButton(m_driver,
                GamepadKeys.Button.LEFT_BUMPER)).whileHeld(new InstantCommand(
                () -> {m_motorSubsystem.setSpeed(-1);
                    }, m_motorSubsystem
        ));

        register(m_motorSubsystem);
        m_motorSubsystem.setDefaultCommand(new RunCommand(
                () -> {
                    m_motorSubsystem.setSpeed(0.0);
                }, m_motorSubsystem
        ));


    }
}
