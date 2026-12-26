package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class Pinpoint implements Subsystem{
    public enum PinpointStates {
        SETTING_POSE,
        RETURNING_POSE,
        IDLE,
        INITIALIZING
    }
    GoBildaPinpointDriver pinpoint;
    PinpointStates curState = PinpointStates.RETURNING_POSE;
    Pose2D newPose = new Pose2D(DistanceUnit.INCH, 24,24, AngleUnit.DEGREES, 0);
    public Pinpoint(HardwareMap h) {
        pinpoint = h.get(GoBildaPinpointDriver.class, "pinpoint");

        pinpoint.setOffsets(-4, -4, DistanceUnit.INCH);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
    }

    @Override
    public void init() {
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED,
                GoBildaPinpointDriver.EncoderDirection.REVERSED);
        pinpoint.resetPosAndIMU();
    }

    @Override
    public void update() {
        updatePosition();
        switch(curState) {
            case IDLE:
                break;
            case SETTING_POSE:
                setNewPosition();
                break;
            case RETURNING_POSE:
                getPosition();
                break;
        }

    }
    public void setState(PinpointStates state) {
        curState = state;
    }

    @Override
    public void stop() {
        pinpoint.resetPosAndIMU();
    }
    public void setNewPosition() {
        pinpoint.setPosition(newPose);
    }
    public void changePosition(Pose2D pose) {
        newPose = pose;
    }
    public void setStartingPose(Pose2D pose) {
        pinpoint.setPosition(pose);
    }
    public Pose2D getPosition() {
        return pinpoint.getPosition();
    }
    public void updatePosition(){
        pinpoint.update();
    }

}
