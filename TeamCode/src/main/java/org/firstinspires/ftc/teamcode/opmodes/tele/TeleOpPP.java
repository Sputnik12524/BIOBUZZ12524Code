package org.firstinspires.ftc.teamcode.opmodes.tele;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.CoordinateStorage;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.command.commands.DriveByGamepadCommand;
import org.firstinspires.ftc.teamcode.input.bindings.TeleOpBindings;
import org.firstinspires.ftc.teamcode.opmodes.auto.pedro.redByPedro.AutoRedPark;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "TeleOp Pedro slomaetca", group = "1")
public class TeleOpPP extends LinearOpMode {
    Robot robot;
    TeleOpBindings bindings;
    Follower follower;

    public void runOpMode() {
        follower = Constants.create(hardwareMap);
        robot = new Robot(hardwareMap, gamepad1, gamepad2);
        bindings = new TeleOpBindings(robot);
        robot.init();
        bindings.configure();

        waitForStart();
        robot.scheduler.addCommand(new DriveByGamepadCommand(robot));
        follower.setPose(CoordinateStorage.endPose);
        follower.update();

        while (opModeIsActive()) {
            follower.manual(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_trigger - gamepad1.left_trigger
            );
            follower.update();


            Pose robotPose = follower.pose();
            telemetry.addData("Velocity", robot.sh.shooterRight.getVelocity());
            telemetry.addData("X", robotPose.x());
            telemetry.addData("Y", robotPose.y());
            telemetry.addData("heading", Math.toDegrees(robotPose.heading()));
            telemetry.update();
        }
    }
}
