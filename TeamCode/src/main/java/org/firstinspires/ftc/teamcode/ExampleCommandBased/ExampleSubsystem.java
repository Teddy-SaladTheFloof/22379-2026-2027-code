package org.firstinspires.ftc.teamcode.ExampleCommandBased;

import com.seattlesolvers.solverslib.command.Subsystem;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.hardware.motors.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ExampleSubsystem extends SubsystemBase {
    //Make your objects here
    HardwareMap hardwareMap;
    Motor exampleMotor = hardwareMap.get(Motor.class, "MotorName");
    public ExampleSubsystem(){
        //Init code goes here
    }
    //methods for commands go here
    public void setMotorPower(double speed){
        exampleMotor.set(speed);
    }

    @Override
    public void periodic() {
        super.periodic();
        //Things that run over and over again go here
    }
}


