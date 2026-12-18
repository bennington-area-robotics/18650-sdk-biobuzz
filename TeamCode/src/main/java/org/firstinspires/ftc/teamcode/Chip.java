package org.firstinspires.ftc.teamcode;

import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.commands.Commands;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.core.MatchStateConfig;
import dev.cjomaa.hww.core.PedroRobot;
import dev.cjomaa.hww.core.RobotContext;
import dev.cjomaa.hww.hardware.*;
import dev.cjomaa.hww.hardware.controllers.Feedforward;
import dev.cjomaa.hww.hardware.controllers.PID;
import dev.cjomaa.hww.hardware.controllers.VelocityPID;
import dev.cjomaa.hww.hardware.gobilda.GoBilda;
import dev.cjomaa.hww.utilities.FieldSymmetry;
import dev.cjomaa.hww.utilities.Pose;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import static dev.cjomaa.hww.core.Alliance.BLUE;


public class Chip extends PedroRobot {
    public SmartServo cameraServo;
    public SmartMotor collectorMotor;
    public SmartServo fireGate;
    public VelocityControl launcherControl;
    public SmartServo flowerRamp;
    //public VisionController visionController;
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
        //visionController = new VisionController(hardware().limelight("limelight"), cameraServo);

        turret = new Turret(xh.motor(Constants.yawMotor), ch.servo(Constants.pitchServo));

        flowerRamp = xh.servo(Constants.flowerRamp);

        launcherControl = xh.motor(Constants.launchMotor).velocityControl()
                .unitsPerTick(GoBilda.yellowJacket(6000).rpmPerTick())
                .controller(VelocityPID.builder()
                        .kP(0.00015)
                        .kV(0.0006667)
                        .kS(0.02)
                        .build()
                )
                .tolerance(100)
                .build();

        collectorMotor = xh.motor(Constants.collectorMotor);
        fireGate = xh.servo(Constants.fireGate);
    }

    public Command manualIntake = Command.build()
            .onStart(() -> collectorMotor.setPower(0.5))
            .onEnd(interrupted -> collectorMotor.setPower(0))
            .requires(collectorMotor);

    public Command manualOuttake = Command.build()
            .onStart(() -> collectorMotor.setPower(-0.5))
            .onEnd(interrupted -> collectorMotor.setPower(0))
            .requires(collectorMotor);

    public Command fireCommand = Commands.sequence(
            launcherControl.spinUpTo(1500),
            Commands.run(() -> {
                collectorMotor.setPower(1);
                fireGate.setPosition(1); // Open
            }).requires(collectorMotor),
            Commands.waitSeconds(2),
            Commands.run(() -> {
                collectorMotor.setPower(0);
                fireGate.setPosition(0); // Close
            })
    );

    protected Pose getTargetHive(Pose currentPose, Alliance allianceColor) {
        Pose negRedHive = new Pose(-22, 14),
                posRedHive = new Pose(22, 14),
                negBlueHive = new Pose(-22, -14),
                posBlueHive = new Pose(22, -14);

        if (currentPose.x() > 0) {
            return allianceColor == BLUE? posBlueHive : posRedHive;
        } else {
            return allianceColor == BLUE ? negBlueHive : negRedHive;
        }
    }


    @Override
    protected FieldSymmetry fieldSymmetry() {
        return FieldSymmetry.ROTATIONAL;
    }

    @Override
    protected double redDriverHeading() {
        return 270;
    }

    public class Turret {
        PositionControl turretControl;
        SmartServo servo;

        private final float kP = 0.01f, kI = 0, kD = 0.02f, kF = 0;
        private final double minAngle = -360;
        private final double maxAngle = 360;



        public Turret(SmartMotor yawMotor, SmartServo servo) {
            if (yawMotor == null) {
                throw new IllegalArgumentException("yawMotor must not be null");
            }

            yawMotor.resetEncoder();

            this.servo = servo;

            this.turretControl = yawMotor.positionControl()
                    .unitsPerTick(GoBilda.yellowJacket(312)
                            .gearbox(2.75)
                            .degreesPerTick())
                    .controller(PID.builder()
                            .kP(kP)
                            .kI(kI)
                            .kD(kD)
                            .feedforward(Feedforward.constant(kF))
                            .build()
                    )
                    .tolerance(1)
                    .travel(Travel.wrapped(minAngle, maxAngle))
                    .build();
        }

        public boolean isBusy() {
            return turretControl.isBusy();
        }

        public PositionControl getTurretControl() {
            return turretControl;
        }

        public Command autoAim() {
            return Command.build().onUpdate(() -> {
                Pose currentPose = getPose();
                Pose targetPose = getTargetHive(currentPose, getAlliance());

                double bearing = targetPose.bearingTo(currentPose);
                double distance = targetPose.distanceTo2D(currentPose);

                double pitch = Math.toDegrees(Math.atan2(60,distance));

                float degreesPerPitch = 270;
                servo.setPosition(0.5 + pitch/degreesPerPitch);
                turretControl.setTarget(bearing);
            }).requires(this);
        }
    }
}
