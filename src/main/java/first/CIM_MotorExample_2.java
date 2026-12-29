package first;

import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import org.wpilib.command2.InstantCommand;
import org.wpilib.command2.RunCommand;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.framework.TimedRobot;

public class Robot extends TimedRobot {
    private final PWMSparkMax m_motor = new PWMSparkMax(0);
    private final CommandXboxController driverController = new CommandXboxController(0);
    private final CommandXboxController operatorController = new CommandXboxController(1);

    public Robot() {
        operatorController.b()
            .whileTrue(new RunCommand(() -> {
                m_motor.set(0.5);
            }))
            .onFalse(new InstantCommand(() -> {
                m_motor.set(0.0);
            }));
    }
}
