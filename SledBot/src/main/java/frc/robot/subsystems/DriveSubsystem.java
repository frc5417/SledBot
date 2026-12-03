// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveSubsystem extends SubsystemBase {
    private final SparkMax leftMotor1 = new SparkMax(10, MotorType.kBrushed);
    private final SparkMax leftMotor2 = new SparkMax(20, MotorType.kBrushed);
    private final SparkMax rightMotor1 = new SparkMax(30, MotorType.kBrushed);
    private final SparkMax rightMotor2 = new SparkMax(40, MotorType.kBrushed);

    public DriveSubsystem() {
        SparkMaxConfig leftConfig = new SparkMaxConfig();
        leftConfig.inverted(true);
        leftMotor1.configure(leftConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
        leftMotor2.configure(leftConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
        
        SparkMaxConfig rightConfig = new SparkMaxConfig();
        rightConfig.inverted(false);
        rightMotor1.configure(rightConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
        rightMotor2.configure(rightConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void tankDrive(double leftSpeed, double rightSpeed) {
        leftMotor1.set(leftSpeed);
        leftMotor2.set(leftSpeed);
        rightMotor1.set(rightSpeed);
        rightMotor2.set(rightSpeed);
    }

    public void stop() {
        tankDrive(0, 0);
    }

    @Override
    public void periodic() {
    }

    @Override
    public void simulationPeriodic() {
    }
}
