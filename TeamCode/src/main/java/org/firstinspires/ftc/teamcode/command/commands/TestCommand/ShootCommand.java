package org.firstinspires.ftc.teamcode.command.commands.TestCommand;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.Set;

public class ShootCommand implements Command {
    private final Set<Subsystem> requirements;
    private final Shooter.ShooterStates stateSh;
    Shooter sh;
    Robot robot;

    public ShootCommand(Robot robot, Shooter.ShooterStates stateSh) {
        this.robot = robot;
        this.sh = robot.sh;
        this.stateSh = stateSh;
        requirements = Set.of(sh);
    }

    public void initialize() {
        sh.setState(stateSh);
    }

    public void end(boolean interrupted) {
        sh.stop();
    }

    public Set<Subsystem> getRequirements() {
        return requirements;
    }

}
