package org.firstinspires.ftc.teamcode.opmodes.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;

@TeleOp(name = "Localization Test", group = "test")
@Config
public class LocalizationTest extends LinearOpMode {
    Pinpoint pp;
    DriveTrain dt;

    @Override
    public void runOpMode() {
        pp = new Pinpoint(hardwareMap);
        dt = new DriveTrain(hardwareMap);
        pp.init();
        pp.setStartingPose(new Pose2D(DistanceUnit.INCH, 24,24, AngleUnit.DEGREES, 0));

        MultipleTelemetry t = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        waitForStart();

        while(opModeIsActive()) {
            dt.setPower(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.left_trigger - gamepad1.right_trigger);

            pp.update();
            t.addData("Position", pp.getPosition());
            t.update();
        }
    }
}
