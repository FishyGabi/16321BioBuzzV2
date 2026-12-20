package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.globals.RobotBiobuzzV2;
import org.firstinspires.ftc.teamcode.globals.Constants;

@TeleOp
public class Teleop extends CommandOpMode {
    public GamepadEx driver;
    public GamepadEx operator;
    private RobotBiobuzzV2 robot;

    @Override
    public void initialize() {
        robot = new RobotBiobuzzV2(Constants.OpModeType.TELEOP, hardwareMap);

        super.reset();

        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);

        Trigger rightTrigger = new Trigger(
                () -> operator.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > Constants.TRIGGER_DEAD_ZONE
        );

        Trigger leftTrigger = new Trigger(
                () -> operator.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > Constants.TRIGGER_DEAD_ZONE
        );

        //COMMAND BINDING
        //Driver

        //Operator
        //intake
        operator.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(new InstantCommand(() -> robot.intake.setIntake(Constants.IntakeState.FORWARD)));
        operator.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whenPressed(new InstantCommand(() -> robot.intake.setIntake(Constants.IntakeState.STOP)));
        rightTrigger.whenActive(new InstantCommand(() -> robot.intake.setIntake(Constants.IntakeState.SHOOT))).whenInactive(new InstantCommand(() -> robot.intake.setIntake(Constants.IntakeState.STOP)));
        leftTrigger.whenActive(new InstantCommand(() -> robot.intake.setIntake(Constants.IntakeState.REVERSE))).whenInactive(new InstantCommand(() -> robot.intake.setIntake(Constants.IntakeState.STOP)));

        //shooter
        operator.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new InstantCommand(() -> robot.shooter.setFlywheelPoint(Constants.InvariableShooterPower)));
        operator.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(new InstantCommand(() -> robot.shooter.setFlywheelPoint(0)));

    }

    @Override
    public void run() {

    }
}
