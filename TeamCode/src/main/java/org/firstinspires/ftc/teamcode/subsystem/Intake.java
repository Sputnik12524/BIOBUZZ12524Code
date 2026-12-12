package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.event.EventBus;


public class Intake implements Subsystem {
    public static enum Power {
        IN, OUT, STOP
    }

    private final double POWER_IN = 1;
    private final double POWER_OUT = -1;
    public static double POSITION_UPPER = 0;
    public static double POSITION_LOWER = 1;

    public enum STATES {IDLE, IN, OUT, IN_FLOWERS}

    STATES state = STATES.IDLE;

    private final DcMotorEx intake;
    private Servo servo;
    EventBus eventBus;

    public Intake(HardwareMap hardwareMap, EventBus eventBus) {
        this.eventBus = eventBus;
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        servo = hardwareMap.get(Servo.class, "intakeServo");
    }

    public Intake(HardwareMap hardwareMap) {
        //this.eventBus = eventBus;
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        servo = hardwareMap.get(Servo.class, "intakeServo");
    }

    public void init() {
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        setState(STATES.IDLE);
    }

    public void setServoRampampamPose(double position) {
        servo.setPosition(position);
    }

    public void stop() {
        setState(STATES.IDLE);
    }

    public void setState(STATES state) {
        this.state = state;
    }

    public void update() {
        switch (state) {
            case IDLE:
                intake.setPower(0);
                setServoRampampamPose(POSITION_UPPER);
                break;
            case IN:
                intake.setPower(POWER_IN);
                setServoRampampamPose(POSITION_UPPER);
                break;
            case OUT:
                intake.setPower(POWER_OUT);
                break;
            case IN_FLOWERS:
                intake.setPower(POWER_IN);
                setServoRampampamPose(POSITION_LOWER);
                break;

        }
    }

    public void lowerServo() {
        servo.setPosition(POSITION_LOWER);
    }
    public void catchServo(){
        servo.setPosition(POSITION_UPPER);
    }

    public void gradIntake(Power power) {
        switch (power) {
            case IN:
                intake.setPower(1);
                break;
            case OUT:
                intake.setPower(-1);
                break;
            case STOP:
                intake.setPower(0);
        }
        intake.setPower(0);
    }

}
