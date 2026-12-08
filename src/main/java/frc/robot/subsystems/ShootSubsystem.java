// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

public class ShootSubsystem extends SubsystemBase {
  enum ShooterSpeedState {
    Farshoot, //fast
    Mediumshoot, //normal
    Nearshoot // slow
  }
  public static double shooterSpeed = 0; // 1 = Farshoot, 0.75 = Mediumshoot, 0.5 = Nearshoot
  //Initializing shooter motors;ythey are signed at Constants.java
  private final WPI_TalonSRX m_topShooterMotor = new WPI_TalonSRX(ShooterConstants.kTopShooterMotorCanId); 
  private final WPI_TalonSRX m_bottomShooterMotor = new WPI_TalonSRX(ShooterConstants.kBottomShooterMotorCanId);
  /** Creates a new ShootSubsystem. */
  public ShootSubsystem() {
    m_topShooterMotor.configFactoryDefault();
    m_bottomShooterMotor.configFactoryDefault();

    m_topShooterMotor.setInverted(false);
    m_bottomShooterMotor.setInverted(true);
  }

  /**
   * Example command factory method.
   *
   * @return a command
   */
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

  public void setShootSpeed(ShooterSpeedState speedState) {
    if(speedState == ShooterSpeedState.Farshoot) {
      shooterSpeed = 1; // Fast speed
    } else if (speedState == ShooterSpeedState.Mediumshoot) {
      shooterSpeed = 0.75; // Normal speed
    } else if (speedState == ShooterSpeedState.Nearshoot) {
      shooterSpeed = 0.5; // Slow speed
    } else{
      //create a error message to display on the smart dashboard if the speed state is not recognized
      System.out.println("Error: Unrecognized shooter speed state: " + speedState);
      return;
    }
  }

  public void shoot(double shootSpeed) {
    m_topShooterMotor.set(shootSpeed);
    m_bottomShooterMotor.set(shootSpeed);
  }

  public void stopShooting() {
    m_topShooterMotor.set(0);
    m_bottomShooterMotor.set(0);
  }

  public double getShooterSpeed() {
    return shooterSpeed;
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
