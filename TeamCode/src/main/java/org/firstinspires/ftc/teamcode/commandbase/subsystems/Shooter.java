package org.firstinspires.ftc.teamcode.commandbase.subsystems;

import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoExGroup;

import org.firstinspires.ftc.teamcode.globals.Constants;

public class Shooter extends SubsystemBase {
    private final MotorEx ShooterMotor;
    private final ServoExGroup TurretServos;
    private final PIDFController flywheelController = new PIDFController(Constants.FLYWHEEL_PIDF_COEFFICIENTS);

    public Shooter(MotorEx ShooterMotor, ServoExGroup TurretServos) {
        this.ShooterMotor = ShooterMotor;
        this.TurretServos = TurretServos;
    }

    public void setFlywheelPoint(double point){
        flywheelController.setSetPoint(point);
    }

    public void setTurretServos(double value){
        TurretServos.set(value);
    }

    public double getFlywheelPoint() {
        return flywheelController.getSetPoint();
    }

    public void update() {
        ShooterMotor.set(flywheelController.calculate(ShooterMotor.getCurrentPosition()));

        if (getFlywheelPoint() == 0){
            ShooterMotor.set(0);
        }
    }


    @Override
    public void periodic() {
        update();
    }
}
