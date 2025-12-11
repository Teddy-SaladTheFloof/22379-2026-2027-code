package org.firstinspires.ftc.teamcode.ExampleLinearCode;
import com.arcrobotics.ftclib.hardware.motors.CRServo;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.Servo;

public class Agitator {

    CRServo servo;

    public Agitator(CRServo servo) {
        this.servo = servo;
    }
}
