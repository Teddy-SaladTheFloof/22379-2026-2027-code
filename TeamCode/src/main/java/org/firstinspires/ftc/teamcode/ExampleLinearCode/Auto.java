package org.firstinspires.ftc.teamcode.ExampleLinearCode;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.hardware.motors.CRServo;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

// This class is testing autonomous based on things i learned from Anton/drive strategy
// This wont be accurate or good, just a first attempt at auto code
@Autonomous
public class Auto extends LinearOpMode {

    int waitTime = 5000;
    Motor shootMotor;
    Shooter shooter;
    Motor driveMotor1;
    Motor driveMotor2;
    Chassis chassis;
    Motor indexMotor;
    Indexer index;
    Agitator agitator;
    CRServo servo;


    @Override
    public void runOpMode() throws InterruptedException {

        driveMotor1 = hardwareMap.get(Motor.class, "driveMotor1");
        driveMotor2 = hardwareMap.get(Motor.class, "driveMotor2");
        chassis = new Chassis(driveMotor1, driveMotor2);

        shootMotor = hardwareMap.get(Motor.class, "ShootMotor");
        shooter = new Shooter(shootMotor);

        indexMotor = hardwareMap.get(Motor.class, "IndexerMotor");
        index = new Indexer(indexMotor);

        servo = hardwareMap.get(CRServo.class, "AgitatorServo");
        agitator = new Agitator(servo);
        waitForStart();

        while (opModeIsActive()) {
            // Shoot 3 balls
            shooter.shootMotor.set(1);
            index.indexMotor.set(1);
            agitator.servo.set(1);
            // Wait enough time to shoot
            new WaitCommand(waitTime);
            // Stop the shooter
            shooter.shootMotor.set(0);
            index.indexMotor.set(0);
            agitator.servo.set(0);
            // Drive out of starting zone
            chassis.drive(-10, 0);
            /* Wait enough time to drive out of zone before stopping.
             Test for exact values */
            new WaitCommand(waitTime);
            // Stop driving
            chassis.drive(0,0);
        }
    }
}