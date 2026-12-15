package org.firstinspires.ftc.teamcode.command.commands;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.Collections;
import java.util.Set;

public class ShooterVeloChange implements Command {
    private final Set<Subsystem> requirements;
    Shooter sh;
    double MyDelta;
    public ShooterVeloChange (Robot robot, double delta ) {
        this.sh = robot.sh;
        this.MyDelta=delta;

        requirements = Set.of(sh);
    }
    public void initialize() {
        sh.setTargetVelo(sh.getTargetVelo()+MyDelta);

}
    public void end(boolean interrupted) {
    }

    public Set<Subsystem> getRequirements() {
        return requirements;
    }
}
