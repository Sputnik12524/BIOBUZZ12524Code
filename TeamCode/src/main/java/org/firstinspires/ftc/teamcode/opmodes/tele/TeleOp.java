package org.firstinspires.ftc.teamcode.opmodes.tele;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.commands.DriveByGamepadCommand;
import org.firstinspires.ftc.teamcode.input.bindings.TeleOpBindings;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.util.LogPolicy;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp", group ="0")
@Config
public class TeleOp extends LinearOpMode {
    Robot robot;
    TeleOpBindings binding;

    @Override
    public void runOpMode() {
        robot = new Robot(hardwareMap, gamepad1, gamepad2, LogPolicy.ALL);
        binding = new TeleOpBindings(robot);
        robot.init();
        binding.configure();
        MultipleTelemetry t = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        waitForStart();
        robot.scheduler.addCommand(new DriveByGamepadCommand(robot));
        while (opModeIsActive()) {
            robot.updateInput();
            binding.update();
            robot.update();


            t.addData("Servo pose", robot.tr.getServoPos());
            t.addData("Velocity", robot.sh.getVelocityUpper());
            telemetry.addData("multiplier", DriveTrain.multiplier);
          //  t.addData("Transfer", robot.tr.motor.getPower());
            t.addData("Count of pollens", robot.tr.getCount());
            t.update();

        }

    }
}
