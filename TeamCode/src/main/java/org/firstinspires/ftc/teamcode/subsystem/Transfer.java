package org.firstinspires.ftc.teamcode.subsystem;


import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.event.EventBus;

@Config
public class Transfer implements Subsystem {
    public static double POWER_IN = .75;
    public static double POWER_OUT = -1;

    private final Servo servo;


    public static double OPEN = 0.63;
    public static double CLOSE = 0.2;

    int count = 0;


    public enum STATES {IDLE, IN, OUT, SHOOT}

    STATES state = STATES.IDLE;

    public final DcMotorEx motor;

    //private final EventBus eventBus;

    public Transfer(HardwareMap hardwareMap) {

        motor = hardwareMap.get(DcMotorEx.class, "transfer");
        servo = hardwareMap.get(Servo.class, "transfer_servo");

    }


    public Transfer(HardwareMap hardwareMap, EventBus eventBus) {
        // this.eventBus = eventBus;
        motor = hardwareMap.get(DcMotorEx.class, "transfer");
        servo = hardwareMap.get(Servo.class, "transfer_servo");

    }

    @Override
    public void init() {
        motor.setDirection(DcMotorSimple.Direction.FORWARD);
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        closeServo();

        setState(STATES.IDLE);
    }

    public void setState(STATES state) {
        this.state = state;
    }

    public void update() {
        switch (state) {
            case IDLE:
                motor.setPower(0);
                setServoPose(CLOSE);
                break;
            case IN:
                motor.setPower(POWER_IN);
                setServoPose(CLOSE);
                break;
            case OUT:
                motor.setPower(POWER_OUT);
                setServoPose(CLOSE);
                break;
            case SHOOT:
                motor.setPower(POWER_IN);
                setServoPose(OPEN);
                break;
        }
    }

    @Override
    public void stop() {
        setState(STATES.IDLE);
        motor.setPower(0);
        closeServo();
    }

    public void closeServo() {
        servo.setPosition(CLOSE);
    }

    public void openServo() {
        servo.setPosition(OPEN);
    }

    public void setServoPose(double pos) {
        servo.setPosition(pos);
    }

    public double getServoPos() {
        return servo.getPosition();
    }

    public void setPowerIn() {
        motor.setPower(POWER_IN);
    }
    public void increaseCount() {
        count++;
    }
    public void decreaseCount() {
        count--;
    }
    public int getCount() {
        return count;
    }
}
