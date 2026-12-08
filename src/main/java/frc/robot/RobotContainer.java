// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.ExampleCommand;
import frc.robot.commands.IntakeCommand;
import frc.robot.subsystems.ExampleSubsystem;

import java.security.interfaces.DSAKey;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.commands.DriveCommand;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.commands.RaiseIntakeCommand;
import frc.robot.subsystems.ShootSubsystem;
import frc.robot.commands.ShooterCommand;
import frc.robot.subsystems.TurretSubsystem;
import frc.robot.commands.TurretCommand;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final ExampleSubsystem m_exampleSubsystem = new ExampleSubsystem();
  private final DriveSubsystem m_driveSubsystem = new DriveSubsystem();
  private final IntakeSubsystem m_intakeSubsystem = new IntakeSubsystem();
  private final ShootSubsystem m_shootSubsystem = new ShootSubsystem();
  private final TurretSubsystem m_turretSubsystem = new TurretSubsystem();
  private final ShooterCommand m_ShooterCommand = new ShooterCommand(m_shootSubsystem);
  private final RaiseIntakeCommand m_raiseIntakeCommand = new RaiseIntakeCommand(m_intakeSubsystem);
  // Replace with CommandPS4Controller or CommandJoystick if needed
  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  // private final TurretCommand m_turretCommand = new TurretCommand(m_turretSubsystem);

  private final DriveCommand m_driveCommand =
      new DriveCommand(m_driveSubsystem, m_driverController);

  private final IntakeCommand m_intakeCommand =
      new IntakeCommand(m_intakeSubsystem);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    configureBindings();
    m_driveSubsystem.setDefaultCommand(m_driveCommand);
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  
  private void configureBindings() {
    // Schedule `ExampleCommand` when `exampleCondition` changes to `true`
    new Trigger(m_exampleSubsystem::exampleCondition)
        .onTrue(new ExampleCommand(m_exampleSubsystem));
    
    m_driverController.y().onTrue(new InstantCommand(() -> m_driveCommand.toggleSpeedMode()));

    // Schedule `exampleMethodCommand` when the Xbox controller's B button is pressed,
    // cancelling on release.
// Turret controls
    m_driverController.x()
      .whileTrue(new TurretCommand(m_turretSubsystem, TurretSubsystem.TurretDirState.Left));
    m_driverController.b()
      .whileTrue(new TurretCommand(m_turretSubsystem, TurretSubsystem.TurretDirState.Right));
    m_driverController.leftTrigger().whileTrue(m_intakeCommand);
    //NEEDS TO BE FINISHED IN RAISEINTAKECOMMAND
    m_driverController.a().onTrue(m_raiseIntakeCommand);

    m_driverController.rightTrigger().whileTrue(m_ShooterCommand);
  }
  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return m_exampleSubsystem.exampleMethodCommand();
  }
}
