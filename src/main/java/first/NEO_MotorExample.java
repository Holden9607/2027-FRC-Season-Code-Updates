package first;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import org.wpilib.command2.InstantCommand;
import org.wpilib.command2.RunCommand;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.framework.TimedRobot;
import org.wpilib.hardware.bus.CANPort;

// package frc.robot;
// import edu.wpi.first.wpilibj.TimedRobot;
// import edu.wpi.first.wpilibj2.command.CommandXboxController;
// import edu.wpi.first.wpilibj2.command.RunCommand;
// import edu.wpi.first.wpilibj2.command.InstantCommand;

public class NEO_MotorExample extends TimedRobot {
    // private final SparkMax m_motor = new SparkMax(1, MotorType.kBrushless);
    private final SparkMax m_motor = new SparkMax(CANPort.CAN_S0, 1, MotorType.kBrushless);
    private final CommandXboxController driverController = new CommandXboxController(0);
    private final CommandXboxController operatorController = new CommandXboxController(1);

    public NEO_MotorExample() {
        // @Override public void robotInit() { ... }
        operatorController.b()
            .whileTrue(new RunCommand(() -> {
                // m_motor.set(0.5);
                // m_motor.setSetpoint(0.5);
                m_motor.getClosedLoopController().setSetpoint(0.5, SparkMax.ControlType.kDutyCycle);
            }))
            .onFalse(new InstantCommand(() -> {
                // m_motor.set(0.0);
                // m_motor.setSetpoint(0.0);
                m_motor.getClosedLoopController().setSetpoint(0.0, SparkMax.ControlType.kDutyCycle);
            }));
    }
}