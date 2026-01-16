// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Celsius;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Radian;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.Volts;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;

/** Add your docs here. */
public interface IntakeIO {
    @AutoLog
    public class IntakeInputs { // Why should I call this inputs. Data is a much more reasonable name, and DogLog > AdvantageKit sometimes
        public Distance setpoint = Meters.zero();
        public Distance actual = Meters.zero();
        public Temperature extenderTemp = Celsius.of(0.0);
        public Angle extension = Radian.zero();
        public AngularVelocity extensionVelocity = RadiansPerSecond.zero();
        public Current extenderSupply = Amps.of(0.0);

        public Voltage voltage = Volts.of(0.0);
        public Temperature runnerTemperature = Celsius.of(0.0);
        public AngularVelocity runnerVelocity = RadiansPerSecond.of(0.0);
        public Current torqueCurrent = Amps.of(0.0);
        public Current runnerSupply = Amps.of(0.0);
    }
    public default void updateInputs(IntakeInputs inputs) {}
    public default void setExtension(double extension) {}
    public default void setVoltage(double voltage) {}    
}
