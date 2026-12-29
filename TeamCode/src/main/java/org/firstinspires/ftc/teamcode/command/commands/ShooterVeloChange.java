package org.firstinspires.ftc.teamcode.command.commands;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.Set;

public class ShooterVeloChange implements Command {
    private final Set<Subsystem> requirements;
    Shooter sh;
    double myDelta;

    public ShooterVeloChange(Robot robot, double delta) {
        this.sh = robot.sh;
        this.myDelta = delta;

        requirements = Set.of();
    }

    public void initialize() {
        //sh.setTargetVelo(sh.getTargetVelo() + myDelta);
        Shooter.VELOCITY = Shooter.VELOCITY + myDelta;

    }

    public void end(boolean interrupted) {
    }

    public Set<Subsystem> getRequirements() {
        return requirements;
    }
}
