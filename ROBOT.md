# Chip · Team 18650 BIOBUZZ

Robot code lives under `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/`.

- `core/implementations/Chip.java` builds the Pedro follower, turret and Limelight camera assembly. Preserve the port assignments, drive directions and tuning in `pedro/Constants.java` when syncing HWW.
- `core/implementations/components/Turret.java` uses the robot pose and alliance to aim. Its yaw motor is on the Expansion Hub. The pitch and camera servos are on the Control Hub.
- `core/implementations/opmode/SimpleTeleOp.java` toggles field-centric driving with A. `AimingTeleOp.java` uses the right bumper and runs automatic aiming.
- `FarAuto`, `SoloFarAuto` and `LoadingZoneAuto` each define their own starting pose and command sequence, with separate red and blue entries. Check which alliance a path is written for before editing its waypoints.
- `utilities/MatchStorage.java` is the team's legacy state helper. It stores the timestamp as a long. The current opmodes do not activate automatic state transfer.
