package org.firstinspires.ftc.teamcode.ExampleLinearCode;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.hardware.motors.CRServo;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous
public class RedAuto extends LinearOpMode {

    int waitTime = 1000;
    Motor shootMotor;
    Shooter shooter;
    Motor frontLeftMotor;
    Motor frontRightMotor;
    Motor backLeftMotor;
    Motor backRightMotor;
    Chassis chassis;
    Motor indexMotor;
    Indexer index;
    Agitator agitator;
    CRServo servo;


    @Override
    public void runOpMode() throws InterruptedException {

        frontLeftMotor = new Motor(hardwareMap, "frontLeftMotor");
        frontRightMotor = new Motor(hardwareMap, "frontRightMotor");
        backLeftMotor = new Motor(hardwareMap, "backLeftMotor");
        backRightMotor = new Motor(hardwareMap, "backRightMotor");
        chassis = new Chassis(frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor);

        shootMotor = new Motor(hardwareMap, "ShootMotor");
        shooter = new Shooter(shootMotor);

        indexMotor = new Motor(hardwareMap, "IndexerMotor");
        index = new Indexer(indexMotor);

        servo = new CRServo(hardwareMap, "AgitatorServo");
        agitator = new Agitator(servo);
        waitForStart();

        while (opModeIsActive()) {
            // Shoot 3 balls
            shooter.shootMotor.set(-0.9);
            sleep(5000);
            // Drive out of starting zone
            chassis.drive(0.5, 0,0,0);
            sleep(1500);
            // Stop driving
            chassis.drive(0, 0,0,0);

            for (int i = 0; i <= 3; i++) {
                index.indexMotor.set(-0.5);
                agitator.servo.set(1);
                sleep(800);
                index.indexMotor.set(0);
                agitator.servo.set(0);
                sleep(3000);
            }
            // Wait enough time to shoot
            // sleep(5000);
            // Stop the shooter
            shooter.shootMotor.set(0);
            index.indexMotor.set(0);
            agitator.servo.set(0);
            /* Wait enough time to drive out of zone before stopping.
             Test for exact values */

            chassis.drive(-0.5, -0.3,0,0);
            sleep(800);
            chassis.drive(0,0,0,0);
        }
    }
}