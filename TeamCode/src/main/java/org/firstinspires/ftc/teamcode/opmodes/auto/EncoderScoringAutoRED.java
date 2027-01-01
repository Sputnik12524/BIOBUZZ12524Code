package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.opmodes.OpModeStorage;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.PoseSaver;

@Autonomous(name = "Auto1ScoringRED", group = "0")
@Config
public class EncoderScoringAutoRED extends LinearOpMode {

    public static double target = 51;
    DriveTrain dt;
    Shooter sh;
    PoseSaver poseSaver = new PoseSaver("pospos");
    Transfer tr;
    Intake in;
    ElapsedTime timer;
    Pinpoint pinpoint;




        @Override
        public void runOpMode () {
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

        pinpoint.setStartingPose(new Pose2D(DistanceUnit.INCH,-64,-12.4, AngleUnit.DEGREES, 0));

        waitForStart();

        if (isStopRequested()) return;

        tr.closeServo();
        sh.shootByVelo();
        in.moveIntake(Intake.Power.IN);
        tr.openServo();

        dt.moveForwardByCenti(25, DriveTrain.Directions.FORWARD);
        timer.reset();
        while (timer.milliseconds() <= 6000) ;
        tr.openServo();
        tr.setPower(1);
        in.moveIntake(Intake.Power.STOP);
        timer.reset();
        while (timer.milliseconds() <= 5000) ;
        dt.moveSideByCenti(80, DriveTrain.Directions.LEFT);
        dt.moveForwardByCenti(135, DriveTrain.Directions.FORWARD);
        dt.moveSideByCenti(10, DriveTrain.Directions.LEFT);
        pinpoint.update();
        OpModeStorage.autonomousEndPose = pinpoint.getPosition();

        telemetry.addData("pinpoint pose", pinpoint.getPosition());
        telemetry.update();

        poseSaver.writePose(Alliance.RED,pinpoint.getPosition().getX(DistanceUnit.INCH),
                pinpoint.getPosition().getY(DistanceUnit.INCH), pinpoint.getPosition().getHeading(AngleUnit.DEGREES));
    }

}
