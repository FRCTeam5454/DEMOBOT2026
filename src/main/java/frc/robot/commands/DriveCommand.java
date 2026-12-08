// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.DriveSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

/** An example command that uses an example subsystem. */
public class DriveCommand extends Command {
  private final DriveSubsystem m_subsystem;
  private final CommandXboxController m_driverController;
  private boolean slowMode = false;
  /**
   * Creates a new DriveCommand.
   *
   * @param subsystem The subsystem used by this command.
   * @param driverController The driver controller.
   */
  public DriveCommand(DriveSubsystem subsystem, CommandXboxController driverController) {
    m_subsystem = subsystem;
    m_driverController = driverController;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(subsystem);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double speedMultiplier = slowMode ? 0.4 : 1.0;
    double throttle = -m_driverController.getLeftY() * speedMultiplier;
    double steering = m_driverController.getLeftX() * speedMultiplier;
    double rotation = m_driverController.getRightX() * speedMultiplier;
    setThrottle(throttle, steering, rotation);
    //Check if joysticks are within deadband
    if (Math.abs(throttle) < 0.08) {
      SmartDashboard.putNumber("Throttle", 0);
    }else{
      SmartDashboard.putNumber("Throttle", throttle);
    }
    if (Math.abs(steering) < 0.08) {
      SmartDashboard.putNumber("Steering", 0);
    }else{
      SmartDashboard.putNumber("Steering", steering);
    }
    if (Math.abs(rotation) < 0.08) {
      SmartDashboard.putNumber("Rotation", 0);
    }else{
      SmartDashboard.putNumber("Rotation", rotation);
    }
    SmartDashboard.putBoolean("Slow Mode", slowMode);
    SmartDashboard.putNumber("Speed Multiplier", speedMultiplier);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_subsystem.mecanumDrive(0, 0, 0);
  }

  public void setThrottle(double Throttle,double Steering, double Rotation) {
    m_subsystem.mecanumDrive(Throttle, Steering, Rotation);
  }

  public void toggleSpeedMode() {
    slowMode = !slowMode;
  }
  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
