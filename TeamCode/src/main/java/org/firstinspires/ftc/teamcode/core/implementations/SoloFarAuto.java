package org.firstinspires.ftc.teamcode.core.implementations;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.core.BlueAlliance;
import org.firstinspires.ftc.teamcode.core.RedAlliance;
import org.firstinspires.ftc.teamcode.core.RobotAuto;
import org.firstinspires.ftc.teamcode.utilities.Pose;

import static org.firstinspires.ftc.teamcode.commands.Commands.*;
import static org.firstinspires.ftc.teamcode.commands.Commands.sequence;

public class SoloFarAuto extends RobotAuto<ChipBase> {

    @Override
    protected Pose startPose() {
        return alliance().pick(
                new Pose(-48, 63, 0),
                new Pose(48, -63, 180));
    }

    @Override
    protected Command routine() {

        Command step1 = robot.drive.fromRed().lineTo(new Pose(56, -12, 180));

        Command fire = waitSeconds(2);
        Command flowerCollect = waitSeconds(3);

        Command garden1 = robot.drive.fromRed().lineTo(new Pose(61,-52, 335));
        Command garden2 = robot.drive.fromRed().lineTo(new Pose(61,-61, 335));

        Command approachGarden = robot.drive.fromRed().lineTo(new Pose(60, -52, 335));

        Command changeSides1 = robot.drive.fromRed().lineTo(new Pose(30, -12, 0));
        Command changeSides2 = robot.drive.fromRed().lineTo(new Pose(-30, -12, 0));

        Command lineUp = robot.drive.fromRed().lineTo(new Pose(-48, -12, 0));

        Command flower = robot.drive.fromRed().lineTo(new Pose(-58, -24, 180));

        Command park = robot.drive.fromRed().curveTo(
                new Pose(-24, -61, 0),
                new Pose(-24, -36, 0));


        return race(
                forever(robot.turret.autoAim()),
                sequence(
                        step1,
                        fire,
                        approachGarden,
                        garden1,
                        garden2,
                        changeSides1,
                        changeSides2,
                        lineUp,
                        fire,
                        flower,
                        flowerCollect,
                        lineUp,
                        fire,
                        park
                )
        );
    }

    @Autonomous(name = "RED Far - SOLO")
    public static class RedSoloFarAuto extends SoloFarAuto implements RedAlliance {}

    @Autonomous(name = "BLUE Far - SOLO")
    public static class BlueSoloFarAuto extends SoloFarAuto implements BlueAlliance {}
}