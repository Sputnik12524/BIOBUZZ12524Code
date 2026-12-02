package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name="Partner: Park by time", group="Robot")
public class PartnerParkAuto extends LinearOpMode {

    /* Declare OpMode members. */
    private DcMotor         leftBack   ;
    private DcMotor         rightFront  ;
    private DcMotor         leftFront  ;
    private DcMotor         rightBack  ;

int DELAY_S = 2000;
int DRIVE_TIME_S = 1000;
double POWER = 0.5;

    @Override
    public void runOpMode() {

        // Initialize the drive system variables.
        leftBack  = hardwareMap.get(DcMotor.class, "leftFront");
        rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        leftFront  = hardwareMap.get(DcMotor.class, "leftBack");
        rightBack = hardwareMap.get(DcMotor.class, "rightBack");

        // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
        // When run, this OpMode should start both motors driving forward. So adjust these two lines based on your first test drive.
        // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.FORWARD);
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        rightFront.setDirection(DcMotor.Direction.FORWARD);

        // Send telemetry message to signify robot waiting;

        // Wait for the game to start (driver presses START)
        waitForStart();

        // Step through each leg of the path, ensuring that the OpMode has not been stopped along the way.

        // Step 1:  Drive forward for 3 seconds
        sleep(DELAY_S);
        leftFront.setPower(POWER);
        rightFront.setPower(POWER);
        leftBack.setPower(POWER);
        rightBack.setPower(POWER);
        sleep(DRIVE_TIME_S);
        leftFront.setPower(0);
        rightFront.setPower(0);
        leftBack.setPower(0);
        rightBack.setPower(0);


    }
}


