package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.commands.Command;
import static org.firstinspires.ftc.teamcode.commands.Commands.*;
import static org.firstinspires.ftc.teamcode.drive.DriveCommands.*;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.core.BlueAlliance;
import org.firstinspires.ftc.teamcode.core.RedAlliance;
import org.firstinspires.ftc.teamcode.core.RobotAuto;
import org.firstinspires.ftc.teamcode.utilities.Pose;

public abstract class FarAuto extends RobotAuto<ChipBase> {

    @Override
    protected Pose startPose() {
        return alliance().pick(new Pose(-48, 63, 0), new Pose(48, -63, 180));
    }

    @Override
    protected Command routine() {

        Command approachFiring = robot.drive.fromRed().lineTo(new Pose(-56, 12, 0));
        Command fire = waitSeconds(2);
        Command approachPark = robot.drive.fromRed().lineTo(new Pose(-48, 50, 0));
        Command park = robot.drive.fromRed().lineTo(new Pose(24, 61, 0));

        return race(
                forever(robot.turret.autoAim()),
                sequence(
                    approachFiring,
                    fire,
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
