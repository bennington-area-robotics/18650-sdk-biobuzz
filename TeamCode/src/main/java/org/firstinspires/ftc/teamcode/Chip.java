package org.firstinspires.ftc.teamcode;

import dev.cjomaa.hww.core.MatchStateConfig;
import org.firstinspires.ftc.teamcode.components.Turret;
import org.firstinspires.ftc.teamcode.components.VisionController;
import dev.cjomaa.hww.core.PedroRobot;
import dev.cjomaa.hww.core.RobotContext;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import dev.cjomaa.hww.hardware.Hub;
import dev.cjomaa.hww.hardware.SmartServo;
import dev.cjomaa.hww.utilities.FieldSymmetry;


public class Chip extends PedroRobot {
    public SmartServo cameraServo;
    public VisionController visionController;
    public Turret turret;

    public static final MatchStateConfig<Chip> MATCH =
            MatchStateConfig.builder(Chip.class)
                    .pose()
                    .position("Yaw Motor", (chip) -> chip.turret.getTurretControl())
                    .build();

    protected Chip(RobotContext context) {
        super(context, Constants::create);

        Hub ch = hardware().controlHub(), xh = hardware().expansionHub();

        cameraServo = hardware().controlHub().servo(Constants.cameraServo);
        visionController = new VisionController(hardware().limelight("limelight"), cameraServo);

        turret = new Turret(xh.motor(Constants.yawMotor), ch.servo(Constants.pitchServo), this::getPose, this::getAlliance);
    }

    @Override
    protected FieldSymmetry fieldSymmetry() {
        return FieldSymmetry.ROTATIONAL;
    }

    @Override
    protected double redDriverHeading() {
        return 270;
    }
}
