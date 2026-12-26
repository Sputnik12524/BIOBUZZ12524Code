package org.firstinspires.ftc.teamcode.command.commands;


import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.input.GamepadManager;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.HashSet;
import java.util.Set;

public class SetDriveModeCommand implements Command {
    DriveTrain dt;
    GamepadManager gamepad1;
    Set<Subsystem> set = new HashSet<>();
    DriveTrain.DriveState state;
    private double multiplier;
    public SetDriveModeCommand(Robot robot, DriveTrain.DriveState state) {
        this.dt = robot.dt;
        this.state = state;
        gamepad1 = robot.gamepad1;
        set = Set.of();
    }

    @Override
    public void initialize() {
       dt.setState(state);
    }

    @Override
    public void end(boolean interrupted) {
        dt.setState(DriveTrain.DriveState.DRIVE);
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
