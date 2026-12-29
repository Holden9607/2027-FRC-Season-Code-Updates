package first;

import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.framework.TimedRobot;

// package frc.robot;
// import edu.wpi.first.wpilibj.TimedRobot;
// import edu.wpi.first.wpilibj2.command.CommandXboxController;

public class ControllersExample extends TimedRobot {
    private final CommandXboxController driverController = new CommandXboxController(0);
    private final CommandXboxController operatorController = new CommandXboxController(1);

    public ControllersExample() {
        // @Override public void robotInit() { }
    }
}
