package org.firstinspires.ftc.teamcode.command.commands;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

import java.util.Set;

public class ShootCommand implements Command {
    private final Set<Subsystem> requirements;
    private final Shooter.ShooterStates stateSh;
    Shooter sh;
    Transfer tr;
    Robot robot;


    public ShootCommand(Robot robot, Shooter.ShooterStates stateSh) {
        this.robot = robot;
        this.sh = robot.sh;
        this.tr = robot.tr;
        this.stateSh = stateSh;

        requirements = Set.of(sh, tr);
    }

    public void initialize() {
        sh.setState(stateSh);
        tr.setState(Transfer.STATES.IDLE);
    }

    public void end(boolean interrupted) {
        sh.stop();
        tr.stop();
    }

    public Set<Subsystem> getRequirements() {
        return requirements;
    }

    public int getPriority() {
        return 1;
    }

    public void execute() {
        if (sh.isSpinUp()) {
            tr.setState(Transfer.STATES.SHOOT);
        }
    }

}
