package org.firstinspires.ftc.teamcode.opmodes.test;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp(name = "Axon Test", group = "test")
public class AxonTest extends LinearOpMode {

    CRServo ttServoL;
    CRServo ttServoR;
    AnalogInput enc;
    public static double POS_SERVO_MAX = 1;

    @Override
    public void runOpMode() {
        ttServoL = hardwareMap.get(CRServo.class, "turretL");
        ttServoR = hardwareMap.get(CRServo.class, "turretR");
        enc = hardwareMap.get(AnalogInput.class, "enc");
        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.a) {
                ttServoL.setPower(1);
                ttServoR.setPower(1);
            } else if (gamepad1.b) {
                ttServoL.setPower(-1);
                ttServoR.setPower(-1);
            } else {
                ttServoL.setPower(0);
                ttServoR.setPower(0);
            }

            telemetry.addData("servo pos", getCurrentPosServo());
            telemetry.addData("V", enc.getVoltage());
            telemetry.addData("Vmax", enc.getMaxVoltage());
            telemetry.update();

        }
    }

    public double getCurrentPosServo() {
        return (((enc.getVoltage() / enc.getMaxVoltage()) / POS_SERVO_MAX));
    }
}
