package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.components.Turret;
import org.firstinspires.ftc.teamcode.components.VisionController;
import org.firstinspires.ftc.teamcode.core.Robot;
import org.firstinspires.ftc.teamcode.core.RobotContext;
import org.firstinspires.ftc.teamcode.drive.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.hardware.Hub;
import org.firstinspires.ftc.teamcode.hardware.SmartLimelight3A;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.hardware.SmartServo;
import org.firstinspires.ftc.teamcode.utilities.Pose;


public abstract class ChipBase extends Robot {
    Follower follower;
    SmartServo cameraServo;
    VisionController visionController;
    SmartLimelight3A limelight;
    Turret turret;

    protected ChipBase(RobotContext context) {
        super(context);

        Hub ch = hardware().controlHub(), xh = hardware().expansionHub();

        follower = Constants.create(hardwareMap());
        cameraServo = hardware().controlHub().servo(Constants.cameraServo);
        visionController = new VisionController(hardware().limelight("limelight"), cameraServo);

        turret = new Turret(xh.motor(Constants.yawMotor), ch.servo(Constants.pitchServo), this::getPose);
    }

    @Override public void update() { follower.update(); }
    @Override public Pose getPose() { return Pose.fromPedro(follower.pose()); }
    @Override public void setPose(Pose pose) { follower.setPose(pose.toPedro()); }


//    // Hardware
//    protected
//    protected
//    protected GoBildaLEDIndicator statusLED;
//    protected SmartServo cameraServo;
//
//    // Subsystems
//    protected Turret turret;
//    protected AimController aimController;
//    protected Follower follower;
//
//
//    // Utilities
//    protected AllianceColor allianceColor;
//
//    @Override
//    protected void onInitialize() {
//        super.onInitialize();
//
//        Hub ch = hardware.getControlHub(), xh = hardware.getExpansionHub();
//
//        MatchStorage.MatchState state = MatchStorage.loadState();
//
//        // Hardware
//        try {
//            pitchServo = ch.getServo(Constants.pitchServo);
//        } catch (Exception e) {
//            prettyTelem.error("Pitch Servo failed to initialize with message: " + e.getMessage());
//        }
//
//        try {
//            limelight = hardware.getLimelight("limelight");
//            limelight.start();
//            cameraServo = ch.getServo(Constants.cameraServo);
//            visionController = new VisionController(limelight, cameraServo);
//        } catch (Exception e) {
//            prettyTelem.error("Limelight camera/servo failed to initialize with message: " + e.getMessage());
//        }
//
//        try {
//            statusLED = new GoBildaLEDIndicator(ch.getServo(Constants.statusLED));
//            statusLED.setColor(GoBildaLEDIndicator.IndicatorColor.YELLOW);
//        } catch (Exception e) {
//            prettyTelem.error("Status LED failed to initialize with message: " + e.getMessage());
//        }
//
//        // Subsystems
//        try {
//            yawMotor = xh.getMotor(Constants.yawMotor);
//            turret = new Turret(yawMotor);
//            turret.reset();
//        } catch (Exception e) {
//            prettyTelem.error("Turret subsystem failed with message: " + e.getMessage());
//        }
//
//        try {
//            aimController = new AimController(turret, pitchServo);
//        } catch (Exception e) {
//            prettyTelem.error("Aim Controller subsystem failed with message: " + e.getMessage());
//        }
//
//        try {
//            follower = Constants.create(hardwareMap);
//            if (!isAuto() && System.nanoTime() - state.timestamp <= 30 * 1_000_000_000L && state.loadCount <= 1) {
//                follower.setPose(new Pose(state.robotX, state.robotY, state.robotHeading));
//                turret.reset(state.turretYaw);
//                prettyTelem.info("Loaded State");
//            } else {
//                follower.setPose(startPose());
//                prettyTelem.info("Did not load state");
//            }
//        } catch (Exception e) {
//            prettyTelem.error("Follower subsystem failed to initialize with message: " + e.getMessage());
//        }
//
//        // Utilities
//        allianceColor = initialAllianceColor();
//    }
//
//    protected abstract Pose startPose();
//
//    protected abstract boolean isAuto();
//
//    protected abstract AllianceColor initialAllianceColor();
//
//    @Override
//    protected void onRun() {
//        super.onRun();
//
//        statusLED.setColor(GoBildaLEDIndicator.IndicatorColor.GREEN);
//    }
//
//    private long tickCounter = 0;
//
//    @Override
//    protected void onTick() {
//        super.onTick();
//        tickCounter++;
//
//        if (isAuto() && tickCounter % 20 == 0) {
//            Pose currentPose = follower.pose();
//
//            MatchStorage.saveState(
//                    currentPose.x(),
//                    currentPose.y(),
//                    currentPose.heading(),
//                    turret.getCurrentPosition(),
//                    System.nanoTime(),
//                    allianceColor,
//                    0
//            );
//        }
//
//        visionController.update();
//        follower.update();
//    }
}
