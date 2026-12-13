package org.firstinspires.ftc.teamcode.command.commands;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;
import java.util.Set;

public class TransferCommand implements Command {
    Transfer tr;
    Intake in;
    Transfer.STATES state;
    Set<Subsystem> requirements;

    public TransferCommand(Robot robot, Transfer.STATES state) {
        this.tr = robot.tr;
        this.state = state;
        this.in = robot.in;
        requirements = Set.of(tr);
    }

    @Override
    public void initialize() {
        tr.setState(state);
        if (state == Transfer.STATES.SHOOT) {
            in.setState(Intake.STATES.IN);
        }
    }

    @Override
    public void end(boolean interrupted) {
        in.stop();
        tr.stop();
    }

    @Override
    public Set<Subsystem> getRequirements() {
        return requirements;
    }
}
