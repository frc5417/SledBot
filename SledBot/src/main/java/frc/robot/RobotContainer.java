// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.RunCommand;

import frc.robot.subsystems.DriveSubsystem;

public class RobotContainer {
    // The robot's subsystems and commands are defined here...
    private final DriveSubsystem m_robotDrive = new DriveSubsystem();
    private final CommandXboxController m_driverController = new CommandXboxController(0);

    public RobotContainer() {
        m_robotDrive.setDefaultCommand(
            new RunCommand(
                () -> m_robotDrive.tankDrive(
                    -m_driverController.getHID().getLeftY(),
                    -m_driverController.getHID().getRightY()
                ),
                m_robotDrive
            )
        );
    }

    private void configureBindings() {}

    public Command getAutonomousCommand() {
        return null;
    }
}
