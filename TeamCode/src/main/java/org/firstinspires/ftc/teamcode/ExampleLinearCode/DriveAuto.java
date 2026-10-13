package org.firstinspires.ftc.teamcode.ExampleLinearCode;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.hardware.motors.CRServo;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

// This class is testing autonomous based on things I learned from Anton/drive strategy
// This won't be accurate or good, just a first attempt at auto code
@Autonomous
public class DriveAuto extends LinearOpMode {

    int waitTime = 1000;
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
        waitForStart();

        while (opModeIsActive()) {
            // Drive out of starting zone
            chassis.drive(-0.9, 0.01);
            /* Wait enough time to drive out of zone before stopping.
             Test for exact values */
            new WaitCommand(waitTime);
            // Stop driving
            chassis.drive(0,0);
        }
    }
}
