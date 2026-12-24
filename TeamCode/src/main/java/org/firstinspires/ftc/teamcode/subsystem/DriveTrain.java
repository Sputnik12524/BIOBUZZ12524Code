package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.event.EventBus;

public class DriveTrain implements Subsystem {
    public enum Directions {
        LEFT, RIGHT, FORWARD, BACK
    }

    public static double POSITION_FOR_SHOOT = 0.06; //При тесте подошло 0.08, но был 1 блокиратор. Нужен тест для второго
    public static double POSITION_FOR_REMOVAL = 0;
    public static double side_coeff = 1.1;
    final static double POWER = .5;
    final static double SIDE_POWER = .2;
    public static double multiplier = 1;
    public double power_main = 1;
    public double power_rotate = 1;
    public double power_side = 1;


    public double target = 0;
    double error = 0;
    public double heading = 0;
    public static double kP = 0.001;


    IMU imu;

    public enum DriveState {IDLE, BLOCKER_FOR_SHOT, DRIVE, SLOW_DRIVE, DRIVE_AIMING}

    public DriveState state = DriveState.IDLE;
    static final double PULSES = 537.7;
    static final double WHEEL_DIAMETER = 9.6;
    public final DcMotorEx leftFront;
    public final DcMotorEx leftBack;
    public final DcMotorEx rightFront;
    public final DcMotorEx rightBack;

    /*   public final Servo blockerFront;
    public final Servo blockerBack;
    EventBus eventBus; */
    public DriveTrain(HardwareMap hardwareMap) {
        leftFront = hardwareMap.get(DcMotorEx.class, "leftFront");
        leftBack = hardwareMap.get(DcMotorEx.class, "leftBack");
        rightFront = hardwareMap.get(DcMotorEx.class, "rightFront");
        rightBack = hardwareMap.get(DcMotorEx.class, "rightBack");
        imu = hardwareMap.get(IMU.class, "imu");
    }

    public DriveTrain(HardwareMap hardwareMap, EventBus eventBus) {
        // this.eventBus = eventBus;
        leftFront = hardwareMap.get(DcMotorEx.class, "leftFront");
        leftBack = hardwareMap.get(DcMotorEx.class, "leftBack");
        rightFront = hardwareMap.get(DcMotorEx.class, "rightFront");
        rightBack = hardwareMap.get(DcMotorEx.class, "rightBack");
        imu = hardwareMap.get(IMU.class, "imu");
        //        blockerFront = hardwareMap.get(Servo.class, "blockerServoFront");
//        blockerBack = hardwareMap.get(Servo.class, "blockerServoBack");
    }

    public void init() {
        imu.resetYaw();

        resetEncoders();

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBack.setDirection(DcMotorSimple.Direction.REVERSE);
        rightFront.setDirection(DcMotorSimple.Direction.FORWARD);
        rightBack.setDirection(DcMotorSimple.Direction.FORWARD);

        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        setState(DriveState.IDLE);
    }


    public void stop() {
        setState(DriveState.IDLE);
    }

    public void resetEncoders() {
        leftFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftBack.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBack.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFront.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftFront.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    public void update() {
        switch (state) {
            case IDLE:
                stopMotors();
                setPower(power_main, power_side, power_rotate);
                break;
            case DRIVE:
                multiplier = 1;
                break;
            case SLOW_DRIVE:
                multiplier = 0.5;
                break;
            case DRIVE_AIMING:
                error = findNearestError(target - leftFront.getCurrentPosition());
                heading = error*kP;
                setPower(power_main, power_side, heading);
                break;
        }
    }

    public void setNewTargetPower(double newMain, double newSide, double newRotate) {
        power_main = newMain;
        power_side = newSide;
        power_rotate = newRotate;
    }

    public void setPower(double main, double side, double rotation) {
        leftFront.setPower(multiplier * (main + side*side_coeff + rotation));
        leftBack.setPower(multiplier * (main - side*side_coeff + rotation));
        rightFront.setPower(multiplier * (main - side*side_coeff - rotation));
        rightBack.setPower(multiplier * (main + side*side_coeff - rotation));
    }

    public void setState(DriveState state) {
        this.state = state;
    }

    public void stopMotors() {
        leftFront.setPower(0);
        leftBack.setPower(0);
        rightFront.setPower(0);
        rightBack.setPower(0);
    }

    public void moveForwardByCenti(double distance, Directions direction) {
        resetEncoders();
        switch (direction) {
            case FORWARD:
                while (leftBack.getCurrentPosition() <= centiToPulses(distance)) {
                    leftFront.setPower(POWER);
                    leftBack.setPower(POWER);
                    rightFront.setPower(POWER);
                    rightBack.setPower(POWER);
                }
                break;
            case BACK:
                while (leftBack.getCurrentPosition() <= centiToPulses(distance)) {
                    leftFront.setPower(-POWER);
                    leftBack.setPower(-POWER);
                    rightFront.setPower(-POWER);
                    rightBack.setPower(-POWER);
                }
                break;
        }
        stopMotors();
    }

    public void moveSideByCenti(double distance, Directions direction) {
        resetEncoders();
        switch (direction) {
            case LEFT:
                while (leftBack.getCurrentPosition() <= centiToPulses(distance)) {
                    leftFront.setPower(-SIDE_POWER*side_coeff);
                    leftBack.setPower(SIDE_POWER*side_coeff);
                    rightFront.setPower(SIDE_POWER*side_coeff);
                    rightBack.setPower(-SIDE_POWER*side_coeff);
                }
                break;
            case RIGHT:
                while (leftBack.getCurrentPosition() <= centiToPulses(distance)) {
                    leftFront.setPower(SIDE_POWER*side_coeff);
                    leftBack.setPower(-SIDE_POWER*side_coeff);
                    rightFront.setPower(-SIDE_POWER*side_coeff);
                    rightBack.setPower(SIDE_POWER*side_coeff);
                }
                break;
        }

        stopMotors();
    }

    public void rotateByEncoders(double degrees, Directions direction) {
        resetEncoders();
        switch (direction) {
            case LEFT:
                leftFront.setPower(-POWER);
                leftBack.setPower(-POWER);
                rightFront.setPower(POWER);
                rightBack.setPower(POWER);
                while (getHeading() >= degrees) ;
                break;
            case RIGHT:
                leftFront.setPower(POWER);
                leftBack.setPower(POWER);
                rightFront.setPower(-POWER);
                rightBack.setPower(-POWER);
                while (getHeading() <= degrees) ;
                break;
        }
        stopMotors();
    }

    public double centiToPulses(double distance) {
        return distance * PULSES / (Math.PI * WHEEL_DIAMETER);
    }

    public double getHeading() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }


    public double findNearestError(double e) {
        double eA = 0;
        if (e>=0) {
            eA = e - 360;
        } else {
            eA = 360 - e;
        }
        if (Math.abs(eA) < Math.abs(e)) return eA;
        else return e;
    }

}
