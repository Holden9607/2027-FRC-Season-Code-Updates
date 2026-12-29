package first;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.command2.InstantCommand;
import org.wpilib.command2.RunCommand;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.framework.TimedRobot;

// package frc.robot;
// import edu.wpi.first.wpilibj.TimedRobot;
// import edu.wpi.first.wpilibj2.command.CommandXboxController;
// import edu.wpi.first.wpilibj2.command.RunCommand;
// import edu.wpi.first.wpilibj2.command.InstantCommand;

public class Kraken_MotorExample extends TimedRobot {
    private final TalonFX m_motor = new TalonFX(1, "DINO");
    private final CommandXboxController driverController = new CommandXboxController(0);
    private final CommandXboxController operatorController = new CommandXboxController(1);

    public Kraken_MotorExample() {
        // @Override public void robotInit() { ... }
        operatorController.b()
            .whileTrue(new RunCommand(() -> {
                m_motor.setControl(new DutyCycleOut(0.5));
            }))
            .onFalse(new InstantCommand(() -> {
                m_motor.setControl(new DutyCycleOut(0.0));
            }));
    }
}
