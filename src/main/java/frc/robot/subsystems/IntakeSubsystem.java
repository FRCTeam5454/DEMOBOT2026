// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;
import edu.wpi.first.wpilibj.DigitalInput;


public class IntakeSubsystem extends SubsystemBase {
  private boolean m_isMotorRunning = false;

  public boolean isMotorRunning() {
    return m_isMotorRunning;
  }

  public void setMotorRunning(boolean isRunning) {
    m_isMotorRunning = isRunning;
  }

  private boolean m_intakeRaised = false;
  private final WPI_TalonSRX m_raiseIntakeMotor =
      new WPI_TalonSRX(IntakeConstants.kRaiseIntakeMotorCanId);
  private final WPI_TalonSRX m_rollerIntakeMotor =
      new WPI_TalonSRX(IntakeConstants.kRollerIntakeMotorCanID);
  private final WPI_TalonSRX m_internalFrontIntakeMotor =
      new WPI_TalonSRX(IntakeConstants.kInternalFrontIntakeMotorCanID);
  private final WPI_TalonSRX m_internalBackIntakeMotor =
      new WPI_TalonSRX(IntakeConstants.kInternalBackIntakeMotorCanID);

  private final DigitalInput m_upperLimitSwitch = new DigitalInput(0);
  private final DigitalInput m_lowerLimitSwitch = new DigitalInput(1);

  /** Creates a new IntakeSubsystem. */
  public IntakeSubsystem() {
    // pseudo code for setting up the motors
    m_raiseIntakeMotor.configFactoryDefault();
    m_rollerIntakeMotor.configFactoryDefault();
    m_internalFrontIntakeMotor.configFactoryDefault();
    m_internalBackIntakeMotor.configFactoryDefault();
    //top motor:ccw bottom motor:cw
    m_internalFrontIntakeMotor.setInverted(true);
    m_internalBackIntakeMotor.setInverted(true);
    m_raiseIntakeMotor.setInverted(false);
    m_rollerIntakeMotor.setInverted(false);
  }


  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void raiseIntake(double speed) {
    m_raiseIntakeMotor.set(speed);
  }

  public void runRollerIntake(double speed) {
    m_rollerIntakeMotor.set(speed);
  }

  public void runInternalIntake(double speed) {
    m_internalFrontIntakeMotor.set(speed);
    m_internalBackIntakeMotor.set(speed);
  }

  public void stopRollersIntake() {
    m_rollerIntakeMotor.set(0.0);
    m_internalFrontIntakeMotor.set(0.0);
    m_internalBackIntakeMotor.set(0.0);
  }

  public boolean isIntakeRaised() {
    return m_intakeRaised;
  }

  public void setIntakeRaised(boolean raised) {
    m_intakeRaised = raised;
  }
  
  public boolean isUpperLimitReached() {
    return !m_upperLimitSwitch.get(); // Assuming the switch is normally open
  }

  public boolean isLowerLimitReached() {
    return !m_lowerLimitSwitch.get(); // Assuming the switch is normally open
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
