package org.firstinspires.ftc.teamcode.ExampleLinearCode;

import com.arcrobotics.ftclib.hardware.motors.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(group = "R3P2 Examples", name = "ExampleOpMode")
public class ExampleOpMode_Linear extends LinearOpMode {
    Motor shootMotor;
    Shooter shooter;
    Motor driveMotor1;
    Motor driveMotor2;
    Chassis chassis;
    Motor indexMotor;
    Indexer index;
    Agitator agitator;
    CRServo servo;
    double forwardSpeed;
    double turnSpeed;

    @Override
    public void runOpMode() throws InterruptedException {

        /* Left Drive Motor: 0
           Right Drive Motor: 1
           Shooter Motor: 2
           Hex Motor (indexer): 3
           Servo (agitator):0
         */
        driveMotor1 = hardwareMap.get(Motor.class, "driveMotor1");
        driveMotor2 = hardwareMap.get(Motor.class,"driveMotor2");
        chassis = new Chassis(driveMotor1, driveMotor2);

        shootMotor = hardwareMap.get(Motor.class, "ShootMotor");
        shooter = new Shooter(shootMotor);

        indexMotor = hardwareMap.get(Motor.class, "IndexerMotor");
        index = new Indexer(indexMotor);

        servo = hardwareMap.get(CRServo.class, "AgitatorServo");
        agitator = new Agitator(servo);
        waitForStart();

        while(opModeIsActive()){

            // Get drive data from controller
            forwardSpeed = gamepad1.left_stick_y;
            turnSpeed = gamepad1.right_stick_x;
            chassis.drive(forwardSpeed, turnSpeed);

            // Make the shooter spin
            if(gamepad2.b) {
                shootMotor.set(1);
            } else{
                shootMotor.set(0);
            }
            // Make the indexer and servo spin
            if (gamepad2.a) {
                indexMotor.set(1);
                servo.set(1);
            } else {
                indexMotor.set(0);
                servo.set(0);
            }

        }
        }
    }

