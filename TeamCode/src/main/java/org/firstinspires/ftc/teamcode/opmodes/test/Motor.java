package org.firstinspires.ftc.teamcode.opmodes.test;

import com.acmerobotics.dashboard.DashboardCore;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "motor test", group = "test")
@Config
public class Motor extends LinearOpMode {
    public static double POWER = 1;

    @Override
    public void runOpMode() {
        DcMotor motor = hardwareMap.get(DcMotor.class, "motor");
        MultipleTelemetry t = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                motor.setPower(POWER);

            } else {
                motor.setPower(0);
            }
            if (gamepad1.b) {
                motor.setPower(-POWER);
            } else {
                motor.setPower(0);
            }
            t.addData("Power", motor.getPower());
            t.update();
        }
    }
}
