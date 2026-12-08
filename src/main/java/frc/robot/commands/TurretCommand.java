// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.TurretSubsystem;
import frc.robot.subsystems.TurretSubsystem.TurretDirState;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class TurretCommand extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final TurretDirState direction;
  private final TurretSubsystem m_subsystem;
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public TurretCommand(TurretSubsystem subsystem,TurretDirState direction) {
    m_subsystem = subsystem;
    // Use addRequirements() here to declare subsystem dependencies.
    this.direction = direction;
    addRequirements(subsystem); 
    
  }
  private double speed = 1;

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if (direction == TurretDirState.Left) {
      m_subsystem.Turn(0, TurretDirState.Stop);
    } else if (direction == TurretDirState.Right) {
      m_subsystem.Turn(0, TurretDirState.Stop);
    } else {
      m_subsystem.Turn(speed, direction);
    }
  }
  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_subsystem.Turn(0, direction);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
