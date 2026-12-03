package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.commands.Command;
import static org.firstinspires.ftc.teamcode.commands.Commands.*;
import static org.firstinspires.ftc.teamcode.drive.DriveCommands.*;
import org.firstinspires.ftc.teamcode.core.Alliance;
import org.firstinspires.ftc.teamcode.core.RobotAuto;
import org.firstinspires.ftc.teamcode.utilities.Pose;

public abstract class FarAuto extends RobotAuto<ChipBase> {
    protected abstract Path moveToFiring();
    protected abstract Path approachPark();
    protected abstract Path park();

    @Override
    protected Command routine() {

        Command fire = waitSeconds(2);

        return race(
                forever(robot.turret.autoAim()),
                sequence(
                    follow(robot.follower, moveToFiring()),
                    fire,
                    follow(robot.follower, approachPark()),
                    follow(robot.follower, park())
                )
        );
    }

    @Autonomous(name = "RED Far - TEAM")
    public class RedFarAuto extends FarAuto {
        private Pose firing = new Pose(-56, 12, 0);
        private Pose approachPark = new Pose(-48, 50, 0);
        private Pose park = new Pose(24, 61, 0);

        @Override
        protected Path moveToFiring() {
            return Paths.line(startPose().toPedro(), firing.toPedro()).linear(startPose().toPedro(), firing.toPedro());
        }

        @Override
        protected Path approachPark() {
            return Paths.line(firing.toPedro(), approachPark.toPedro()).linear(firing.toPedro(), approachPark.toPedro());
        }

        @Override
        protected Path park() {
            return Paths.line(approachPark.toPedro(), park.toPedro()).linear(approachPark.toPedro(), park.toPedro());
        }

        @Override
        protected Alliance alliance() {
            return Alliance.RED;
        }

        @Override
        protected Pose startPose() {
            return new Pose(-48, 63, 0);
        }
    }

    @Autonomous(name = "BLUE Far - TEAM")
    public class BlueFarAuto extends FarAuto {
        private Pose firing = new Pose(56, -12, 180);
        private Pose approachPark = new Pose(48, -50, 180);
        private Pose park = new Pose(-24, -61, 180);

        @Override
        protected Path moveToFiring() {
            return Paths.line(startPose().toPedro(), firing.toPedro()).linear(startPose().toPedro(), firing.toPedro());
        }

        @Override
        protected Path approachPark() {
            return Paths.line(firing.toPedro(), approachPark.toPedro()).linear(firing.toPedro(), approachPark.toPedro());
        }

        @Override
        protected Path park() {
            return Paths.line(approachPark.toPedro(), park.toPedro()).linear(approachPark.toPedro(), park.toPedro());
        }

        @Override
        protected Alliance alliance() {
            return Alliance.BLUE;
        }

        @Override
        protected Pose startPose() {
            return new Pose(48, -63, 180);
        }
    }
}
