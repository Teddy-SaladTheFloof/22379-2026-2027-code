package org.firstinspires.ftc.teamcode.ExampleLinearCode;

import com.seattlesolvers.solverslib.hardware.motors.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(group = "R3P2 Examples", name = "ExampleOpMode")
public class ExampleOpMode_Linear extends LinearOpMode {
    Motor shootMotor;
    Shooter shooter;
    Motor frontLeftMotor, frontRightMotor, backLeftMotor,backRightMotor;
    Chassis chassis;
    IMU imu;
    Motor intakeMotor;
    Motor indexMotor;
    Indexer index;
    Agitator agitator;
    CRServo servo;
    double forwardSpeed, turnSpeed,strafeSpeed, gyroAngle;

    @Override
    public void runOpMode() throws InterruptedException {

        /* Left Drive Motor: 0
           Right Drive Motor: 1
           Shooter Motor: 2
           Hex Motor (indexer): 3
           Servo (agitator):0
         */
        frontLeftMotor = new Motor(hardwareMap, "frontLeftMotor");
        frontRightMotor = new Motor(hardwareMap, "frontRightMotor");
        backLeftMotor = new Motor(hardwareMap, "backLeftMotor");
        backRightMotor = new Motor(hardwareMap, "backRightMotor");
        chassis = new Chassis(frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor);

        imu = hardwareMap.get(IMU.class, "imu");

        shootMotor = new Motor(hardwareMap, "ShootMotor");
        shooter = new Shooter(shootMotor);

        intakeMotor = new Motor(hardwareMap, "intakeMotor");

        indexMotor = new Motor(hardwareMap, "IndexerMotor");
        index = new Indexer(indexMotor);

        servo = new CRServo(hardwareMap, "AgitatorServo");

        agitator = new Agitator(servo);
        waitForStart();

        while (opModeIsActive()) {

            // Get drive data from controller
            forwardSpeed = gamepad1.left_stick_y;
            turnSpeed = gamepad1.right_stick_x;
            strafeSpeed = gamepad1.left_stick_x;
            gyroAngle = imu.getRobotYawPitchRollAngles().getYaw();
            chassis.drive(forwardSpeed, turnSpeed, strafeSpeed, gyroAngle);

            // Make the shooter spin
            if (gamepad2.right_bumper) {
                shootMotor.set(-0.8);
            } else if (gamepad2.left_bumper) {
                shootMotor.set(-0.7);
            } else {
                shootMotor.set(gamepad2.left_stick_y);
            }

            if (gamepad2.left_bumper) {
                intakeMotor.set(-0.8);
            } else {
                intakeMotor.set(0);
            }

            if (gamepad2.x) {
                indexMotor.set(0.5);
                servo.set(-1);
            } else if (gamepad2.a) {
                indexMotor.set(-0.5);
                servo.set(1);
            } else {
                indexMotor.set(0);
                servo.set(0);
            }
        }
    }
}

