// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static final class DriveConstants {
    public static final int kLeftBackMotorCanId = 1;
    public static final int kRightBackMotorCanId = 2;
    public static final int kLeftFrontMotorCanId = 3;
    public static final int kRightFrontMotorCanId = 4;
    public static final int kDriverControllerPort = 0;

  }
  public static final class IntakeConstants {
    public static final int kRaiseIntakeMotorCanId = 5;
    public static final int kRollerIntakeMotorCanID = 6;
    public static final int kInternalFrontIntakeMotorCanID = 7;
    public static final int kInternalBackIntakeMotorCanID = 8;
  }
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class ShooterConstants {
    public static final int kTopShooterMotorCanId = 9; // Replace with the actual CAN ID of the shooter motor
    public static final int kBottomShooterMotorCanId = 10; // Replace with the actual CAN ID of the internal front intake motor
  }

  public static class TurretConstants {
    public static final int kTurretMotorCanId = 11; // Replace with the actual CAN ID of the turret motor
  }

}
