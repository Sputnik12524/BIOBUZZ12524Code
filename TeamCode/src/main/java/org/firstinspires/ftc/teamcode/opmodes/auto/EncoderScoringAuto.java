package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

@Autonomous(name = "Auto1Scoring", group = "0")
public class EncoderScoringAuto extends LinearOpMode {

    public static double target = 67;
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

        sh.setTargetVelo(target);

        waitForStart();

        if (isStopRequested()) return;

        sh.shootByVelo();
        dt.moveForwardByCenti(20, DriveTrain.Directions.FORWARD);
        while (timer.seconds() <= 3){}
        tr.openServo();
        while (timer.seconds() <= 3){}
        dt.moveSideByCenti(20, DriveTrain.Directions.LEFT);
        dt.rotateByEncoders(-30, DriveTrain.Directions.LEFT);
        dt.moveForwardByCenti(140, DriveTrain.Directions.FORWARD);
    }
}
