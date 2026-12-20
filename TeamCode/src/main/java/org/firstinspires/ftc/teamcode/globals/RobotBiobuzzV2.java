package org.firstinspires.ftc.teamcode.globals;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Robot;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoExGroup;

import org.firstinspires.ftc.teamcode.commandbase.subsystems.Intake;
import org.firstinspires.ftc.teamcode.commandbase.subsystems.Shooter;

public class RobotBiobuzzV2 extends Robot {

    public MotorEx FLmotor;
    public MotorEx FRmotor;
    public MotorEx BLmotor;
    public MotorEx BRmotor;

    public MotorEx ShooterMotor;

    public MotorEx FIntakeMotor;
    public MotorEx BIntakeMotor;

    public ServoExGroup RampServos;

    public ServoExGroup TurretServos;
    public ServoEx GateServo;

    //Subsystems
    public Intake intake;
    public Shooter shooter;

    public RobotBiobuzzV2(Constants.OpModeType opModeType, HardwareMap hwMap) {
        if (opModeType == Constants.OpModeType.TELEOP) {
            initTeleop(hwMap);
        }else {
            initAuto(hwMap);
        }
    }

    public void globalInit(HardwareMap hwMap) {
        //Hardware mapping
        //TODO: Make sure names match config
        //TODO: Make sure reverses are correct
        FLmotor = new MotorEx(hwMap, "FLmotor", Motor.GoBILDA.RPM_1150);
        FRmotor = new MotorEx(hwMap, "FRmotor", Motor.GoBILDA.RPM_1150);
        BLmotor = new MotorEx(hwMap, "BLmotor", Motor.GoBILDA.RPM_1150);
        BRmotor = new MotorEx(hwMap, "BRmotor", Motor.GoBILDA.RPM_1150);


        FLmotor.setInverted(true);
        FRmotor.setInverted(false);
        BLmotor.setInverted(true);
        BRmotor.setInverted(false);

        FRmotor.setRunMode(Motor.RunMode.RawPower);
        FLmotor.setRunMode(Motor.RunMode.RawPower);
        BLmotor.setRunMode(Motor.RunMode.RawPower);
        BRmotor.setRunMode(Motor.RunMode.RawPower);

        ShooterMotor = new MotorEx(hwMap, "ShooterMotor", Motor.GoBILDA.BARE);

        ShooterMotor.setInverted(false);

        FIntakeMotor = new MotorEx(hwMap, "FIntake", Motor.GoBILDA.BARE);
        BIntakeMotor = new MotorEx(hwMap, "FIntake", Motor.GoBILDA.BARE);

        FIntakeMotor.setInverted(true);
        BIntakeMotor.setInverted(false);


        RampServos = new ServoExGroup(
                new ServoEx(hwMap, "LRampServo", 0, 300).setInverted(true),
                new ServoEx(hwMap, "RRampServo", 0, 300).setInverted(false)
        );

        TurretServos = new ServoExGroup(
                new ServoEx(hwMap, "LTurretServo", 0, 360).setInverted(true),
                new ServoEx(hwMap, "LTurretServo", 0, 360).setInverted(false)
        );

        GateServo = new ServoEx(hwMap, "GateServo", 0, 360).setInverted(false);

        intake = new Intake(FIntakeMotor, BIntakeMotor, GateServo, RampServos);
        shooter = new Shooter(ShooterMotor, TurretServos);

        //Actuator start position
        intake.setGateServo(Constants.GATE_CLOSE);
        intake.setRampServos(Constants.RAMP_UP);
        intake.setIntake(Constants.IntakeState.STOP);

    }

    public void initTeleop(HardwareMap hwMap) {
        globalInit(hwMap);
        TurretServos.set(0);
    }

    public void initAuto(HardwareMap hwMap) {
        globalInit(hwMap);
        TurretServos.set(180);

    }

}
