package org.firstinspires.ftc.teamcode.core;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import org.firstinspires.ftc.teamcode.components.AimController;
import org.firstinspires.ftc.teamcode.components.Turret;
import org.firstinspires.ftc.teamcode.components.VisionController;
import org.firstinspires.ftc.teamcode.drive.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.hardware.Hub;
import org.firstinspires.ftc.teamcode.hardware.SmartLimelight3A;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.hardware.SmartServo;
import org.firstinspires.ftc.teamcode.hardware.gobilda.GoBildaLEDIndicator;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;
import org.firstinspires.ftc.teamcode.utilities.MatchStorage;

public abstract class ChipBase extends TeleOpCore {
    // Hardware
    protected SmartMotor yawMotor;
    protected SmartServo pitchServo;
    protected SmartLimelight3A limelight;
    protected GoBildaLEDIndicator statusLED;
    protected SmartServo cameraServo;

    // Subsystems
    protected Turret turret;
    protected AimController aimController;
    protected Follower follower;
    protected VisionController visionController;

    // Utilities
    protected AllianceColor allianceColor;

    @Override
    protected void onInitialize() {
        super.onInitialize();

        Hub ch = hardware.getControlHub(), xh = hardware.getExpansionHub();

        MatchStorage.MatchState state = MatchStorage.loadState();

        // Hardware
        try {
            pitchServo = ch.getServo(Constants.pitchServo);
        } catch (Exception e) {
            prettyTelem.error("Pitch Servo failed to initialize with message: " + e.getMessage());
        }

        try {
            limelight = hardware.getLimelight("limelight");
            limelight.start();
            cameraServo = ch.getServo(Constants.cameraServo);
            visionController = new VisionController(limelight, cameraServo);
        } catch (Exception e) {
            prettyTelem.error("Limelight camera/servo failed to initialize with message: " + e.getMessage());
        }

        try {
            statusLED = new GoBildaLEDIndicator(ch.getServo(Constants.statusLED));
            statusLED.setColor(GoBildaLEDIndicator.IndicatorColor.YELLOW);
        } catch (Exception e) {
            prettyTelem.error("Status LED failed to initialize with message: " + e.getMessage());
        }

        // Subsystems
        try {
            yawMotor = xh.getMotor(Constants.yawMotor);
            turret = new Turret(yawMotor);
            turret.reset();
        } catch (Exception e) {
            prettyTelem.error("Turret subsystem failed with message: " + e.getMessage());
        }

        try {
            aimController = new AimController(turret, pitchServo);
        } catch (Exception e) {
            prettyTelem.error("Aim Controller subsystem failed with message: " + e.getMessage());
        }

        try {
            follower = Constants.create(hardwareMap);
            if (!isAuto() && System.nanoTime() - state.timestamp <= 30 * 1_000_000_000L && state.loadCount <= 1) {
                follower.setPose(new Pose(state.robotX, state.robotY, state.robotHeading));
                turret.reset(state.turretYaw);
                prettyTelem.info("Loaded State: " + state.toString());
            } else {
                follower.setPose(startPose());
                prettyTelem.info("Did not load state: " + state.toString() + "\nnanos: " + System.nanoTime() + "\ntime offset: " + (System.nanoTime() - state.timestamp) + "\nload count: " + state.loadCount);
            }
        } catch (Exception e) {
            prettyTelem.error("Follower subsystem failed to initialize with message: " + e.getMessage());
        }

        // Utilities
        allianceColor = initialAllianceColor();
    }

    protected abstract Pose startPose();

    protected abstract boolean isAuto();

    protected abstract AllianceColor initialAllianceColor();

    @Override
    protected void onRun() {
        super.onRun();

        statusLED.setColor(GoBildaLEDIndicator.IndicatorColor.GREEN);
    }

    private long tickCounter = 0;

    @Override
    protected void onTick() {
        super.onTick();
        tickCounter++;

        if (isAuto() && tickCounter % 20 == 0) {
            Pose currentPose = follower.pose();

            MatchStorage.saveState(
                    currentPose.x(),
                    currentPose.y(),
                    currentPose.heading(),
                    turret.getCurrentPosition(),
                    System.nanoTime(),
                    allianceColor,
                    0
            );
        }

        visionController.update();
        follower.update();
    }
}
