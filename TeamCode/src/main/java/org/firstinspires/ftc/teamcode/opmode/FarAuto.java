package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.core.BlueAlliance;
import dev.cjomaa.hww.core.MatchStateConfig;
import dev.cjomaa.hww.core.RedAlliance;
import dev.cjomaa.hww.core.RobotAuto;
import org.firstinspires.ftc.teamcode.Chip;
import dev.cjomaa.hww.utilities.Pose;

import static dev.cjomaa.hww.commands.Commands.*;

public abstract class FarAuto extends RobotAuto<Chip> {

    @Override
    protected MatchStateConfig<Chip> matchStateConfig() {
        return Chip.MATCH;
    }

    @Override
    protected Pose startPose() {
        return robot.fromRed(new Pose(-48, 63, 0));
    }

    @Override
    protected Command routine() {

        Command approachFiring = robot.drive.fromRed().lineTo(new Pose(-56, 12, 0));
        Command approachPark = robot.drive.fromRed().lineTo(new Pose(-48, 50, 0));
        Command park = robot.drive.fromRed().lineTo(new Pose(24, 61, 0));

        return race(
                //forever(robot.turret.autoAim()),
                sequence(
                    robot.resetTurretCommand,
                    approachFiring,
                    robot.fireCommand,
                    approachPark,
                    park
                )
        );
    }

    @Autonomous(name = "RED Far - TEAM")
    public static class RedFarAuto extends FarAuto implements RedAlliance {}

    @Autonomous(name = "BLUE Far - TEAM")
    public static class BlueFarAuto extends FarAuto implements BlueAlliance {}
}
