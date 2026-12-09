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
    protected void onRun() {
        super.onRun();

        setDefault(robot.drive.robotCentric(
                () -> gamepad1.leftStickX,
                () -> gamepad1.leftStickY,
                () -> gamepad1.rightStickX
        ));
    }

    @Override
    protected void onTick() {
        super.onTick();

        if (gamepad1.aPressed()) {
            fieldCentric = !fieldCentric;

            if (fieldCentric) {
                setDefault(robot.drive.fieldCentric(
                        () -> gamepad1.leftStickX,
                        () -> gamepad1.leftStickY,
                        () -> gamepad1.rightStickX
                ));
            } else {
                setDefault(robot.drive.robotCentric(
                        () -> gamepad1.leftStickX,
                        () -> gamepad1.leftStickY,
                        () -> gamepad1.rightStickX
                ));
            }
        }
    }
}
