package org.firstinspires.ftc.teamcode.opmode;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;

import org.firstinspires.ftc.teamcode.globals.Constants;
import org.firstinspires.ftc.teamcode.globals.RobotBiobuzzV2;

@Configurable
@TeleOp
public class Test extends CommandOpMode {

    private RobotBiobuzzV2 robot;

    //Config Variables
    //shooter
    public static double FlywheelPoint;
    public static double TurretServosPos;

    //intake
    public static double FIntakePower;
    public static double BIntakePower;
    public static double RampPos;
    public static double GatePos;



    @Override
    public void initialize() {
        robot = new RobotBiobuzzV2(Constants.OpModeType.TELEOP, hardwareMap);
        super.reset();
    }

    @Override
    public void run() {
        //TODO: Create Drive class and create motor set for wheels

        //Motors
        robot.shooter.setFlywheelPoint(FlywheelPoint);
        robot.intake.setFIntake(FIntakePower);
        robot.intake.setBIntake(BIntakePower);

        //Servos
        robot.shooter.setTurretServos(TurretServosPos);
        robot.intake.setRampServos(RampPos);
        robot.intake.setGateServo(GatePos);

    }
}
