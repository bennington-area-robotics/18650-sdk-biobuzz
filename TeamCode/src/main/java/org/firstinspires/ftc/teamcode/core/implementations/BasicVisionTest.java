package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.core.ChipBase;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.hardware.controllers.PID;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@TeleOp(name = " 0 - Basic Vision Test")
public class BasicVisionTest extends ChipBase {

    @Override
    protected Pose startPose() {
        return new Pose(0,0,0);
    }

    @Override
    protected boolean isAuto() {
        return false;
    }

    @Override
    protected AllianceColor initialAllianceColor() {
        return AllianceColor.BLUE;
    }

    @Override
    protected void onRun() {
        super.onRun();

        limelight.setPipeline(0);

        prettyTelem.addData("limelight results", () -> limelight.getResultSummary());
    }

    @Override
    protected void onTick() {
        super.onTick();
    }

    @Override
    protected void checkGamepads(SmartGamepad gamepad1, SmartGamepad gamepad2) {

    }
}
