package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.core.RobotAuto;
import org.firstinspires.ftc.teamcode.utilities.Pose;

import static org.firstinspires.ftc.teamcode.commands.Commands.*;
import static org.firstinspires.ftc.teamcode.commands.Commands.sequence;
import static org.firstinspires.ftc.teamcode.drive.DriveCommands.follow;

public abstract class LoadingZoneAuto extends RobotAuto<ChipBase> {
    protected abstract Path moveToFiring();
    protected abstract Path park();

    @Override
    protected Command routine() {
        Command fire = waitSeconds(2);

        return race(
                forever(robot.turret.autoAim()),
                sequence(
                        follow(robot.follower, moveToFiring()),
                        fire,
                        follow(robot.follower, park())
                )
        );
    }

    @Autonomous(name = "RED Loading Zone - TEAM")
    public class RedLoadingAuto extends LoadingZoneAuto {
        private Pose firing = new Pose(48, 61, 180);
        private Pose park = new Pose(48, 16, 180);

        @Override
        protected Path moveToFiring() {
            return Paths.line(startPose().toPedro(), firing.toPedro()).linear(startPose().toPedro(), firing.toPedro());
        }

        @Override
        protected Path park() {
            return Paths.line(firing.toPedro(), park.toPedro()).linear(firing.toPedro(), park.toPedro());
        }

        @Override
        protected Alliance alliance() {
            return Alliance.RED;
        }

        @Override
        protected Pose startPose() {
            return new Pose(63, 63, 180);
        }
    }

    @Autonomous(name = "BLUE Loading Zone - TEAM")
    public class BlueLoadingAuto extends LoadingZoneAuto {
        private Pose firing = new Pose(-48, -61, 0);
        private Pose park = new Pose(-48, -16, 0);

        @Override
        protected Path moveToFiring() {
            return Paths.line(startPose().toPedro(), firing.toPedro()).linear(startPose().toPedro(), firing.toPedro());
        }

        @Override
        protected Path park() {
            return Paths.line(firing.toPedro(), park.toPedro()).linear(firing.toPedro(), park.toPedro());
        }

        @Override
        protected Alliance alliance() {
            return Alliance.BLUE;
        }

        @Override
        protected Pose startPose() {
            return new Pose(-63, -63, 0);
        }
    }
}
