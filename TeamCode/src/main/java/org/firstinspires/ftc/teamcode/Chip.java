package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.commands.Commands;
import dev.cjomaa.hww.commands.IfBusy;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.core.MatchStateConfig;
import dev.cjomaa.hww.core.PedroRobot;
import dev.cjomaa.hww.core.RobotContext;
import dev.cjomaa.hww.hardware.*;
import dev.cjomaa.hww.hardware.controllers.Feedforward;
import dev.cjomaa.hww.hardware.controllers.PID;
import dev.cjomaa.hww.hardware.controllers.VelocityPID;
import dev.cjomaa.hww.hardware.gobilda.GoBilda;
import dev.cjomaa.hww.hardware.rev.Rev;
import dev.cjomaa.hww.utilities.Direction;
import dev.cjomaa.hww.utilities.FieldSymmetry;
import dev.cjomaa.hww.utilities.Pose;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import static dev.cjomaa.hww.core.Alliance.BLUE;


public class Chip extends PedroRobot {
    public SmartMotor feederMotor;
    public SmartMotor collectorMotor;
    //public SmartServo fireGate;
    public VelocityControl launcherControl;
    //public SmartServo flowerRamp;
    //public VisionController visionController;
    public Turret turret;

    public boolean autoAimToggle = true;

    public static final MatchStateConfig<Chip> MATCH =
            MatchStateConfig.builder(Chip.class)
                    .pose()
                    .position("Yaw Motor", (chip) -> chip.turret.getTurretControl())
                    .build();

    protected Chip(RobotContext context) {
        super(context, Constants::create);

        Hub ch = hardware().controlHub(), xh = hardware().expansionHub();

        //cameraServo = hardware().controlHub().servo(Constants.cameraServo);
        //visionController = new VisionController(hardware().limelight("limelight"), cameraServo);

        turret = new Turret(xh.motor(Constants.yawMotor), ch.servo(Constants.pitchServo));

        feederMotor = xh.motor(Constants.feederMotor);

        launcherControl = xh.motor(Constants.launchMotor).velocityControl()
                .unitsPerTick(GoBilda.yellowJacket(6000).rpmPerTick())
                .controller(VelocityPID.builder()
                        .kP(0.0001)
                        .kV(0.00023)
                        .kS(0.02)
                        .build()
                )
                .referenceVoltage(12.17)
                .tolerance(200)
                .build();

        collectorMotor = xh.motor(Constants.collectorMotor);
        collectorMotor.setDirection(Direction.REVERSE);

        fireCommand = Commands.sequence(
                launcherControl.spinUpTo(4000),
                Commands.instant(() -> {
                    display().log.info("Firing");
                    collectorMotor.setPower(1);
                    feederMotor.setPower(1);
                }).requires(collectorMotor),
                Commands.waitSeconds(2),
                Commands.instant(() -> {
                    collectorMotor.setPower(0);
                    feederMotor.setPower(0);
                    launcherControl.stop();
                })
        ).ifBusy(IfBusy.SKIP);
        resetTurretCommand = Commands.instant(() -> {
            turret.resetEncoder();
        });
        manualOuttake = Command.build()
                .onStart(() -> collectorMotor.setPower(-1))
                .onEnd(interrupted -> collectorMotor.setPower(0))
                .requires(collectorMotor);
        manualIntake = Command.build()
                .onStart(() -> collectorMotor.setPower(1))
                .onEnd(interrupted -> collectorMotor.setPower(0))
                .requires(collectorMotor);
    }

    public Command manualIntake;

    public Command manualOuttake;

    public Command fireCommand;

    public Command resetTurretCommand;

    protected Pose getTargetHive(Pose currentPose, Alliance allianceColor) {
        Pose negRedHive = new Pose(-22, 14),
                posRedHive = new Pose(22, 14),
                negBlueHive = new Pose(-22, -14),
                posBlueHive = new Pose(22, -14);

        if (currentPose.x() < 0) {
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
        SmartMotor yawMotor;

        private final float kP = 0.04f, kI = 0, kD = 0.00f, kF = 0.00f;
        private final double minAngle = -10;
        private final double maxAngle = 80;



        public Turret(SmartMotor yawMotor, SmartServo servo) {
            if (yawMotor == null) {
                throw new IllegalArgumentException("yawMotor must not be null");
            }

            //yawMotor.resetEncoder();

            this.servo = servo;
            this.yawMotor = yawMotor;
            yawMotor.setDirection(Direction.REVERSE);

            this.turretControl = yawMotor.positionControl()
                    .unitsPerTick(Rev.coreHex()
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

        public void resetEncoder() {
            yawMotor.resetEncoder();
        }

        public Command autoAim() {
            return Command.build().onUpdate(() -> {
                Pose currentPose = getPose();
                Pose targetPose = getTargetHive(currentPose, getAlliance());

                double relativeX = targetPose.x() - currentPose.x();
                double relativeY = targetPose.y() - currentPose.y();

                double bearing = Math.toDegrees(Math.atan2(relativeX, relativeY));

                double distance = Math.sqrt(Math.pow(relativeX, 2) + Math.pow(relativeY, 2));

                double pitch = Math.toDegrees(Math.atan2(60, distance));
                double yaw = bearing + currentPose.heading();

                float degreesPerPitch = 270;
                if (autoAimToggle) {
                    servo.setPosition(0.5 + pitch / degreesPerPitch);
                    turretControl.setTarget(yaw);
                } else {
                    turretControl.setTarget(0);
                }
            }).requires(this);
        }
    }
}
