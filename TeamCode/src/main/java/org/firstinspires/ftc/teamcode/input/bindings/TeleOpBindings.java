package org.firstinspires.ftc.teamcode.input.bindings;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.command.commands.ShootCommand;
import org.firstinspires.ftc.teamcode.input.Binding;
import org.firstinspires.ftc.teamcode.input.BindingMode;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;

public class TeleOpBindings extends Binding {
    Robot robot;

    public TeleOpBindings(Robot robot) {
        super(robot.scheduler);
        this.robot = robot;
    }

    public void configure() {
        bind(robot.gamepad1.A, BindingMode.TOGGLE,
                () -> new IntakeCommand(robot, Intake.STATES.IN));
        bind(robot.gamepad1.B, BindingMode.TOGGLE, () -> new IntakeCommand(robot, Intake.STATES.OUT));

        bind(robot.gamepad1.dpadUp, BindingMode.TOGGLE,
                () -> new IntakeCommand(robot, Intake.STATES.IN_FLOWERS));

        bind(robot.gamepad1.X, BindingMode.TOGGLE,
                () -> new ShootCommand(robot, Shooter.ShooterStates.SHOOTING_VELO));

    }
}
