package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.core.BlueAlliance;
import org.firstinspires.ftc.teamcode.core.RedAlliance;
import org.firstinspires.ftc.teamcode.core.RobotAuto;
import org.firstinspires.ftc.teamcode.utilities.Pose;

import static org.firstinspires.ftc.teamcode.commands.Commands.*;
import static org.firstinspires.ftc.teamcode.commands.Commands.sequence;

public abstract class LoadingZoneAuto extends RobotAuto<ChipBase> {

    @Override
    protected Pose startPose() {
        return alliance().pick(new Pose(63, 63, 180), new Pose(-63, -63, 0));
    }

    @Override
    protected Command routine() {
        Command fire = waitSeconds(2);

        return race(
                forever(robot.turret.autoAim()),
                sequence(
                        robot.drive.fromRed().lineTo(new Pose(48, 61, 180)), // Move to fire
                        fire,
                        robot.drive.fromRed().lineTo(new Pose(48, 16, 180)) // Park
                )
        );
    }

    @Autonomous(name = "RED Loading Zone - TEAM")
    public static class RedLoadingAuto extends LoadingZoneAuto implements RedAlliance {}

    @Autonomous(name = "BLUE Loading Zone - TEAM")
    public static class BlueLoadingAuto extends LoadingZoneAuto implements BlueAlliance {}
}
