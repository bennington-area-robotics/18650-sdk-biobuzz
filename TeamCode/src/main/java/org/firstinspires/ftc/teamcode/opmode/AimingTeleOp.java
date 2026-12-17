package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.core.MatchStateConfig;
import dev.cjomaa.hww.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.Chip;

@TeleOp(name = "1 - Aiming TeleOp")
public class AimingTeleOp extends RobotTeleOp<Chip> {

    private boolean fieldCentric = false;

    Command robotFrameControl;

    @Override
    protected MatchStateConfig<Chip> matchStateConfig() {
        return Chip.MATCH;
    }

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
