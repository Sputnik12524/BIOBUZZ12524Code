package org.firstinspires.ftc.teamcode.opmodes.tele;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.commands.DriveByGamepadCommand;
import org.firstinspires.ftc.teamcode.input.bindings.TeleOpBindings;
import org.firstinspires.ftc.teamcode.opmodes.OpModeStorage;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.util.LogPolicy;
import org.firstinspires.ftc.teamcode.util.PoseSaver;

import java.io.IOException;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp", group = "0")
@Config
public class TeleOp extends LinearOpMode {
    Robot robot;
    TeleOpBindings binding;
    Pinpoint pinpoint;
    PoseSaver poseSaver = new PoseSaver("pose");

    @Override
    public void runOpMode() {
        robot = new Robot(hardwareMap, gamepad1, gamepad2, LogPolicy.ALL);
        binding = new TeleOpBindings(robot);
        robot.init();
        binding.configure();
        MultipleTelemetry t = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        try {
            poseSaver.getAll(poseSaver.fileName);
            if (poseSaver.line == null) {
                t.addData("PoseSaver", "pose.csv is empty");
            } else {
                pinpoint.setStartingPose(new Pose2D(DistanceUnit.INCH,
                        poseSaver.x, poseSaver.y, AngleUnit.DEGREES, poseSaver.degrees));
                t.addData("Pose", pinpoint.getPosition());
                t.addData("Alliance", pinpoint.getPosition());
            }
        } catch (IOException | NumberFormatException | IndexOutOfBoundsException e) {
            t.addData("PoseSaver", "Cannot load pose.csv: " + e.getMessage());
        }
        t.update();

        waitForStart();
        robot.scheduler.addCommand(new DriveByGamepadCommand(robot));
        while (opModeIsActive()) {
            robot.updateInput();
            binding.update();
            robot.update();

            t.addData("Servo pose", robot.tr.getServoPos());
            t.addData("Velocity", robot.sh.getVelocityUpper());
            //  t.addData("Transfer", robot.tr.motor.getPower());
            t.addData("Count of pollens", robot.tr.getCount());
            t.addData("pinpoint pose", pinpoint.getPosition());
            t.update();
        }

    }
}
