package org.firstinspires.ftc.teamcode.ExampleLinearCode;

import com.qualcomm.robotcore.hardware.Servo;

public class Turret {
    double min = 0.0;
    double max = 1.0;
    Servo servo;
    public Turret(double min, double max) {
        this.min = min;
        this.max = max;
    }
}