package org.firstinspires.ftc.teamcode.opmodes.tele;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.commands.DriveByGamepadCommand;
import org.firstinspires.ftc.teamcode.input.bindings.TeleOpBindings;
import org.firstinspires.ftc.teamcode.opmodes.OpModeStorage;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.util.LogPolicy;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp", group = "0")
@Config
public class TeleOp extends LinearOpMode {
    Robot robot;
    TeleOpBindings binding;
    Pinpoint pinpoint;


    @Override
    public void runOpMode() {
        pinpoint = new Pinpoint(hardwareMap);
        pinpoint.init();
        pinpoint.setStartingPose(OpModeStorage.autonomousEndPose);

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
            pinpoint.update();

            t.addData("Servo pose", robot.tr.getServoPos());
            t.addData("Velocity", robot.sh.getVelocityUpper());
            //  t.addData("Transfer", robot.tr.motor.getPower());
            t.addData("Count of pollens", robot.tr.getCount());
            t.addData("pinpoint pose", pinpoint.getPosition());
            t.update();
        }

    }
}
