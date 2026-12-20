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

public abstract class LoadingZoneAuto extends RobotAuto<Chip> {

    @Override
    protected MatchStateConfig<Chip> matchStateConfig() {
        return Chip.MATCH;
    }

    @Override
    protected Pose startPose() {
        return robot.fromRed(new Pose(63, 63, 180));
    }

    @Override
    protected Command routine() {
        Command moveToFire = robot.drive.fromRed().lineTo(new Pose(48, 12, 180));
        Command park = robot.drive.fromRed().lineTo(new Pose(48, 61, 180));

        return race(
                //forever(robot.turret.autoAim()),
                sequence(
                        robot.resetTurretCommand,
                        moveToFire,
                        robot.fireCommand,
                        park
                )
        );
    }

    @Autonomous(name = "RED Loading Zone - TEAM")
    public static class RedLoadingAuto extends LoadingZoneAuto implements RedAlliance {}

    @Autonomous(name = "BLUE Loading Zone - TEAM")
    public static class BlueLoadingAuto extends LoadingZoneAuto implements BlueAlliance {}
}
