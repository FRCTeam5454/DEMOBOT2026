
package frc.robot.subsystems;

import edu.wpi.first.wpilibj.drive.MecanumDrive;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import frc.robot.Constants.DriveConstants;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

public class DriveSubsystem extends SubsystemBase {

  // Four drivetrain motors
  private final WPI_TalonSRX m_leftFrontMotor =
      new WPI_TalonSRX(DriveConstants.kLeftFrontMotorCanId);

  private final WPI_TalonSRX m_rightFrontMotor =
      new WPI_TalonSRX(DriveConstants.kRightFrontMotorCanId);

  private final WPI_TalonSRX m_leftBackMotor =
      new WPI_TalonSRX(DriveConstants.kLeftBackMotorCanId);

  private final WPI_TalonSRX m_rightBackMotor =
      new WPI_TalonSRX(DriveConstants.kRightBackMotorCanId);

  // Mecanum drivetrain object
  private final MecanumDrive m_robotDrive;

  /** Creates a new DriveSubsystem. */
  public DriveSubsystem() {

    // Reset motor controller configurations
    m_leftFrontMotor.configFactoryDefault();
    m_rightFrontMotor.configFactoryDefault();
    m_leftBackMotor.configFactoryDefault();
    m_rightBackMotor.configFactoryDefault();

    // Create MecanumDrive
    m_robotDrive = new MecanumDrive(
        m_leftFrontMotor,
        m_leftBackMotor,
        m_rightFrontMotor,
        m_rightBackMotor
    );
    m_robotDrive.setDeadband(0.08);
  }

  // Drive the robot using three movement inputs
  public void mecanumDrive(double forward, double strafe, double rotation) {
    m_robotDrive.driveCartesian(forward, strafe, rotation);
  }

  public Command exampleMethodCommand() {
    return runOnce(() -> {
      // One-time action goes here
    });
  }

  @Override
  public void periodic() {
  }

  @Override
  public void simulationPeriodic() {
  }
}
