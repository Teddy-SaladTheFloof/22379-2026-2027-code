package org.firstinspires.ftc.teamcode.ExampleLinearCode;
import com.seattlesolvers.solverslib.hardware.motors.CRServo;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.Servo;

public class Agitator {

    CRServo servo;

    public Agitator(CRServo servo) {
        this.servo = servo;
    }
}
