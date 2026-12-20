package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import dev.cjomaa.hww.commands.Command;
import dev.cjomaa.hww.core.BlueAlliance;
import dev.cjomaa.hww.core.MatchStateConfig;
import dev.cjomaa.hww.core.RedAlliance;
import dev.cjomaa.hww.core.RobotAuto;
import dev.cjomaa.hww.utilities.Pose;
import org.firstinspires.ftc.teamcode.Chip;

import static dev.cjomaa.hww.commands.Commands.*;

public abstract class LoadingZoneBasicAuto extends RobotAuto<Chip> {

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
        Command park = robot.drive.fromRed().lineTo(new Pose(48, 58, 180));

        return race(
                //forever(robot.turret.autoAim()),
                sequence(
                        robot.resetTurretCommand,
                        park
                )
        );
    }

    @Autonomous(name = "RED Loading Basic Zone - TEAM")
    public static class RedLoadingBasicAuto extends LoadingZoneBasicAuto implements RedAlliance {}

    @Autonomous(name = "BLUE Loading Basic Zone - TEAM")
    public static class BlueLoadingBasicAuto extends LoadingZoneBasicAuto implements BlueAlliance {}
}
