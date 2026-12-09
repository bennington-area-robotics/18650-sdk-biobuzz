package org.firstinspires.ftc.teamcode.components;

import com.bylazar.configurables.annotations.Configurable;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.hardware.PositionControl;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.hardware.SmartServo;
import org.firstinspires.ftc.teamcode.hardware.Travel;
import org.firstinspires.ftc.teamcode.hardware.controllers.Feedforward;
import org.firstinspires.ftc.teamcode.hardware.controllers.PID;
import org.firstinspires.ftc.teamcode.hardware.rev.Rev;
import org.firstinspires.ftc.teamcode.utilities.Pose;

import java.util.function.Supplier;

import static org.firstinspires.ftc.teamcode.core.Alliance.BLUE;

@Configurable
public class Turret {
    PositionControl turretControl;
    SmartServo servo;
    Supplier<Pose> currentPoseSupplier;
    Supplier<Alliance> allianceSupplier;

    private final float kP = 0.01f, kI = 0, kD = 0.02f, kF = 0;
    private final double minAngle = -360;
    private final double maxAngle = 360;

    private final Pose negRedHive = new Pose(-22, 14),
            posRedHive = new Pose(22, 14),
            negBlueHive = new Pose(-22, -14),
            posBlueHive = new Pose(22, -14);

    public Turret(SmartMotor yawMotor, SmartServo servo, Supplier<Pose> currentPoseSupplier, Supplier<Alliance> allianceSupplier) {
        if (yawMotor == null) {
            throw new IllegalArgumentException("yawMotor must not be null");
        }

        yawMotor.resetEncoder();

        this.servo = servo;
        this.currentPoseSupplier = currentPoseSupplier;
        this.allianceSupplier = allianceSupplier;
        
        this.turretControl = yawMotor.positionControl()
                .unitsPerTick(Rev.coreHex().degreesPerTick())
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
    
    public Command autoAim() {
        return Command.build().onUpdate(() -> {
            Pose currentPose = currentPoseSupplier.get();
            Pose targetPose = getTargetHive(currentPose, allianceSupplier.get());

            double relativeX = targetPose.x() - currentPose.x();
            double relativeY = targetPose.y() - currentPose.y();

            double bearing = Math.toDegrees(Math.atan2(relativeX, relativeY));

            double distance = Math.sqrt(Math.pow(relativeX, 2) + Math.pow(relativeY, 2));

            double pitch = Math.toDegrees(Math.atan2(60,distance));
            double yaw = bearing - 90 + currentPose.heading();

            float degreesPerPitch = 270;
            servo.setPosition(0.5 + pitch/degreesPerPitch);
            turretControl.setTarget(yaw);
        }).requires(this);
    }

    private Pose getTargetHive(Pose currentPose, Alliance allianceColor) {
        if (currentPose.x() > 0) {
            return allianceColor == BLUE? posBlueHive : posRedHive;
        } else {
            return allianceColor == BLUE ? negBlueHive : negRedHive;
        }
    }
}