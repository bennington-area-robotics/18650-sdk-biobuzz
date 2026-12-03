package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.components.VisionController;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.core.RobotTeleOp;

@TeleOp(name = "2 - Simple TeleOp")
public class SimpleTeleOp extends RobotTeleOp<ChipBase> {

    private boolean fieldCentric = false;

    @Override
    protected Alliance alliance() {
        return Alliance.RED;
    }

    @Override
    protected void onInitialize() {
        super.onInitialize();

        display.show("Pos X", () -> robot.follower.pose().x());
        display.show("Pos Y", () -> robot.follower.pose().y());
        display.show("Heading", () -> robot.follower.pose().heading());
    }

    @Override
    protected void onTick() {
        super.onTick();

        DrivePowers powers;

        if (gamepad1.rightBumperPressed()) {
            fieldCentric = !fieldCentric;
        }

        if (gamepad1.aPressed()) {
            if (robot.visionController.getMode() == VisionController.CameraState.HIVE_MODE) {
                robot.visionController.findBalls();
            } else {
                robot.visionController.checkHives();
            }
        }

        if (fieldCentric) {
            powers = ManualDrive.fieldCentric(
                    gamepad1.leftStickY,
                    gamepad1.leftStickX,
                    -gamepad1.rightStickX,
                    robot.getPose().heading()
            );
        } else {
            powers = new DrivePowers(-gamepad1.leftStickY, -gamepad1.leftStickX, -gamepad1.rightStickX);
        }

        robot.follower.manual(powers);
    }
}
