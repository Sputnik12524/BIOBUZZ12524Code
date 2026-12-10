package org.firstinspires.ftc.teamcode.command.commands;

import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;
import org.firstinspires.ftc.teamcode.subsystem.Turret;

import java.util.Set;

public class TurretCommand implements Command {
    private final Set<Subsystem> requirements;
    private final Turret.STATES state;
    Turret tt;

    public TurretCommand(Turret tt, Turret.STATES state) {
        this.tt = tt;
        this.state = state;
        requirements = Set.of(tt);
    }

    public void initialize() {
        tt.setState(state);
    }

    public void end(boolean interrupted) {
        tt.stop();
    }

    public Set<Subsystem> getRequirements() {
        return requirements;
    }

    public int getPriority() {
        return 50;
    }
}
