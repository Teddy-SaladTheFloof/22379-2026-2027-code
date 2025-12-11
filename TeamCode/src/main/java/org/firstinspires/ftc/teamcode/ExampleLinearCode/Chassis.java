package org.firstinspires.ftc.teamcode.ExampleLinearCode;

import com.arcrobotics.ftclib.drivebase.DifferentialDrive;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Chassis {
    Motor driveMotor1;
    Motor driveMotor2;
    DifferentialDrive Drive;
    public Chassis(Motor driveMotor1, Motor driveMotor2) {
     this.driveMotor1 = driveMotor1;
     this.driveMotor2 = driveMotor2;
     DifferentialDrive Drive = new DifferentialDrive(driveMotor1, driveMotor2);
    }

    public void drive(double forwardSpeed, double turnSpeed) {
        Drive.arcadeDrive(forwardSpeed,  turnSpeed);
    }
}

