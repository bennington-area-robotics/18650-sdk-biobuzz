package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.core.*;
import org.firstinspires.ftc.teamcode.Chip;

import java.util.concurrent.ThreadPoolExecutor;

public abstract class CompTele extends RobotTeleOp<Chip> {
	private boolean fieldCentric = false;

	Command robotFrameControl;

	ElapsedTime timer = new ElapsedTime();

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

		display.show("Tick Time", timer::milliseconds);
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

		timer.reset();
	}

	@TeleOp(name = "0 - Red Comp TeleOp")
	public static class RedCompTele extends CompTele implements RedAlliance {
		@Override
		protected MatchStateConfig<Chip> matchStateConfig() {
			return Chip.MATCH;
		}
	}

	@TeleOp(name = "0 - Blue Comp Tele")
	public static class BlueCompTele extends CompTele implements BlueAlliance {
		@Override
		protected MatchStateConfig<Chip> matchStateConfig() {
			return Chip.MATCH;
		}
	}


	@TeleOp(name = "1 - Red Test TeleOp")
	public static class RedTestTele extends CompTele implements RedAlliance {}

	@TeleOp(name = "1 - Blue Test Tele")
	public static class BlueTestTele extends CompTele implements BlueAlliance {}
}
