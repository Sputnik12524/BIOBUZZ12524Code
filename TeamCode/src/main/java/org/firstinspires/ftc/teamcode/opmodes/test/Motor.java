package org.firstinspires.ftc.teamcode.opmodes.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp
public class Motor extends LinearOpMode {
    public static double POWER = 1;

    @Override
    public void runOpMode() {
        DcMotor motor = hardwareMap.get(DcMotor.class, "motor");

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
            telemetry.addData("Power", motor.getPower());
            telemetry.update();
        }
    }
}
