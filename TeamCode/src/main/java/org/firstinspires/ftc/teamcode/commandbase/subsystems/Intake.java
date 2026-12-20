package org.firstinspires.ftc.teamcode.commandbase.subsystems;

import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoExGroup;

import org.firstinspires.ftc.teamcode.globals.Constants;

public class Intake extends SubsystemBase {
    private final MotorEx FIntakeMotor;
    private final MotorEx BIntakeMotor;

    private final ServoEx GateServo;
    private final ServoExGroup RampServos;
    public Intake(MotorEx fIntake, MotorEx bIntake, ServoEx gate, ServoExGroup RampServos) {
        FIntakeMotor = fIntake;
        BIntakeMotor = bIntake;
        this.GateServo = gate;
        this.RampServos = RampServos;
    }

    public void setFIntake(double value){
        FIntakeMotor.set(value);
    }

    public void setBIntake(double value){
        BIntakeMotor.set(value);
    }

    public void setRampServos(double value){
        RampServos.set(value);
    }

    public void setGateServo(double value){
        GateServo.set(value);
    }

    public void setIntake(Constants.IntakeState state) {
        //TODO: Stop double writing motors and servos to improve loop times.
        switch (state){
            case STOP:
                FIntakeMotor.set(0);
                BIntakeMotor.set(0);
                GateServo.set(Constants.GATE_CLOSE);
                break;
            case SHOOT:
                FIntakeMotor.set(Constants.F_INTAKE_SHOOT_POWER);
                BIntakeMotor.set(Constants.B_INTAKE_SHOOT_POWER);
                GateServo.set(Constants.GATE_OPEN);
                break;
            case REVERSE:
                FIntakeMotor.set(Constants.F_INTAKE_REVERSE_POWER);
                BIntakeMotor.set(Constants.B_INTAKE_REVERSE_POWER);
                //TODO: Check if opening GateServo on reverse necessary
                GateServo.set(Constants.GATE_OPEN);
                break;
            case FORWARD:
                FIntakeMotor.set(Constants.F_INTAKE_INTAKE_POWER);
                BIntakeMotor.set(Constants.B_INTAKE_INTAKE_POWER);
                GateServo.set(Constants.GATE_CLOSE);
        }

    }

}
