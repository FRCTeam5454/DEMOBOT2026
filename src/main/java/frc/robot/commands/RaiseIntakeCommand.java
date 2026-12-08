// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.IntakeSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class RaiseIntakeCommand extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final IntakeSubsystem m_subsystem;
  private boolean m_intakeRaised;

  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public RaiseIntakeCommand(IntakeSubsystem subsystem) {
    m_subsystem = subsystem;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(subsystem);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_intakeRaised = m_subsystem.isIntakeRaised();
    m_intakeRaised = !m_intakeRaised;
    m_subsystem.setIntakeRaised(m_intakeRaised);

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if(m_intakeRaised && !m_subsystem.isUpperLimitReached()) {
      m_subsystem.raiseIntake(1.0);
    } else if (!m_intakeRaised && !m_subsystem.isLowerLimitReached()) {
      m_subsystem.raiseIntake(-1.0);
    } else {
      m_subsystem.raiseIntake(0.0);
    }
    
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_subsystem.raiseIntake(0.0);
  }

  // Returns true when the command should end.

  //----------------------------------------------------------------------------------------
  //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!TBD BEFORE TESTING!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
  //----------------------------------------------------------------------------------------

  @Override
  public boolean isFinished() {
    if(m_intakeRaised && m_subsystem.isUpperLimitReached()) {
      return true;
    } else if(!m_intakeRaised && m_subsystem.isLowerLimitReached()) {
      return true;
    } else {
      return false;
    }
  }
}
