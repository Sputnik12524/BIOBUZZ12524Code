package org.firstinspires.ftc.teamcode.command.commands;


import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.command.Scheduler;
import org.firstinspires.ftc.teamcode.input.GamepadManager;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.PoseSaver;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class DriveTrainAimingCommand implements Command {
    DriveTrain dt;
    Pinpoint pp;
    PoseSaver poseSaver;
    Robot robot;
    GamepadManager gamepad1;
    Set<Subsystem> set = new HashSet<>();
    Alliance alliance = Alliance.RED;
    private final DriveTrain.DriveState state;
    ElapsedTime timer;

    public double xH = 0;
    public double yH = 0;
    private  double target;

    public DriveTrainAimingCommand(Robot robot) {
        this.poseSaver = robot.saver;
        this.dt = robot.dt;
        this.pp = robot.pp;
        this.robot = robot;
        this.state = dt.state;
        gamepad1 = robot.gamepad1;
        set = Set.of(dt);
        timer = new ElapsedTime();
        timer.reset();
        try {
            poseSaver.getAll("pospos");
            alliance = poseSaver.al;
        } catch (IOException e) {
            alliance = Alliance.RED;
        }

    }

    @Override
    public void end(boolean interrupted) {
        if (!interrupted) {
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
                target - pp.getPosition().getHeading(AngleUnit.DEGREES)
        );

        return Math.abs(error) < 2 || timer.milliseconds() >= 2000;
    }

    @Override
    public void execute() {
        changePose();
        updateTarget();
        dt.setPower(-gamepad1.leftStickY(), gamepad1.leftStickX(), DriveTrain.kP
                * dt.findNearestError(target - pp.getPosition().getHeading(AngleUnit.DEGREES)));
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

    public void changePose() {
        if (alliance == Alliance.RED) {
            if(pp.getPosition().getY(DistanceUnit.INCH) >= 0) {
                xH = -12.4;
                yH = 9.4;
            } else {
                xH = -12.4;
                yH = -9.4;
            }
        } else if (alliance == Alliance.BLUE) {
            if(pp.getPosition().getY(DistanceUnit.INCH) >= 0) {
                xH = 12.4;
                yH = 9.4;
            } else {
                xH = 12.4;
                yH = -9.4;
            }
        }
    }
    public void updateTarget() {
        target = Math.toDegrees(Math.atan2(yH-pp.getPosition().getY(DistanceUnit.INCH), xH-pp.getPosition().getX(DistanceUnit.INCH)));
    }
}
