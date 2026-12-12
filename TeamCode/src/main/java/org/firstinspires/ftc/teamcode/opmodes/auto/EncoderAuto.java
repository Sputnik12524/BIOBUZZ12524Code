package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;

@Autonomous
public class EncoderAuto extends LinearOpMode {

    public static double target = 67;
    DriveTrain dt;
    Shooter sh;
    Transfer tr;
    @Override
    public void runOpMode() {
        dt = new DriveTrain(hardwareMap);
        sh = new Shooter(hardwareMap);
        tr = new Transfer(hardwareMap);

        sh.setTargetVelo(target);

        waitForStart();

        if(isStopRequested()) return;

        sh.shootByVelo();
        dt.moveForwardByCenti(20);
        tr.openServo();
        dt.moveSideByCenti(20, DriveTrain.Directions.LEFT);
        dt.rotateByEncoders(-30, DriveTrain.Directions.LEFT);
        dt.moveForwardByCenti(90);

    }
}
