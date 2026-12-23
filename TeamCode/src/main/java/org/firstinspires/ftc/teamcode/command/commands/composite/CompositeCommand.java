package org.firstinspires.ftc.teamcode.command.commands.composite;

import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class CompositeCommand implements Command {
    Set<Subsystem> requirements = new HashSet<>();
    List<Command> commandsList;

    protected CompositeCommand(Command... commands) {
        commandsList = Arrays.asList(commands);
        for (Command command : commandsList) {
            requirements.addAll(command.getRequirements());
        }
    }

    @Override
    public Set<Subsystem> getRequirements() {
        return requirements;
    }
}
