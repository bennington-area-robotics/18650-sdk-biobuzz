//package org.firstinspires.ftc.teamcode.utilities;
//
//public class MatchStorage {
//
//    public static void saveState(double robotX, double robotY, double robotHeading, double turretYaw, long timestamp, AllianceColor teamColor, int loadCount) {
//        PersistentStorage.saveDouble("robotX", robotX);
//        PersistentStorage.saveDouble("robotY", robotY);
//        PersistentStorage.saveDouble("robotHeading", robotHeading);
//        PersistentStorage.saveDouble("turretYaw", turretYaw);
//        PersistentStorage.saveLong("timestamp", timestamp);
//
//        boolean teamBoolean = teamColor == AllianceColor.RED;
//
//        PersistentStorage.saveBoolean("teamColor", teamBoolean);
//        PersistentStorage.saveInt("loadCount", loadCount);
//    }
//
//    public static MatchState loadState() {
//        int loadCount = PersistentStorage.getInt("loadCount", 0);
//
//        PersistentStorage.saveInt("loadCount", ++loadCount);
//
//        return new MatchState(
//                PersistentStorage.getDouble("robotX", 0),
//                PersistentStorage.getDouble("robotY", 0),
//                PersistentStorage.getDouble("robotHeading", 0),
//                PersistentStorage.getDouble("turretYaw", 0),
//                PersistentStorage.getLong("timestamp", 0),
//                PersistentStorage.getBoolean("teamColor", true) ? AllianceColor.RED : AllianceColor.BLUE,
//                loadCount
//        );
//    }
//
//    public static class MatchState {
//        public final double robotX;
//        public final double robotY;
//        public final double robotHeading;
//
//        public final double turretYaw;
//
//        public final long timestamp;
//
//        public final AllianceColor teamColor;
//
//        public final int loadCount;
//
//        public MatchState(double robotX, double robotY, double robotHeading, double turretYaw, long timestamp, AllianceColor teamColor, int loadCount) {
//            this.robotX = robotX;
//            this.robotY = robotY;
//            this.robotHeading = robotHeading;
//
//            this.turretYaw = turretYaw;
//
//            this.timestamp = timestamp;
//
//            this.teamColor = teamColor;
//
//            this.loadCount = loadCount;
//        }
//
//        @Override
//        public String toString() {
//            return "MatchState{" +
//                    "robotX=" + robotX +
//                    ", robotY=" + robotY +
//                    ", robotHeading=" + robotHeading +
//                    ", turretYaw=" + turretYaw +
//                    ", timestamp=" + timestamp +
//                    ", teamColor=" + teamColor +
//                    ", loadCount=" + loadCount +
//                    '}';
//        }
//    }
//}