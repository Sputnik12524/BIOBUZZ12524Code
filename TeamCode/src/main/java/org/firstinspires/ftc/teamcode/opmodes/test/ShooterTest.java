package org.firstinspires.ftc.teamcode.opmodes.test;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.input.bindings.TestBindings.ShooterBindings;
import org.firstinspires.ftc.teamcode.util.LogPolicy;


@TeleOp(name = "Shooter Power Test", group = "test")
@Config
public class ShooterTest extends LinearOpMode {
    Robot robot;
    ShooterBindings bindings;

    public void runOpMode() {
        robot = new Robot(hardwareMap, gamepad1, gamepad2, LogPolicy.ALL);
        bindings = new ShooterBindings(robot, robot.gamepad1);
        robot.init();
        bindings.configure();

        waitForStart();
        while (opModeIsActive()) {
            robot.updateInput();
            robot.update();
            bindings.update();
            telemetry.addData("power", robot.sh.getPower());
            telemetry.addData("state", robot.sh.getState());
            telemetry.update();
        }
    }

}
