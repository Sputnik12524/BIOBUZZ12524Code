package org.firstinspires.ftc.teamcode.subsystem;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.event.EventBus;
import org.firstinspires.ftc.teamcode.event.events.IntakePollenEvent;

@Config
public class Intake implements Subsystem {
    public enum Power {
        IN, OUT, STOP
    }

    private final double POWER_IN = 1;
    private final double POWER_OUT = -1;
    public static double POSITION_UPPER = 0.53;
    public static double POSITION_LOWER = 0.145;
    boolean pollenWasTook = false;

    public static double DELTA_AMPS = 1;
    public static double NORMAL_AMPS = 4;

    public enum STATES {IDLE, IN, OUT, IN_FLOWER}

    STATES state = STATES.IDLE;

    private final DcMotorEx intake;
    private final Servo servo;
    EventBus eventBus;

    public Intake(HardwareMap hardwareMap, EventBus eventBus) {
        this.eventBus = eventBus;
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        servo = hardwareMap.get(Servo.class, "intakeServo");
    }

    public Intake(HardwareMap hardwareMap) {
        this.eventBus = eventBus;
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        servo = hardwareMap.get(Servo.class, "intakeServo");
    }

    public void init() {
        intake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        setState(STATES.IDLE);
        setServoPose(POSITION_UPPER);
    }


    public void setServoPose(double position) {
        servo.setPosition(position);
    }

    public double getServoPose() {
        return servo.getPosition();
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
                setServoPose(POSITION_UPPER);
                break;
            case IN:
                if(tookPollen()) {
                    eventBus.publish(new IntakePollenEvent());
                }
                setServoPose(POSITION_UPPER);
                intake.setPower(POWER_IN);
                break;
            case OUT:
                setServoPose(POSITION_UPPER);
                intake.setPower(POWER_OUT);
                break;
            case IN_FLOWER:
                if(tookPollen()) {
                    eventBus.publish(new IntakePollenEvent());
                }
                switchOnFlower();
                intake.setPower(POWER_IN);
                break;

        }
    }

    public void switchOnFlower() {
        servo.setPosition(POSITION_LOWER);
    }

    public void switchOffFlower() {
        servo.setPosition(POSITION_UPPER);
    }

    public void catchServo() {
        servo.setPosition(POSITION_UPPER);
    }

     public boolean tookPollen() {
        pollenWasTook = NORMAL_AMPS - getAmps() >= DELTA_AMPS;
        return pollenWasTook;
     }

    public void moveIntake(Power power) {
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

    public double getAmps(){
        return intake.getCurrent(CurrentUnit.AMPS);
    }
}
