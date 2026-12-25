package org.firstinspires.ftc.teamcode.command.commands;


import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.input.GamepadManager;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.HashSet;
import java.util.Set;

public class DriveTrainAimingCommand implements Command {
    DriveTrain dt;
    Pinpoint pp;
    GamepadManager gamepad1;
    Set<Subsystem> set = new HashSet<>();
    private final DriveTrain.DriveState state;

    public DriveTrainAimingCommand(Robot robot) {
        this.dt = robot.dt;
        this.pp = robot.pp;
        this.state = dt.state;
        gamepad1 = robot.gamepad1;
        set = Set.of(dt);
    }

    @Override
    public void initialize() {
        dt.setState(state);
    }

    @Override
    public void end(boolean interrupted) {

    }

    @Override
    public void execute() {
        dt.setPower(gamepad1.leftStickY(), gamepad1.leftStickX(), gamepad1.rightTrigger() - gamepad1.leftTrigger());
    }

    @Override
    public boolean canInterrupt() {
        return false;
    }

    @Override
    public int getPriority() {
        return 80;
    }


    @Override
    public Set<Subsystem> getRequirements() {
        return set;
    }
}
