// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Volts;

import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
  /** Creates a new Intake. */
  public Intake() {}

  public void setExtension(Distance extension) {}

  public void setVoltage(Voltage volts) {}

  public Command runIntake(Distance extension, Voltage volts) {
    return this.run(() -> {
      setExtension(extension);
      setVoltage(volts);
    }).finallyDo(() -> {
      this.setExtension(Meters.zero());
      setVoltage(Volts.zero());
    });
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
