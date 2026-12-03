package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.core.ChipBase;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.hardware.controllers.PID;
import org.firstinspires.ftc.teamcode.hardware.limelight.ColorTarget;
import org.firstinspires.ftc.teamcode.hardware.limelight.LimelightTarget;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@TeleOp(name = "0 - Basic Vision Test")
public class BasicVisionTest extends ChipBase {

    @Override
    protected Pose startPose() {
        return new Pose(0,0,0);
    }

    @Override
    protected boolean isAuto() {
        return false;
    }

    @Override
    protected AllianceColor initialAllianceColor() {
        return AllianceColor.BLUE;
    }

    private final float kP = 0.01f, kI = 0, kD = 0.02f, kF = 0;

    PID aimPID;

    private double targetPosition = 0;

    private double currentPosition;

    private double angleOffset = 0;

    @Override
    protected void onRun() {
        super.onRun();

        limelight.switchPipeline(1);

        prettyTelem.addData("limelight results", this::biggestBlobString);
        prettyTelem.addData("error", () -> aimPID.result());

        aimPID = PID.builder()
                .setKP(() -> kP)
                .setKI(() -> kI)
                .setKD(() -> kD)
                .setKF(() -> kF)
                .setTolerance(1)
                .setDirectionalKF(true)
                .build();
    }

    @Override
    protected void onTick() {
        super.onTick();
        driveToBlob(getBiggestBlob());
    }

    @Override
    protected void checkGamepads(SmartGamepad gamepad1, SmartGamepad gamepad2) {

    }


    public void setTargetPosition(double degrees) {
        targetPosition = Math.toRadians(degrees);
    }

    private void driveToBlob(ColorTarget target) {
        currentPosition = follower.pose().heading();
        aimPID.calcPosition(targetPosition, currentPosition);
    }

    private ColorTarget getBiggestBlob() {
        List<ColorTarget> colorTargets = new ArrayList<>(limelight.getResult().getColorTargets());

        colorTargets.sort(Comparator.comparingDouble(LimelightTarget::getTa));

        if (!colorTargets.isEmpty()) {
            return colorTargets.get(0);
        } else {
            return null;
        }
    }

    private String biggestBlobString() {
        return getBiggestBlob() == null ? "No detections" : getBiggestBlob().toString();
    }
}
