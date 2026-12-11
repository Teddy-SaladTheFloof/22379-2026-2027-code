package org.firstinspires.ftc.teamcode.ExampleCommandBased;

import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys.Button;

public class OI {
    GamepadEx driver, operator;
    public OI(GamepadEx driver, GamepadEx operator){
        this.driver = driver;
        this.operator = operator;
    }
    public GamepadButton intake(){
        return new GamepadButton(
                operator, Button.A
        );
    }
}




