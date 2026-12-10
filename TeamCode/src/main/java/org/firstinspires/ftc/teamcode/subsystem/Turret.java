package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Turret implements Subsystem {

    final CRServo ttServoL;
    final CRServo ttServoR;
    final AnalogInput enc;
    final DigitalChannel magneticSensor;
    public enum STATES {MOVING_BY_LOCALIZATION_IN_LIMIT, MOVING_BY_LOCALIZATION_WITHOUT_LIMIT, STOP}
    STATES state = STATES.MOVING_BY_LOCALIZATION_IN_LIMIT;

    double target = 0;
    double error = 0;
    public static double kP = 0.001;

    public static double V_MIN = 0;
    public static double V_MAX = 3.3; //Надо подобрать/затестить через getVoltage

    public static double DEG_TURRET_LEFTMOST = 0;
    public static double DEG_TURRET_RIGHTMOST = 359;

    public static double DEG_SERVO_MIN = 0;
    public static double DEG_SERVO_MAX = 350;

    public static double POS_SERVO_MIN = 0;
    public static double POS_SERVO_MAX = 1;


    public static double GEAR_CONNECT = 142.0 /43;


    boolean limitState = false;

    public Turret(HardwareMap hardwareMap) {
        ttServoL = hardwareMap.get(CRServo.class, "turretL");
        ttServoR = hardwareMap.get(CRServo.class, "turretR");
        enc = hardwareMap.get(AnalogInput.class, "encoderAxon");
        magneticSensor = hardwareMap.get(DigitalChannel.class, "magneticSensor");
    }

    public void init() {
        turnByTarget(0);
        setState(STATES.MOVING_BY_LOCALIZATION_IN_LIMIT);
    }

    public void setState(STATES state) {
        this.state = state;
    }

    public void update() {
        switch (state) {
            case MOVING_BY_LOCALIZATION_IN_LIMIT:
                error = target - getCurrentTurretDeg();
                double power = error*kP;

                turnInLimit(power);
                break;
            case MOVING_BY_LOCALIZATION_WITHOUT_LIMIT:
                error = findNearestError(target - getCurrentTurretDeg());
                turnWithoutLimit(error*kP);
                break;
            case STOP:
                ttServoL.setPower(0);
                ttServoR.setPower(0);
                break;
        }
    }

    public void stop() {
        setState(STATES.STOP);
    }

    public void turnByTarget(double target) {
        this.target = target;
    }
    public double convertServoPosToTurretDeg(double servoPos) {
        return (servoPos/POS_SERVO_MAX*DEG_SERVO_MAX)*(GEAR_CONNECT);
    }
    public void turnInLimit(double power) {
        double pos = getCurrentTurretDeg();
        if (pos <= DEG_TURRET_LEFTMOST) {
            ttServoL.setPower(0);
            ttServoR.setPower(0);
            limitState = true;
        } else if (pos >= DEG_TURRET_RIGHTMOST) {
            ttServoL.setPower(0);
            ttServoR.setPower(0);
            limitState = true;
        } else {
            ttServoL.setPower(power);
            ttServoR.setPower(power);
            limitState = false;
        }
    }
    public void turnWithoutLimit(double power) {
        ttServoL.setPower(power);
        ttServoR.setPower(power);
        
    }

    public double angleNormalisingInLimit(double targetNew) {
        double normTarget = targetNew;
        if (targetNew < DEG_TURRET_RIGHTMOST) {
            normTarget = targetNew + 360;
        } else if (targetNew > DEG_TURRET_LEFTMOST) {
            normTarget = targetNew - 360;
        }
        return normTarget;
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

    public boolean inLimit() {
        return limitState;
    }
    public double getCurrentTurretDeg() {
        return (((enc.getVoltage() / V_MAX) / POS_SERVO_MAX) * DEG_SERVO_MAX) * GEAR_CONNECT;
    }
    public double getCurrentPosServo() {
        return (((enc.getVoltage() / enc.getMaxVoltage()) / POS_SERVO_MAX));
    }

}
