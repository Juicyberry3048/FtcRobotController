package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
public class Shooter {
    private DcMotorEx flywheel;
    private DcMotor intake;
    private Servo nGate;
    private Servo pGate;

    private double targetVelocity = 1740;

    public Shooter(HardwareMap hardwareMap)
    {
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        intake = hardwareMap.get(DcMotor.class, "intake");
        nGate = hardwareMap.get(Servo.class, "nGate");
        pGate = hardwareMap.get(Servo.class, "pGate");

        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    // Start flywheel
    public void startFlywheel()
    {
        flywheel.setVelocity(targetVelocity);
    }

    // Change target flywheel velocity
    public void setTargetVelocity(double velocity)
    {
        targetVelocity = velocity;
        flywheel.setVelocity(targetVelocity);
    }

    // Check if flywheel is up to speed
    public boolean isAtSpeed()
    {
        return Math.abs(flywheel.getVelocity() - targetVelocity) < 40;
    }

    // Stop flywheel
    public void stopFlywheel()
    {
        flywheel.setVelocity(0);
    }

    // Intake controls
    public void startIntake(double power)
    {
        intake.setPower(power);
    }
    public void stopIntake()
    {
        intake.setPower(0);
    }

    //gate controls
    public void openNGate()
    {
        nGate.setPosition(0.5);
    }
    public void closeNGate()
    {
        nGate.setPosition(1);
    }
    public void openPGate()
    {
        pGate.setPosition(0.4);
    }
    public void closePGate()
    {
        pGate.setPosition(0.5);
    }
    //stop everything
    public void stopEverything()
    {
        flywheel.setVelocity(0);
        intake.setPower(0);
    }
}
