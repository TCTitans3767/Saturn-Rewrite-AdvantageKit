package frc.robot.commands.driveModes;

import ControlAnnotations.DriveMode;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.util.DrivetrainPublisher;

@DriveMode
public class TeleopDrive extends Command {

    public TeleopDrive() {
        addRequirements(Robot.drivetrain);
    }

    @Override
    public void initialize() {
        DrivetrainPublisher.setSuppliers(
                () -> Robot.controller.getLeftY(),
                () -> Robot.controller.getLeftX(),
                () -> Robot.controller.getRightX(),
                () -> true
        );
    }

    @Override
    public void end(boolean interrupted) {
        DrivetrainPublisher.stopDrivetrain();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
