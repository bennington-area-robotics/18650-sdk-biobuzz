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

public class SoloFarAuto extends RobotAuto<Chip> {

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

        Command step1 = robot.drive.fromBlue().lineTo(new Pose(56, -12, 180));

//        Command flowerCollect = race(
//                forever(robot.manualIntake),
//                sequence(
//                    run(() -> robot.flowerRamp.setPosition(1)),
//                    waitSeconds(3),
//                    run(() -> robot.flowerRamp.setPosition(0))
//                )
//        );

        Command garden1 = robot.drive.fromBlue().lineTo(new Pose(61,-52, 335));
        Command garden2 = robot.drive.fromBlue().lineTo(new Pose(61,-61, 335));

        Command approachGarden = robot.drive.fromBlue().lineTo(new Pose(60, -52, 335));

        Command changeSides1 = robot.drive.fromBlue().lineTo(new Pose(30, -12, 0));
        Command changeSides2 = robot.drive.fromBlue().lineTo(new Pose(-30, -12, 0));

        Command lineUp = robot.drive.fromBlue().lineTo(new Pose(-48, -12, 0));

        Command flower = robot.drive.fromBlue().lineTo(new Pose(-58, -24, 180));

        Command park = robot.drive.fromBlue().curveTo(
                new Pose(-24, -61, 0),
                new Pose(-24, -36, 0));


        return race(
                //forever(robot.turret.autoAim()),
                sequence(
                        robot.resetTurretCommand,
                        step1,
                        robot.fireCommand,
                        approachGarden,
                        race(
                                forever(robot.manualIntake),
                                sequence(
                                        garden1,
                                        garden2
                                )
                        ),
                        changeSides1,
                        changeSides2,
                        lineUp,
                        robot.fireCommand,
                        //flower,
                        //flowerCollect,
                        //lineUp,
                        //robot.fireCommand,
                        park
                )
        );
    }

    @Autonomous(name = "RED Far - SOLO")
    public static class RedSoloFarAuto extends SoloFarAuto implements RedAlliance {}

    @Autonomous(name = "BLUE Far - SOLO")
    public static class BlueSoloFarAuto extends SoloFarAuto implements BlueAlliance {}
}