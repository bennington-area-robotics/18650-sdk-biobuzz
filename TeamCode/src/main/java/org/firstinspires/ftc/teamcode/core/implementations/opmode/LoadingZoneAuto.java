package org.firstinspires.ftc.teamcode.core.implementations.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.core.BlueAlliance;
import org.firstinspires.ftc.teamcode.core.RedAlliance;
import org.firstinspires.ftc.teamcode.core.RobotAuto;
import org.firstinspires.ftc.teamcode.core.implementations.Chip;
import org.firstinspires.ftc.teamcode.utilities.Pose;

import static org.firstinspires.ftc.teamcode.commands.Commands.*;

public abstract class LoadingZoneAuto extends RobotAuto<Chip> {

    @Override
    protected Pose startPose() {
        return robot.fromRed(new Pose(63, 63, 180));
    }

    @Override
    protected Command routine() {
        Command moveToFire = robot.drive.fromRed().lineTo(new Pose(48, 12, 180));
        Command fire = waitSeconds(2);
        Command park = robot.drive.fromRed().lineTo(new Pose(48, 61, 180));

        return race(
                forever(robot.turret.autoAim()),
                sequence(
                        moveToFire,
                        fire,
                        park
                )
        );
    }

    @Autonomous(name = "RED Loading Zone - TEAM")
    public static class RedLoadingAuto extends LoadingZoneAuto implements RedAlliance {}

    @Autonomous(name = "BLUE Loading Zone - TEAM")
    public static class BlueLoadingAuto extends LoadingZoneAuto implements BlueAlliance {}
}
