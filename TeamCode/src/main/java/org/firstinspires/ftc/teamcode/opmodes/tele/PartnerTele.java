package org.firstinspires.ftc.teamcode.opmodes.tele;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp", group ="2")
public class PartnerTele extends LinearOpMode {
    /* . */
    private DcMotor leftBack;
    private DcMotor rightFront;
    private DcMotor leftFront;
    private DcMotor rightBack;
    private DcMotor intake;
    private DcMotor shooter;

    /*здесь напишите названия ваших моторов как в конфигурации .*/
    String LEFT_FRONT = "leftFront";
    String LEFT_BACK = "leftBack";
    String RIGHT_FRONT = "rightFront";
    String RIGHT_BACK = "rightBack";
    String INTAKE = "intake";
    String SHOOTER = "shooter";

    /* ожидание перед началом езды(мс). */
    int DELAY_S = 2000;
    /* сколько едем(мс). */
    int DRIVE_TIME_S = 1000;
    /*мощность . */
    double POWER = 0.5;
    int state = 0;

    @Override
    public void runOpMode() {

        // создаем моторы.
        leftBack = hardwareMap.get(DcMotor.class, LEFT_BACK);
        rightFront = hardwareMap.get(DcMotor.class, RIGHT_FRONT);
        leftFront = hardwareMap.get(DcMotor.class, LEFT_FRONT);
        rightBack = hardwareMap.get(DcMotor.class, RIGHT_BACK);
        shooter= hardwareMap.get(DcMotor.class,SHOOTER);
        intake= hardwareMap.get(DcMotor.class,INTAKE);
        // задаем направление моторов
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.FORWARD);
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        rightFront.setDirection(DcMotor.Direction.FORWARD);

        // ждем,пока драйвер нажмет на старт
        waitForStart();
        while (opModeIsActive()) {
            double main = -gamepad1.left_stick_y;
            double side = gamepad1.left_stick_x;
            double rotation = gamepad1.right_trigger - gamepad1.left_trigger;


            leftBack.setPower(main - side + rotation);
            leftFront.setPower(main + side + rotation);
            rightFront.setPower(main - side - rotation);
            rightBack.setPower(main + side - rotation);

            while (opModeIsActive()) {
                if (gamepad1.aWasPressed()) {
                    state = 1;
                    intake.setPower(1);
                } else {
                    intake.setPower(0);
                }
                if (gamepad1.bWasPressed()) {
                    state = -1;
                    intake.setPower(-1);
                }

            }
        }

    }

}




