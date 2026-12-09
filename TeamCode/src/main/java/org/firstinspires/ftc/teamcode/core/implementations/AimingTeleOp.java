package org.firstinspires.ftc.teamcode.core.implementations;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.utilities.Pose;

@TeleOp(name = "1 - Aiming TeleOp")
public class AimingTeleOp extends RobotTeleOp<ChipBase> {

    private boolean fieldCentric = false;

    @Override
    protected void onInitialize() {
        super.onInitialize();

        display.show("Pos X", () -> robot.getPose().x());
        display.show("Pos Y", () -> robot.getPose().y());
        display.show("Heading", () -> robot.getPose().heading());

        //display.show("Target", robot.turret::getTargetPosition);
        //display.show("Current", robot.turret::getCurrentPosition);
    }

    @Override
    protected void onRun() {
        super.onRun();

        setDefault(robot.drive.robotCentric(
                () -> -gamepad1.leftStickY,
                () -> -gamepad1.leftStickX,
                () -> -gamepad1.rightStickX
        ));

        setDefault(robot.turret.autoAim());
    }

    @Override
    protected Pose startPose() {
        return new Pose(0,0,0);
    }

    @Override
    protected Alliance alliance() {
        return Alliance.RED;
    }

    @Override
    protected void onTick() {
        super.onTick();

        if (gamepad1.rightBumperPressed()) {
            fieldCentric = !fieldCentric;

            if (fieldCentric) {
                setDefault(robot.drive.fieldCentric(
                        () -> -gamepad1.leftStickY,
                        () -> -gamepad1.leftStickX,
                        () -> -gamepad1.rightStickX
                ));
            } else {
                setDefault(robot.drive.robotCentric(
                        () -> -gamepad1.leftStickY,
                        () -> -gamepad1.leftStickX,
                        () -> -gamepad1.rightStickX
                ));
            }
        }
    }
}
