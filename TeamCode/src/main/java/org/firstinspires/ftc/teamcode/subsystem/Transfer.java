package org.firstinspires.ftc.teamcode.subsystem;


import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.event.EventBus;

@Config
public class Transfer implements Subsystem {
    public static double POWER_IN = .75;
    public static double POWER_OUT = -1;

    public static double MAX_ACCELERATION = 100;
    public static double MAX_VELOCITY = 50;

    private final Servo servo;
    public static double target_velo = 30;
    private VoltageSensor batteryVoltage;

    double prevTime = 0;
    double profileVelocity = 0;

    PIDFCoefficients pidfCoefficients = new PIDFCoefficients(7, 0, 0, 13.5);


    public static double OPEN = 0.63;
    public static double CLOSE = 0.2;

    int count = 0;


    public enum STATES {IDLE, IN, OUT, SHOOT, IN_VELO, OUT_VELO, SHOOT_VELO}

    STATES state = STATES.IDLE;

    public final DcMotorEx motor;
    HardwareMap h;
    ElapsedTime timer = new ElapsedTime();

    //private final EventBus eventBus;

    public Transfer(HardwareMap hardwareMap) {

        motor = hardwareMap.get(DcMotorEx.class, "transfer");
        servo = hardwareMap.get(Servo.class, "transfer_servo");

        batteryVoltage = hardwareMap.voltageSensor.iterator().next();
        h = hardwareMap;

        timer.reset();

    }


    public Transfer(HardwareMap hardwareMap, EventBus eventBus) {
        // this.eventBus = eventBus;
        motor = hardwareMap.get(DcMotorEx.class, "transfer");
        servo = hardwareMap.get(Servo.class, "transfer_servo");

        batteryVoltage = hardwareMap.voltageSensor.iterator().next();
        h = hardwareMap;
        timer.reset();
    }

    @Override
    public void init() {
        motor.setDirection(DcMotorSimple.Direction.FORWARD);
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        setPIDFCoefficients(motor, pidfCoefficients);
        closeServo();
        timer.reset();

        profileVelocity = 0;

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
            case IN_VELO:
                batteryVoltage = h.voltageSensor.iterator().next();
                setPIDFCoefficients(motor, pidfCoefficients);
                setTarget(target_velo);
                accelerateTrapezoidalProfile();
                //moveByVelo();
                setServoPose(CLOSE);
                break;
            case OUT_VELO:
                batteryVoltage = h.voltageSensor.iterator().next();
                setPIDFCoefficients(motor, pidfCoefficients);
                setTarget(-target_velo);
                setServoPose(CLOSE);
                accelerateTrapezoidalProfile();
                //moveByVelo();
                break;
            case SHOOT_VELO:
                batteryVoltage = h.voltageSensor.iterator().next();
                setPIDFCoefficients(motor, pidfCoefficients);
                setTarget(target_velo);
                accelerateTrapezoidalProfile();
               // moveByVelo();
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

    public void setPower(double power) {
        motor.setPower(power);
    }

    public void setPIDFCoefficients(DcMotorEx motor, PIDFCoefficients coefficients) {
        motor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(
                coefficients.p, coefficients.i, coefficients.d, coefficients.f * 12 / batteryVoltage.getVoltage())
        );
    }

    public void setTarget(double target) {
        target_velo = target;
    }

    public void moveByVelo() {
        motor.setVelocity(target_velo);
    }
    public void accelerateTrapezoidalProfile(){
        //double currentVelo = getVelo();
        double currentVelo = profileVelocity;
        double currentTime = timer.seconds();
        //double outputVelo = 0;
        //double outputAcc = 0;

        double deltaVelo = target_velo - currentVelo;
        double maxDeltaVelo = MAX_ACCELERATION*currentTime;

        if(deltaVelo > maxDeltaVelo) deltaVelo = maxDeltaVelo;
        else if (deltaVelo < - maxDeltaVelo) deltaVelo = -maxDeltaVelo;
        double outputVelo = currentVelo + deltaVelo;

//
//        double dir = 1;
//        if (target_velo - currentVelo < 0) dir = -1;

//        if (target_velo > currentVelo) {
//            outputVelo = currentVelo + dir*MAX_ACCELERATION*(currentTime);
//            // закомменчены варианты с инструкции gm0 outputVelo = currentVelo + dir*MAX_ACCELERATION*(currentTime - prevTime);
//            outputAcc = MAX_ACCELERATION;
//        } else {
//            outputVelo = target_velo;
//            outputAcc = 0;
//        }

//        if(target_velo - currentVelo <= (outputVelo*outputVelo)/(MAX_ACCELERATION*2)) {
//            outputVelo = currentVelo - dir*MAX_ACCELERATION*(currentTime);
//            //outputVelo = currentVelo - dir*MAX_ACCELERATION*(currentTime-prevTime);
//            outputAcc = -MAX_ACCELERATION;
//        }

     //   prevTime = currentTime;
        profileVelocity = outputVelo;

        motor.setVelocity(profileVelocity);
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
    public double getVelo(){
        return motor.getVelocity();
    }
}
