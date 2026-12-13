package org.firstinspires.ftc.teamcode.input.bindings;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.commands.DriveByGamepadCommand;
import org.firstinspires.ftc.teamcode.command.commands.DriveTrainCommand;
import org.firstinspires.ftc.teamcode.command.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.command.commands.ShootCommand;
import org.firstinspires.ftc.teamcode.command.commands.TransferCommand;
import org.firstinspires.ftc.teamcode.input.Binding;
import org.firstinspires.ftc.teamcode.input.BindingMode;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

public class TeleOpBindings extends Binding {
    Robot robot;

    public TeleOpBindings(Robot robot) {
        super(robot.scheduler);
        this.robot = robot;
    }

    public void configure() {
        bind(
                robot.gamepad1.dpadDown,
                BindingMode.TOGGLE,
                () -> new DriveTrainCommand(robot.dt, DriveTrain.DriveState.SLOW_DRIVE)
        );
        bind(
                robot.gamepad1.A,
                BindingMode.TOGGLE,
                () -> new IntakeCommand(robot, Intake.STATES.IN)
        );
        bind(
                robot.gamepad1.B,
                BindingMode.TOGGLE,
                () -> new IntakeCommand(robot, Intake.STATES.OUT)
        );
        bind(
                robot.gamepad1.X,
                BindingMode.TOGGLE,
                () -> new IntakeCommand(robot, Intake.STATES.IN_FLOWER)
        );

        bind(
                robot.gamepad1.Y,
                BindingMode.TOGGLE,
                () -> new ShootCommand(robot, Shooter.ShooterStates.SHOOTING_POWER)
        );

        bind(
                robot.gamepad1.dpadUp,
                BindingMode.TOGGLE,
                () -> new TransferCommand(robot.tr, Transfer.STATES.SHOOT)
        );

    }
}
