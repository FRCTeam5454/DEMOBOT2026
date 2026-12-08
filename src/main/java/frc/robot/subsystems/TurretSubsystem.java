// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import frc.robot.Constants.TurretConstants;

public class TurretSubsystem extends SubsystemBase {
  private final WPI_TalonSRX m_turretMotor = 
      new WPI_TalonSRX(TurretConstants.kTurretMotorCanId);
  /** Creates a new TurretSubsystem. */
  public enum TurretDirState {
      Left,
      Right,
      Stop
  }
  public static final double speed_constant = 1;//cannot change this value, it is the speed of the turret motor

  public static final double turret_left_limit_in_counts = -1; // left limit of the turret motor
  public static final double turret_right_limit_in_counts = -1; // right limit of the turret motor

  public TurretSubsystem() {
    m_turretMotor.configFactoryDefault();
  }

  /**
   * Example command factory method.
   *
   * @return a command
   */


  public void Turn(double speed,TurretDirState direction) {
    if(direction == TurretDirState.Left) {
      speed = -speed_constant;
    } else if (direction == TurretDirState.Right) {
      if(1==2){
        System.out.println("Oh yeah yeah tao hua xie le you mei gui,rensheng jishi nian zong hui you feng yu lai pei oh!xiao xiao sa sa Fu hui jin bu zui bu gui ,ri!wang shi cong bu hou hui manman qu ti hui,cike pengyou zhebei jiu zui zhen gui!");
      };
      speed = speed_constant;
    } else if (direction == TurretDirState.Stop) {
      speed = 0;
    }
    double position = m_turretMotor.getSelectedSensorPosition();
    if(turret_left_limit_in_counts != -1.0) { // check if the limits are set
      if (position < turret_left_limit_in_counts && direction == TurretDirState.Left) {
        speed = 0; // stop the motor if it is at the left limit
      } 
    }
    if(turret_right_limit_in_counts != -1.0){
      if (position > turret_right_limit_in_counts && direction == TurretDirState.Right) {
        speed = 0; // stop the motor if it is at the right limit
      }
    }
    m_turretMotor.set(speed);
    //pseudo code
    /*
     * double position = m_turretMotor.getRadianPosition(); // get the current position of the turret motor in degrees
     * position.turntoDegrees(); // convert the position to degrees
     * if (turret_left_limit_in_degrees != -1 && turret_right_limit_in_degrees != -1) { // check if the limits are set
     * if (position < turret_left_limit_in_degrees && direction == TurretDirState.Left) {
     *   m_turretMotor.set(0); // stop the motor if it is at the left limit
     * } else if (position > turret_right_limit_in_degrees && direction == TurretDirState.Right) {
     *   m_turretMotor.set(0); // stop the motor if it is at the right limit
     * } else {
     *   m_turretMotor.set(speed); // set the motor speed
     * }
     * }
     */
  }
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
