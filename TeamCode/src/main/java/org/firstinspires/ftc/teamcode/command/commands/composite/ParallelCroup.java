package org.firstinspires.ftc.teamcode.command.commands.composite;

import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.HashSet;
import java.util.Set;

public class ParallelCroup extends CompositeCommand {
    private boolean active[];

    public ParallelCroup(Command... commands) {
        super(commands);
        checkConflicts();
    }

    @Override
    public void initialize() {
        active = new boolean[commandsList.size()];
        for (int i = 0; i < commandsList.size(); i++) {
            active[i] = true;
            commandsList.get(i).initialize();
        }
    }

    @Override
    public void execute() {
        for (int i = 0; i < commandsList.size(); i++) {
            if (!active[i]) continue;
            Command command = commandsList.get(i);

            command.execute();

            if (command.isFinished()) {
                active[i] = false;
                command.end(false);
            }
        }
    }

    @Override
    public void end(boolean interrupted) {
        for (int i = 0; i < commandsList.size(); i++) {
            if (!active[i]) continue;
            active[i] = false;
            commandsList.get(i).end(true);
        }
    }

    @Override
    public boolean isFinished() {
        for (int i = 0; i < commandsList.size(); i++) {
            if (active[i]) return false;
        }
        return true;
    }

    private void checkConflicts() {
        Set<Subsystem> used = new HashSet<>();
        for (Command command : commandsList) {
            for (Subsystem subsystem : command.getRequirements()) {
                if (!used.add(subsystem)) {
                    throw  new RuntimeException("Конфликт требований в группе команд");
                }
            }
        }
    }
}
