package org.firstinspires.ftc.teamcode.opmodes.test;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.commands.DriveByGamepadCommand;
import org.firstinspires.ftc.teamcode.input.bindings.TestBindings.DriveTrainBindings;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.util.LogPolicy;

@TeleOp(name = "DriveTrain and blockers test", group = "1")

public class DriveTrainTest extends LinearOpMode {

    Robot robot;
    DriveTrainBindings driveTrainBindings;

    public void runOpMode() {
        robot = new Robot(hardwareMap, gamepad1, gamepad2, LogPolicy.ALL);
        driveTrainBindings = new DriveTrainBindings(robot, robot.gamepad1);
        robot.init();
        driveTrainBindings.configure();

        robot.scheduler.addCommand(new DriveByGamepadCommand(robot));

        waitForStart();
        while (opModeIsActive()) {
            robot.update();
            driveTrainBindings.update();

        }
    }
}
