package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.RunCommand;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.GateSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;

@TeleOp(name = "USE_THIS_TELEOP")
public class MainCommandOpMode extends CommandOpMode {
    //Initialize subsystems here
    private DriveSubsystem m_drive;
    private IntakeSubsystem m_intake;
    private GateSubsystem m_gate;


    //Initialize gamepads here
    private GamepadEx m_driver;
    private GamepadEx m_operator;

    //Initialize triggers here
    @SuppressWarnings({"UnusedDeclaration", "FieldCanBeLocal"})
    private Button
            m_intakeButton,
            m_outtakeButton,
            m_shootButton;

    @Override
    public void initialize() {
        m_driver = new GamepadEx(gamepad1);
        m_operator = new GamepadEx(gamepad2);

        m_drive = new DriveSubsystem(hardwareMap);
        m_intake = new IntakeSubsystem(hardwareMap);
        m_gate = new GateSubsystem(hardwareMap);

        register(m_drive, m_intake, m_gate);
        m_drive.setDefaultCommand(new RunCommand(() -> m_drive.drive(gamepad1, true), m_drive));
        m_intake.setDefaultCommand(new InstantCommand(m_intake::stopMotor, m_intake));
        configureButtonBindings();
    }

    /*

                          _=====_                               _=====-
                         / _____ \                             / _____ \
                       +.-'_____'-.---------------------------.-'_____'-.+
                      /   |     |  '.        S O N Y        .'  |  _  |   \
                     / ___| /|\ |___ \                     / ___| /△\ |___ \
                    / |      |      | ;  __           _   ; |           _ | ;
                    | | <---   ---> | | |__|         |_:> | ||□|       (○)| |
                    | |___   |   ___| ;SELECT       START ; |___       ___| ;
                    |\    | \|/ |    /  _     ___      _   \    | (X) |    /|
                    | \   |_____|  .','" "', |___|  ,'" "', '.  |_____|  .' |
                    |  '-.______.-' /       \ANALOG/       \  '-._____.-'   |
                    |               |  LS   |------|  RS   |                |
                    |              /\       /      \       /\               |
                    |             /  '.___.'        '.___.'  \              |
                    |            /                            \             |
                     \          /                              \           /
                      \________/                                \_________/
     */
    /**
     Controller Bindings (Driver/Gamepad1)
     <br>- LB:
     <br>- RB:
     <br>- LT:
     <br>- RT:
     <br>- X:
     <br>- ○:
     <br>- △:
     <br>- □:
     <br>- 🡡:
     <br>- 🡢
     <br>- 🡠:
     <br>- 🡣:
     <br>- LS: Translation (Robot-centric)
     <br>- RS: Rotation (Robot-centric)

     */
    public void configureButtonBindings() {
        m_intakeButton = new GamepadButton(m_driver, GamepadKeys.Button.RIGHT_BUMPER)
                .whileHeld(new InstantCommand(()-> m_intake.setDutyCycle(1.0)));

        m_outtakeButton = new GamepadButton(m_driver, GamepadKeys.Button.LEFT_BUMPER)
                .whileHeld(new InstantCommand(()-> m_intake.setDutyCycle(-1.0)));

        new GamepadButton(m_driver, GamepadKeys.Button.A)
                .whenPressed(new InstantCommand(() -> m_gate.feedBall()))
                .whenReleased(new InstantCommand(() -> m_gate.holdBall()));
    }
}
