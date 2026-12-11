package org.firstinspires.ftc.teamcode.ExampleLinearCode;

import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.hardware.motors.Motor;

public class Chassis {
    Motor frontLeftMotor;
    Motor frontRightMotor;
    Motor backLeftMotor;
    Motor backRightMotor;
    MecanumDrive drive;
    public Chassis(Motor frontLeftMotor, Motor frontRightMotor, Motor backLeftMotor, Motor backRightMotor) {
        this.frontLeftMotor = frontLeftMotor;
        this.frontRightMotor = frontRightMotor;
        this.backLeftMotor = backLeftMotor;
        this.backRightMotor = backRightMotor;
        this.drive = new MecanumDrive(frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor);
    }

    public void drive(double forwardSpeed, double turnSpeed, double strafeSpeed, double gyroAngle) {
        backRightMotor.setInverted(true);
        frontRightMotor.setInverted(true);
        drive.driveFieldCentric(strafeSpeed, forwardSpeed, turnSpeed, gyroAngle);

    }
}

