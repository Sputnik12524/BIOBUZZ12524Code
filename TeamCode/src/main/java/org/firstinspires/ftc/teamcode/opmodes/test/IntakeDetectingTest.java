package org.firstinspires.ftc.teamcode.opmodes.test;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystem.Intake;

@TeleOp(name = "Detecting 4 Pollen Took Test", group = "test")
@Config
public class IntakeDetectingTest extends LinearOpMode {
    Intake in;
    @Override
    public void runOpMode() {
        in = new Intake(hardwareMap);
        in.init();

        waitForStart();
        while(opModeIsActive()){
            if(gamepad1.a) {
                in.moveIntake(Intake.Power.IN);
            }
            telemetry.addData("Was took", in.tookPollen());
            telemetry.addData("In amps", in.getAmps());
            telemetry.update();
        }
    }
}
