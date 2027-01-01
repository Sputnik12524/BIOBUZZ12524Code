package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.opmodes.OpModeStorage;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

@Autonomous(name = "Auto1Scoring", group = "0")
public class EncoderScoringAuto extends LinearOpMode {

    public static double target = 51;
    public static int wait_after_shoot = 300;
    public static int wait_before_shoot = 200;
    DriveTrain dt;
    Shooter sh;
    Transfer tr;
    Intake in;
    ElapsedTime timer;
    Pinpoint pinpoint;


    @Override
    public void runOpMode() {
        dt = new DriveTrain(hardwareMap);
        sh = new Shooter(hardwareMap);
        tr = new Transfer(hardwareMap);
        in = new Intake(hardwareMap);
        timer = new ElapsedTime();
        tr.closeServo();
        sh.setTargetVelo(target);
        dt.init();
        sh.init();
        tr.init();
        in.init();
        pinpoint = new Pinpoint(hardwareMap);
        pinpoint.init();

        waitForStart();

        if (isStopRequested()) return;

        tr.closeServo();
        sh.shootByVelo();
        in.moveIntake(Intake.Power.IN);
        tr.openServo();

        dt.moveForwardByCenti(20, DriveTrain.Directions.FORWARD);
        timer.reset();
        while (timer.milliseconds() <= 6000) ;
        tr.openServo();
        tr.setPower(1);

        in.moveIntake(Intake.Power.STOP);
        timer.reset();
        while (timer.milliseconds() <= 5000) ;
        dt.moveSideByCenti(80, DriveTrain.Directions.LEFT);
        dt.moveForwardByCenti(140, DriveTrain.Directions.FORWARD);
        dt.moveSideByCenti(10, DriveTrain.Directions.LEFT);
        pinpoint.update();
        OpModeStorage.autonomousEndPose = pinpoint.getPosition();

        telemetry.addData("pinpoint pose", pinpoint.getPosition());
        telemetry.update();

    }
}
