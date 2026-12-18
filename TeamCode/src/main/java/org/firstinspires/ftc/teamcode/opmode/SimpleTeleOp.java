package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.commands.Commands;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.core.MatchStateConfig;
import dev.cjomaa.hww.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.Chip;

@TeleOp(name = "2 - Simple TeleOp")
public class SimpleTeleOp extends RobotTeleOp<Chip> {

    private boolean fieldCentric = false;

    Command robotFrameControl;

    @Override
    protected MatchStateConfig<Chip> matchStateConfig() {
        return Chip.MATCH;
    }

    @Override
    protected Alliance alliance() {
        return Alliance.RED;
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
    }

    @Override
    protected void onTick() {
        super.onTick();

        if (gamepad1.startPressed()) {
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

        if (gamepad1.aPressed()) {
            if (isScheduled(robot.manualIntake)) cancel(robot.manualIntake);
            else schedule(robot.manualIntake);
        }

        if (gamepad1.bPressed()) {
            if (isScheduled(robot.manualOuttake)) cancel(robot.manualOuttake);
            else schedule(robot.manualOuttake);
        }

        if (gamepad1.xPressed()) {
            schedule(robot.fireCommand);
        }
    }
}