package first;

import org.wpilib.command2.InstantCommand;
import org.wpilib.command2.RunCommand;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.framework.TimedRobot;

// package frc.robot;
// import edu.wpi.first.wpilibj.TimedRobot;
// import edu.wpi.first.wpilibj2.command.CommandXboxController;
// import edu.wpi.first.wpilibj2.command.RunCommand;
// import edu.wpi.first.wpilibj2.command.InstantCommand;
// import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;

public class CIM_MotorExample extends TimedRobot {
    // private final PWMSparkMax m_motor = new PWMSparkMax(0);
    private final CommandXboxController driverController = new CommandXboxController(0);
    private final CommandXboxController operatorController = new CommandXboxController(1);

    public CIM_MotorExample() {
        // @Override public void robotInit() { ... }
        operatorController.b()
            .whileTrue(new RunCommand(() -> {
                // m_motor.set(0.5);
            }))
            .onFalse(new InstantCommand(() -> {
                // m_motor.set(0.0);
            }));
    }
}
