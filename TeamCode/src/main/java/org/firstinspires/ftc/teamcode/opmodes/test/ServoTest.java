package org.firstinspires.ftc.teamcode.opmodes.test;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;

@TeleOp(name = "ServoTest", group = "test")
@Config
public class ServoTest extends LinearOpMode {
    enum Servo {INTAKE, TRANSFER, SHOOTER}

    Servo state;
    Robot robot;
    public static double POS_MIN = 0;
    public static double POS_MAX = 1;

    double pose = 0;

    public void runOpMode() {
        robot = new Robot(hardwareMap, gamepad1, gamepad2);



        waitForStart();
        boolean WasPressed = false;
        while (!WasPressed) {
            telemetry.addLine("A - IntakeServo" + '\n' + "B - TransferServo" + '\n'+ "X - Adjuster");
            telemetry.update();
            if (gamepad1.aWasPressed()) {
                state = Servo.INTAKE;
                WasPressed = true;
            } else if (gamepad1.bWasPressed()) {
                state = Servo.TRANSFER;
                WasPressed = true;
            } else if (gamepad1.xWasPressed()) {
                state = Servo.SHOOTER;
                WasPressed = true;
            }
        }
        if (state == Servo.INTAKE) robot.in.setServoPose(POS_MIN);
        else if (state == Servo.TRANSFER) robot.tr.setServoPose(POS_MIN);
        else robot.sh.setAdjusterPose(POS_MIN);
        while (opModeIsActive()) {
            if (state == Servo.INTAKE) robot.in.setServoPose(pose);
            else if (state == Servo.TRANSFER) robot.tr.setServoPose(pose);
            else robot.sh.setAdjusterPose(pose);
            if (gamepad1.dpadUpWasPressed() && pose <= POS_MAX) {
                pose += 0.005;
            } else if (gamepad1.dpadDownWasPressed() && pose >= POS_MIN) {
                pose -= 0.005;
            }
            telemetry.addData("pose:", pose);
            if (state == Servo.INTAKE) {
                telemetry.addData("poseIntake ", robot.in.getServoPose());
            } else if (state == Servo.TRANSFER) {
                telemetry.addData("poseTransfer", robot.tr.getServoPose());
            } else if (state == Servo.SHOOTER) {
                telemetry.addData("poseAdjuster", robot.sh.getAdjusterPose());
            }
            telemetry.update();

        }
    }
}
