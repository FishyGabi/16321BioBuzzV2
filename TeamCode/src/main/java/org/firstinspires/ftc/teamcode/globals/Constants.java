package org.firstinspires.ftc.teamcode.globals;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Configurable

public class Constants {

    //General
    public enum OpModeType {
        TELEOP,
        AUTO
    }

    public enum IntakeState {
        REVERSE,
        STOP,
        FORWARD,
        SHOOT
    }


    //Drive

    //Shooter
    public static PIDFCoefficients FLYWHEEL_PIDF_COEFFICIENTS= new PIDFCoefficients(0.004, 0, 0, 0.0002);
    public static double InvariableShooterPower = 1000;


    //Intake
    //TODO: find the optimal values for intake
    public static double F_INTAKE_INTAKE_POWER = 1;
    public static double B_INTAKE_INTAKE_POWER = .5;
    public static double F_INTAKE_SHOOT_POWER = 1;
    public static double B_INTAKE_SHOOT_POWER = 1;
    public static double F_INTAKE_REVERSE_POWER = -1;
    public static double B_INTAKE_REVERSE_POWER = -1;

    //Gate
    //TODO: find the optimal values for the gate
    public static double GATE_OPEN = 180;
    public static double GATE_CLOSE = 90;

    //Ramp
    public static double RAMP_UP = 120;
    public static double RAMP_DOWN = 30;

    //Gamepad
    public static double TRIGGER_DEAD_ZONE= .3;


}
