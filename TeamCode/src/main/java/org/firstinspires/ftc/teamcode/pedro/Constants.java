package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static int
        statusLED = 1,
        cameraServo = 2,
        pitchServo = 0,
        yawMotor = 2,
        launchMotor = 3,
        feederMotor = 1,
        collectorMotor = 0;

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(6.874897874246432);
        c.yPodOffset.set(-7.139421598179134);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("LFront");
        c.frontRightName.set("RFront");
        c.backLeftName.set("LRear");
        c.backRightName.set("RRear");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.22046395953210746);
                Controller secondaryTranslationalForward = Controller.proportional(0.08145554214162067);
                Controller primaryTranslationalLateral = Controller.proportional(0.3040406705551142);
                Controller secondaryTranslationalLateral = Controller.proportional(0.11233490365377347);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.018361297243896076));
                c.brake.set(Controller.proportionalFeedforward(0.015607102657311665));

                c.headingFeedback.set(Controller.proportional(3.4903595707590664));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05230691473948923, 0.0014596302283910944));

                c.linearBrakeCoefficients.set(Matrix.diag(0.07525959834696419, 0.06359009290648646));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0010202874328632818, 0.0011653080245021797));

                c.maxAchievableForwardVelocity.set(57.99209152016501);
                c.maxAchievableStrafeVelocity.set(47.188090202235585);
                c.naturalForwardDeceleration.set(35.87007494143016);
                c.naturalStrafeDeceleration.set(63.91772893365836);
            }
    );



    public static Follower create(HardwareMap h) {
        return new Follower(new PinpointLocalizer(h, localizerConfig), new Mecanum(h, drivetrainConfig), new Foresight(foresightConfig));
    }
}