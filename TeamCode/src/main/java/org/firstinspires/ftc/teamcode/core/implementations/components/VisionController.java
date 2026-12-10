package org.firstinspires.ftc.teamcode.core.implementations.components;

import org.firstinspires.ftc.teamcode.hardware.SmartLimelight3A;
import org.firstinspires.ftc.teamcode.hardware.SmartServo;
import org.firstinspires.ftc.teamcode.hardware.limelight.LimelightResult;

public class VisionController {
    private final SmartLimelight3A limelight;
    private final SmartServo cameraServo;

    private CameraState state = CameraState.BALL_MODE;

    private final static int degreesPerServoPos = 180;


    public VisionController(SmartLimelight3A limelight, SmartServo cameraServo) {
        this.limelight = limelight;
        this.cameraServo = cameraServo;
    }


    public void findBalls() {
        state = CameraState.BALL_MODE;
    }

    public void idle() {
        state = CameraState.IDLE_MODE;
    }

    public void checkHives() {
        state = CameraState.HIVE_MODE;
    }

    public CameraState getMode() {
        return state;
    }


    public LimelightResult getBallResult() {
        return limelight.getResult();
    }

//    public boolean isAudienceHiveUp() {
//
//    }


    public void update() {
        if (state == CameraState.BALL_MODE) {
            setPitch(0);
        }
        if (state == CameraState.HIVE_MODE) {
            setPitch(75);
        }
    }

    private void setPitch(double degrees) {
        cameraServo.setPosition(degrees/degreesPerServoPos);
    }

    public enum CameraState {
        HIVE_MODE,
        BALL_MODE,
        IDLE_MODE
    }
}
