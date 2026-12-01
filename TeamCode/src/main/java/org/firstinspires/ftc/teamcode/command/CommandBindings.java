package org.firstinspires.ftc.teamcode.command;

import org.firstinspires.ftc.teamcode.input.BindingMode;
import org.firstinspires.ftc.teamcode.input.ButtonHandler;

import java.util.Objects;
import java.util.function.Supplier;

public final class CommandBindings {

    private final BindingMode mode;
    private final ButtonHandler button;
    private final Supplier<Command> commandFactory;

    private Command activeCommand;

    public CommandBindings(
            ButtonHandler button,
            BindingMode mode,
            Supplier<Command> commandFactory
    ) {
        this.button = button;
        this.mode = mode;
        this.commandFactory = commandFactory;
    }


    public void update(Scheduler scheduler) {
        switch (mode) {

            case HELD:
                if (button.wasPressed() && activeCommand == null) {
                    activeCommand = commandFactory.get();
                    scheduler.addCommand(activeCommand);
                }

                if (button.wasReleased()) {
                    if (activeCommand != null) {
                        scheduler.cancel(activeCommand);
                        activeCommand = null;
                    }
                }
                break;

            case PRESS:
                if (button.wasPressed()) {
                    scheduler.addCommand(commandFactory.get());
                }
                break;

            case TOGGLE:
                if (button.wasPressed()) {

                    if (activeCommand != null &&
                            scheduler.isScheduled(activeCommand) || scheduler.isPending(activeCommand)) {

                        scheduler.cancel(activeCommand);
                        activeCommand = null;

                    } else {
                        activeCommand = commandFactory.get();
                        scheduler.addCommand(activeCommand);
                    }
                }
                break;
        }
    }
}