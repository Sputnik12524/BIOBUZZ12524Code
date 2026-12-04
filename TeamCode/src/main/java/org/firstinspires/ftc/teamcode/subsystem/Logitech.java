package org.firstinspires.ftc.teamcode.subsystem;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.hardware.camera.BuiltinCameraDirection;
import org.firstinspires.ftc.robotcore.external.hardware.camera.CameraCompatibilityManager;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Logitech implements Subsystem {

    public boolean USE_WEBCAM = true;

    public Size frameSize = new Size(640, 480);
    public double[] lensIntrinsics = {822.317, 822.317, 319.495, 242.502};

    static final int VENDOR_ID_SUNPLUS_INNOVATION_TECHNOLOGY = 0x1BCF;
    static final int PRODUCT_ID_ARDUCAM_OV5648 = 0x284C;

    enum CameraStates {
        INIT, STOP_STREAMING, STREAMING
    }

    CameraStates currentState = CameraStates.INIT;

    AprilTagProcessor aprilTag;
    VisionPortal visionPortal;

    ElapsedTime timer;

    public Logitech(HardwareMap hardwareMap) {
        aprilTag = new AprilTagProcessor.Builder()

                .setDrawAxes(true) //enable 3d axes in the april tag
                .setDrawTagOutline(true) //colorful fram on the camera stream
                .setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11) //FTC Tags family is 36h11
                .setTagLibrary(AprilTagGameDatabase.getBioBuzzTagLibrary())
                .setOutputUnits(DistanceUnit.CM, AngleUnit.DEGREES)
                .setDrawCubeProjection(true)

                .setLensIntrinsics(lensIntrinsics[0], lensIntrinsics[1], lensIntrinsics[2], lensIntrinsics[3]) //C270 Logitech 640x480

                .build();

        aprilTag.setDecimation(3);

        VisionPortal.Builder builder = new VisionPortal.Builder(); //created a vision portal

        if (USE_WEBCAM) builder.setCamera(hardwareMap.get(WebcamName.class, "logitech"));
        else builder.setCamera(BuiltinCameraDirection.BACK);

        builder.setCameraResolution(frameSize);
        builder.enableLiveView(true);
        builder.setStreamFormat(VisionPortal.StreamFormat.YUY2);
        builder.setAutoStopLiveView(true);

        builder.addProcessor(aprilTag);

        visionPortal = builder.build();
        timer = new ElapsedTime();

        timer.reset();
    }

    @Override
    public void init() {
        setState(CameraStates.INIT);
    }

    @Override
    public void update() {
        switch (currentState) {
            case INIT:
                CameraCompatibilityManager.getInstance()
                        .addQuirk(
                                VENDOR_ID_SUNPLUS_INNOVATION_TECHNOLOGY,
                                PRODUCT_ID_ARDUCAM_OV5648,
                                CameraCompatibilityManager.Quirk.AVOID_LIB_USB_RESET_DEVICE);
                visionPortal.setProcessorEnabled(aprilTag, true); // to disable or enable visionPortal at any time
                break;
            case STREAMING:
                if (timer.milliseconds() >= 20) getDataFromTag();
                timer.reset();
                break;
            case STOP_STREAMING:
                visionPortal.close();
                break;
        }

    }

    @Override
    public void stop() {
        setState(CameraStates.STOP_STREAMING);
    }

    public void setState(CameraStates newState) {
        currentState = newState;
    }
    public Map<String, Double> getDataFromTag(){
        Map<String, Double> tagsResult = Collections.emptyMap();
        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
        for (AprilTagDetection detection : currentDetections) {
            if (detection instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection singleDet = (AprilTagSingleDetection) detection;

                if (singleDet.metadata != null) {
                    tagsResult.put("ID", (double) ((AprilTagSingleDetection) detection).id);
                    tagsResult.put("X", ((AprilTagSingleDetection) detection).ftcPose.x);
                    tagsResult.put("Y", ((AprilTagSingleDetection) detection).ftcPose.y);
                    tagsResult.put("Z", ((AprilTagSingleDetection) detection).ftcPose.z);

                    tagsResult.put("P", ((AprilTagSingleDetection) detection).ftcPose.pitch);
                    tagsResult.put("R", ((AprilTagSingleDetection) detection).ftcPose.roll);
                    tagsResult.put("Y", ((AprilTagSingleDetection) detection).ftcPose.yaw);
                } else {
                    tagsResult.put("ID", (double) singleDet.id);
                    tagsResult.put("Center X", singleDet.center.x);
                    tagsResult.put("Center Y", singleDet.center.y);
                }
            } else {
                AprilTagClusterDetection clusterDet = (AprilTagClusterDetection) detection;
                tagsResult.put("Percent tags found", (double) clusterDet.percentClusterFound);

                tagsResult.put("X", ((AprilTagSingleDetection) detection).ftcPose.x);
                tagsResult.put("Y", ((AprilTagSingleDetection) detection).ftcPose.y);
                tagsResult.put("Z", ((AprilTagSingleDetection) detection).ftcPose.z);

                tagsResult.put("P", ((AprilTagSingleDetection) detection).ftcPose.pitch);
                tagsResult.put("R", ((AprilTagSingleDetection) detection).ftcPose.roll);
                tagsResult.put("Y", ((AprilTagSingleDetection) detection).ftcPose.yaw);

            }
        }
        return tagsResult;
    }
}
