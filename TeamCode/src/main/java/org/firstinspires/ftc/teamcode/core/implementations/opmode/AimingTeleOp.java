package org.firstinspires.ftc.teamcode.core.implementations.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.core.implementations.Chip;

@TeleOp(name = "1 - Aiming TeleOp")
public class AimingTeleOp extends RobotTeleOp<Chip> {

    private boolean fieldCentric = false;

    Command robotFrameControl;

    @Override
    protected void onInitialize() {
        super.onInitialize();

        robotFrameControl = robot.drive.robotCentric(
                () -> -gamepad1.leftStickY,
                () -> -gamepad1.leftStickX,
                () -> -gamepad1.rightStickX
        );

        display.show("Pos X", () -> robot.getPose().x());
        display.show("Pos Y", () -> robot.getPose().y());
        display.show("Heading", () -> robot.getPose().heading());
    }

    @Override
    protected void onRun() {
        super.onRun();

        setDefault(robotFrameControl);

        setDefault(robot.turret.autoAim());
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
                setDefault(robotFrameControl);
            }
        }
    }
}
