package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

@Autonomous(name = "Auto1Scoring with flowers nym", group = "0")
@Disabled
@Config

public class EncoderFlowerAuto extends LinearOpMode {
    public static double target = 49.5;
    DriveTrain dt;
    Shooter sh;
    Transfer tr;
    Intake in;
    ElapsedTime timer;

    public void runOpMode() {
        dt = new DriveTrain(hardwareMap);
        sh = new Shooter(hardwareMap);
        tr = new Transfer(hardwareMap);
        in = new Intake(hardwareMap);
        timer = new ElapsedTime();
        dt.init();
        in.init();
        sh.init();
        tr.init();

        sh.setTargetVelo(target);

        waitForStart();

        if (isStopRequested()) return;

        sh.shootByVelo();
        dt.moveForwardByCenti(20, DriveTrain.Directions.FORWARD);
        timer.reset();
        while (timer.seconds() <= 3);
        tr.openServo();
        timer.reset();
        while (timer.seconds() <= 3);
        dt.moveSideByCenti(60, DriveTrain.Directions.LEFT);
        dt.moveForwardByCenti(50, DriveTrain.Directions.FORWARD);
        dt.rotateByEncoders(90, DriveTrain.Directions.LEFT);
        in.switchOnFlower();
        dt.moveForwardByCenti(25, DriveTrain.Directions.FORWARD);
        in.moveIntake(Intake.Power.IN);
        timer.reset();
        while (timer.seconds() <= 6);
        in.moveIntake(Intake.Power.STOP);
        dt.moveForwardByCenti(10, DriveTrain.Directions.BACK);
        in.catchServo();
        dt.moveSideByCenti(120, DriveTrain.Directions.RIGHT);
        dt.moveForwardByCenti(10, DriveTrain.Directions.FORWARD);


    }


}
