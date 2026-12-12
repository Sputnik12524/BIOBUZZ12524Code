package org.firstinspires.ftc.teamcode.command.commands;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

import java.util.Set;

public class IntakeCommand implements Command {
    private final Set<Subsystem> requirements;
    private final Intake.STATES state;
    Intake in;
    Transfer tr;

    public IntakeCommand(Robot robot, Intake.STATES state) {
        this.in = robot.in;
        this.tr = robot.tr;
        this.state = state;
        requirements = Set.of(in, tr);

    }

    public void initialize() {
        in.setState(state);
        if (state == Intake.STATES.IN)
            tr.setState(Transfer.STATES.IN);
        else if (state == Intake.STATES.OUT)
            tr.setState(Transfer.STATES.OUT);
    }

    public void end(boolean interrupted) {
        in.stop();
        tr.stop();
    }

    public Set<Subsystem> getRequirements() {
        return requirements;
    }
}