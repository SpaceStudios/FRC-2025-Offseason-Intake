// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import edu.wpi.first.math.util.Units;

/** Add your docs here. */
public class IntakeConstants {
    public static class ControllerConstants {
        public static int toothDP = 10; // Put in tooth DP
        public static int toothAmount = 10; // How many teeth are on the input
        public static double gearing = (52/9);
        public static double rotationToMeters = (Units.inchesToMeters(1/toothDP)*toothAmount); // Do not change this it automatically calculates correct stuff
    }

    public static class PID {
        public static final double kP = 10.0;
        public static final double kI = 0.0;
        public static final double kD = 0.0;
    }
}
