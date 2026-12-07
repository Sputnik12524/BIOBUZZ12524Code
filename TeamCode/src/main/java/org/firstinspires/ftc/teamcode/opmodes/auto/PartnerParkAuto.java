package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "Partner: Park by time", group = "Robot")
public class PartnerParkAuto extends LinearOpMode {

    /* . */
    private DcMotor leftBack;
    private DcMotor rightFront;
    private DcMotor leftFront;
    private DcMotor rightBack;
    /*здесь напишите названия ваших моторов как в конфигурации . */
    String LEFT_FRONT = "leftFront";
    String LEFT_BACK = "leftBack";
    String RIGHT_FRONT = "rightFront";
    String RIGHT_BACK = "rightBack";

    /* ожидание перед началом езды(мс). */
    int DELAY_S = 2000;
    /* сколько едем(мс). */
    int DRIVE_TIME_S = 1000;
    /*мощность . */
    double POWER = 0.5;

    @Override
    public void runOpMode() {

        // Initialize the drive system variables.
        leftBack = hardwareMap.get(DcMotor.class, LEFT_BACK);
        rightFront = hardwareMap.get(DcMotor.class, RIGHT_FRONT);
        leftFront = hardwareMap.get(DcMotor.class, LEFT_FRONT);
        rightBack = hardwareMap.get(DcMotor.class, RIGHT_BACK);


        leftBack.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.FORWARD);
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        rightFront.setDirection(DcMotor.Direction.FORWARD);

        // Send telemetry message to signify robot waiting;

        // Wait for the game to start (driver presses START)
        waitForStart();
        if (isStopRequested()) return;

        // Step through each leg of the path, ensuring that the OpMode has not been stopped along the way.

        // Step 1:  ждем
        sleep(DELAY_S);
        // Step 2:  едем
        leftFront.setPower(POWER);
        rightFront.setPower(POWER);
        leftBack.setPower(POWER);
        rightBack.setPower(POWER);
        sleep(DRIVE_TIME_S);
        // Step 3:  стоп
        leftFront.setPower(0);
        rightFront.setPower(0);
        leftBack.setPower(0);
        rightBack.setPower(0);


    }
}


