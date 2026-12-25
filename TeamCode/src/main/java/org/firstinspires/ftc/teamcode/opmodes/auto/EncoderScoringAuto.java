package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

@Autonomous(name = "Auto1Scoring", group = "0")
public class EncoderScoringAuto extends LinearOpMode {

    public static double target = 49.5;
    DriveTrain dt;
    Shooter sh;
    Transfer tr;
    ElapsedTime timer;

    @Override
    public void runOpMode() {
        dt = new DriveTrain(hardwareMap);
        sh = new Shooter(hardwareMap);
        tr = new Transfer(hardwareMap);
        timer = new ElapsedTime();
        tr.closeServo();
        sh.setTargetVelo(target);
        dt.init();
        sh.init();
        tr.init();

        waitForStart();

        if (isStopRequested()) return;

        tr.closeServo();
        sh.shootByVelo();
        tr.setPowerIn();
        dt.moveForwardByCenti(8, DriveTrain.Directions.FORWARD);
        timer.reset();
        while (timer.milliseconds() <= 10000);
        tr.openServo();
        timer.reset();
        while (timer.milliseconds() <= 6000);
        dt.moveSideByCenti(20, DriveTrain.Directions.LEFT);
        //dt.rotateByEncoders(-30, DriveTrain.Directions.LEFT);
        dt.moveForwardByCenti(140, DriveTrain.Directions.FORWARD);
       // dt.moveSideByCenti(30, DriveTrain.Directions.LEFT);
    }
}
