package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.robotControl.RobotControl;

public class SetDriveMode extends Command {
    private final Command driveModeCommand;

    public SetDriveMode(Command driveModeCommand) {
        this.driveModeCommand = driveModeCommand;
    }

    @Override
    public void initialize() {
        RobotControl.setDriveModeCommand(this.driveModeCommand);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
