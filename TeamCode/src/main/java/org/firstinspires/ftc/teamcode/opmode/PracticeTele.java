package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.core.BlueAlliance;
import dev.cjomaa.hww.core.MatchStateConfig;
import dev.cjomaa.hww.core.RedAlliance;
import dev.cjomaa.hww.core.RobotTeleOp;
import dev.cjomaa.hww.utilities.Pose;
import org.firstinspires.ftc.teamcode.Chip;

public abstract class PracticeTele extends RobotTeleOp<Chip> {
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
		display.show("Launcher Velocity", () -> robot.launcherControl.getVelocity());
		display.show("Launcher Target Velocity", () -> robot.launcherControl.getCommandedVelocity());
		display.show("Launcher Power", () -> robot.launcherControl.getPower());
		display.show("Turret Power", () -> robot.turret.getTurretControl().getPower());
		display.show("Turret Position", () -> robot.turret.getTurretControl().getPosition());
		display.show("Turret Target Position", () -> robot.turret.getTurretControl().getTarget());
	}

	@Override
	protected Pose startPose() {
		return new Pose(0,0,0);
	}

	@Override
	protected void onRun() {
		super.onRun();

		setDefault(robotFrameControl);

		setDefault(robot.turret.autoAim());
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

		if (gamepad1.leftBumperPressed()) {
			robot.autoAimToggle = !robot.autoAimToggle;
		}
	}

	@TeleOp(name = "0.5 - Red Practice TeleOp")
	public static class RedPracticeTele extends PracticeTele implements RedAlliance {}

	@TeleOp(name = "0.5 - Blue Practice Tele")
	public static class BluePracticeTele extends PracticeTele implements BlueAlliance {}
}
