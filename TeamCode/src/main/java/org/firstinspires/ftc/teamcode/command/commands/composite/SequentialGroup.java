package org.firstinspires.ftc.teamcode.command.commands.composite;

import org.firstinspires.ftc.teamcode.command.Command;

public class SequentialGroup extends CompositeCommand {
    private short currentIndex;
    private boolean isActive;
    private Command activeCommand;

    public SequentialGroup(Command... commands) {
        super(commands);
    }

    @Override
    public void initialize() {
        currentIndex = 0;
        isActive = false;
        activeCommand = null;
        if (commandsList.isEmpty()) return;
        activeCommand = commandsList.get(currentIndex);
        isActive = true;
        activeCommand.initialize();
    }

    @Override
    public void execute() {
        if (!isActive) return;

        activeCommand.execute();

        if (activeCommand.isFinished()) {
            activeCommand.end(false);
            currentIndex++;
            if (currentIndex < commandsList.size()) {
                activeCommand = commandsList.get(currentIndex);
                activeCommand.initialize();
            }
        }


    }

    @Override
    public void end(boolean interrupted) {
        if (interrupted && isActive) {
            isActive = false;
            activeCommand.end(true);
        }
    }

    @Override
    public boolean isFinished() {
        return currentIndex >= commandsList.size();
    }
}
