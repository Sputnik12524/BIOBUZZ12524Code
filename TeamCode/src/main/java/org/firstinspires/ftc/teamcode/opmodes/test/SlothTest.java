package org.firstinspires.ftc.teamcode.opmodes.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Sloth test", group = "test")
@Config
public class SlothTest extends LinearOpMode {
    Servo servo;

    public static final double POSITION_OPEN = 1;
    public static final double POSITION_CLOSE = 0;


    public void runOpMode() {
        servo = hardwareMap.get(Servo.class, "sloth");
        MultipleTelemetry t = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.dpad_up) {
                servo.setPosition(POSITION_OPEN);
            }

            if (gamepad1.dpad_down) {
                servo.setPosition(POSITION_CLOSE);
            }

            t.addData("Position", servo.getPosition());
            t.update();
        }
    }

}
