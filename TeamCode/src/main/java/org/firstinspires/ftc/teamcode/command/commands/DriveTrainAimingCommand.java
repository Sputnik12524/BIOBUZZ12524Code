package org.firstinspires.ftc.teamcode.command.commands;


import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.command.Scheduler;
import org.firstinspires.ftc.teamcode.input.GamepadManager;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;

import java.util.HashSet;
import java.util.Set;

public class DriveTrainAimingCommand implements Command {
    DriveTrain dt;
    Pinpoint pp;
    Robot robot;
    GamepadManager gamepad1;
    Set<Subsystem> set = new HashSet<>();
    private final DriveTrain.DriveState state;
    ElapsedTime timer;
    public DriveTrainAimingCommand(Robot robot) {
        this.dt = robot.dt;
        this.pp = robot.pp;
        this.robot = robot;
        this.state = dt.state;
        gamepad1 = robot.gamepad1;
        set = Set.of(dt);
        timer = new ElapsedTime();
        timer.reset();
    }

    @Override
    public void end(boolean interrupted) {
        if(!interrupted) {
            robot.scheduler.addCommand(new DriveByGamepadCommand(robot));
        }
    }
    @Override
    public void initialize() {
        timer.reset();
    }

    @Override
    public boolean isFinished() {
        double error = dt.findNearestError(
                dt.target - pp.getPosition().getHeading(AngleUnit.DEGREES)
        );

        return Math.abs(error) < 2 || timer.milliseconds() >= 2000;
    }

    @Override
    public void execute() {
        dt.setPower(gamepad1.leftStickY(), gamepad1.leftStickX(), DriveTrain.kP * dt.findNearestError(dt.target - pp.getPosition().getHeading(AngleUnit.DEGREES)));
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
