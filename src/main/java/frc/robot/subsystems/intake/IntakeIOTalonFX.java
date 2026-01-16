// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Meters;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import frc.robot.RobotMap;

/** Add your docs here. */
public class IntakeIOTalonFX implements IntakeIO {
    private TalonFX extender = new TalonFX(RobotMap.Intake.extender);
    private TalonFX runner = new TalonFX(RobotMap.Intake.runner);
    
    private VoltageOut voltageOut = new VoltageOut(0.0).withEnableFOC(false);
    private PositionVoltage positionControl = new PositionVoltage(0.0).withEnableFOC(false);
    private double setpoint = 0.0;

    private StatusSignal<Angle> ePos;
    private StatusSignal<AngularVelocity> eVel;
    private StatusSignal<AngularAcceleration> eAcc;
    private StatusSignal<Current> eSCur;
    private StatusSignal<Temperature> eTemp;
    private StatusSignal<AngularVelocity> rVel;
    private StatusSignal<AngularAcceleration> rAcc;
    private StatusSignal<Current> rSCur;
    private StatusSignal<Temperature> rTemp;

    public IntakeIOTalonFX() {
        TalonFXConfiguration extensionConfig = new TalonFXConfiguration();
        extensionConfig.Feedback.SensorToMechanismRatio = IntakeConstants.ControllerConstants.gearing/ IntakeConstants.ControllerConstants.rotationToMeters;

        extensionConfig.Slot0.kP = IntakeConstants.PID.kP;
        extensionConfig.Slot0.kI = IntakeConstants.PID.kI;
        extensionConfig.Slot0.kD = IntakeConstants.PID.kD;

        extender.getConfigurator().apply(extensionConfig, 25.0);

        ePos = extender.getPosition();
        eVel = extender.getVelocity();
        eAcc = extender.getAcceleration();
        eSCur = extender.getStatorCurrent();
        eTemp = extender.getDeviceTemp();
        rVel = runner.getVelocity();
        rAcc = runner.getAcceleration();
        rSCur = runner.getStatorCurrent();
        rTemp = runner.getDeviceTemp();
        StatusSignal.setUpdateFrequencyForAll(200, ePos,eVel,eAcc,eSCur,eTemp,rVel,rAcc,rSCur,rTemp);
    }

    public void updateInputs(IntakeInputs inputs) {
        StatusSignal.refreshAll(ePos,eVel,eAcc,eSCur,eTemp,rVel,rAcc,rSCur,rTemp);
        inputs.setpoint = Meters.of(setpoint);
        inputs.extension = ePos.getValue();
        inputs.extensionVelocity = eVel.getValue();
        inputs.extenderTemp = eTemp.getValue();
        inputs.extenderSupply = eSCur.getValue();
        inputs.runnerVelocity = rVel.getValue();
        inputs.runnerSupply = rSCur.getValue();
        inputs.runnerTemperature = rTemp.getValue();
    }
    public void setExtension(double extension) {
        setpoint = extension;
        extender.setControl(positionControl.withPosition(extension));
    }
    public void setVoltage(double voltage) {
        runner.setControl(voltageOut.withOutput(voltage));
    }   
}
