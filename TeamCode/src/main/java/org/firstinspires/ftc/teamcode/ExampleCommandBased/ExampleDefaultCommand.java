package org.firstinspires.ftc.teamcode.ExampleCommandBased;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.Subsystem;

public class ExampleDefaultCommand extends CommandBase {
    ExampleSubsystem subsystem;
    public ExampleDefaultCommand(ExampleSubsystem subsystem){
        this.subsystem = subsystem;
        addRequirements((Subsystem) subsystem);
    }


    @Override
    public void initialize() {
        super.initialize();
        subsystem.setMotorPower(0);
    }
}
