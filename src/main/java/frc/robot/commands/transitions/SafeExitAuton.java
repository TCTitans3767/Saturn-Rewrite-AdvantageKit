package frc.robot.commands.transitions;

import ControlAnnotations.Transition;
import edu.wpi.first.wpilibj.RobotState;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SelectCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.SetMode;
import frc.robot.utils.RobotStates;

import java.util.Map;

@Transition
public class SafeExitAuton extends SequentialCommandGroup {

    // Enum representing possible end conditions for autonomous mode.
    // because there is no game or end condition to look for, there is nothing to actually put here.
    // Example of condition: MANIPULATOR_ABOVE_REEF, ROBOT_STUCK, etc.
    private enum AutonEndCondition {
        NO_PROBLEMS,
    }

    private class noProblemsSolution extends SequentialCommandGroup {
        public noProblemsSolution() {
            addCommands(
                new SetMode(RobotStates.transitState)
            );
        }
    }

    public SafeExitAuton() {
        Map<AutonEndCondition, Command> solutions = Map.of(
            AutonEndCondition.NO_PROBLEMS, new noProblemsSolution()
        );

        addCommands(
                new SelectCommand<AutonEndCondition>(solutions, SafeExitAuton::evaluateAutonEndConditions)
        );
    }

    private static AutonEndCondition evaluateAutonEndConditions() {
        // Currently, there are no conditions to evaluate.
        return AutonEndCondition.NO_PROBLEMS;
    }

    @Override
    public boolean runsWhenDisabled() {
        return true;
    }
}
