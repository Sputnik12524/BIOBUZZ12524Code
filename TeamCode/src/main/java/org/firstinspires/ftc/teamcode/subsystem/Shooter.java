package org.firstinspires.ftc.teamcode.subsystem;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.event.EventBus;
import org.firstinspires.ftc.teamcode.event.RobotEvent;
import org.firstinspires.ftc.teamcode.event.events.ShootPollenEvent;

@Config
public class Shooter implements Subsystem {

    public enum ShooterStates {IDLE, SHOOTING_POWER, SHOOTING_VELO}

    public final DcMotorEx shooterRight;
    public final Servo angleAdjuster;
    public static double DELTA_VELO = 5;
    public static double NORMAL_VELO = 49.5;

    VoltageSensor batteryVoltage;

    public static double targetVelo = 0;
    public static double adjPose = 0.2; // max 0.285
    public static double POWER = 0.725;
    public static double VELOCITY = 49.5;
    public static double DELTA_VELOCITY = 4;
    final double TICKS_PER_REV = 28;
    double RPS = 50;
    double GEAR_RATIO = 1;

    public static double POS_MAX = 0.54;
    public static double POS_MIN = 0.17;
    HardwareMap hardwareMap;

    public static PIDFCoefficients pidfCoefficients = new PIDFCoefficients(7, 0, 8, 15.5);

    public ShooterStates state = ShooterStates.IDLE;
    EventBus eventBus;

    public Shooter(HardwareMap hardwareMap, EventBus eventBus) {
        this.eventBus = eventBus;
        shooterRight = hardwareMap.get(DcMotorEx.class, "shooterUp");
        angleAdjuster = hardwareMap.get(Servo.class, "adjuster");

        batteryVoltage = hardwareMap.voltageSensor.iterator().next();
        this.hardwareMap = hardwareMap;
    }

    public Shooter(HardwareMap hardwareMap) {
        shooterRight = hardwareMap.get(DcMotorEx.class, "shooterUp");
        angleAdjuster = hardwareMap.get(Servo.class, "adjuster");

        batteryVoltage = hardwareMap.voltageSensor.iterator().next();
        shooterRight.setDirection(DcMotorSimple.Direction.REVERSE);
        this.hardwareMap = hardwareMap;
    }

    @Override
    public void init() {
        shooterRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooterRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        setPIDFCoefficients(shooterRight, pidfCoefficients);

        setState(ShooterStates.IDLE);
    }

    public void setState(ShooterStates state) {
        this.state = state;
    }

    @Override
    public void update() {
        switch (state) {
            case IDLE:
                setTargetVelo(0);
                setPower(0);
                setAdjusterPose(adjPose);
                break;
            case SHOOTING_POWER:
                setPower(POWER);
                setAdjusterPose(adjPose);
                break;
            case SHOOTING_VELO:
                if (shotPollens()) {
                    eventBus.publish(new ShootPollenEvent());
                }
                batteryVoltage = hardwareMap.voltageSensor.iterator().next();
                setPIDFCoefficients(shooterRight, pidfCoefficients);
                setTargetVelo(VELOCITY);
                shootByVelo();
                setAdjusterPose(adjPose);
                break;
        }
    }


    @Override
    public void stop() {
        setState(ShooterStates.IDLE);
    }

    public void setPIDFCoefficients(DcMotorEx motor, PIDFCoefficients coefficients) {
        motor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(
                coefficients.p, coefficients.i, coefficients.d, coefficients.f * 12 / batteryVoltage.getVoltage())
        );
    }

    public void setAdjusterPose(double pose) {
        angleAdjuster.setPosition(pose);
    }

    public void setPower(double power) {
        shooterRight.setPower(power);
    }

    public void setTargetVelo(double newTarget) {
        targetVelo = newTarget;
    }

    public void shootByVelo() {
        shooterRight.setVelocity(convertRPStoTPS(targetVelo));
    }

    public double getVelocityUpper() {
        return convertTicksToRPS(shooterRight.getVelocity());
    }

    public double getPower() {
        return shooterRight.getPower();
    }

    public ShooterStates getState() {
        return state;
    }

    public double getAdjusterPose() {
        return angleAdjuster.getPosition();
    }

    public double convertRPStoTPS(double rps) {
        return rps * TICKS_PER_REV;
    }

    public double convertTicksToRPS(double ticks_per_rev) {
        return ticks_per_rev / TICKS_PER_REV;
    }

    public boolean isSpinUp() {
        if (convertTicksToRPS(shooterRight.getVelocity()) > targetVelo - DELTA_VELOCITY || convertTicksToRPS(shooterRight.getVelocity()) < targetVelo + DELTA_VELOCITY) {
            return true;
        } else {
            return false;
        }
    }
    public boolean shotPollens() {
        return NORMAL_VELO - convertTicksToRPS(shooterRight.getVelocity()) >= DELTA_VELO;
    }
}