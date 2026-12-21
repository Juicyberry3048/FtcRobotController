package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.pedropathing.ivy.Command;

public class Shooter {
    private DcMotorEx flywheel;
    private DcMotor intake;
    private Servo nGate;
    private Servo pGate;

    private double targetVelocity = 1740;
    private boolean shooting = false;
    private ElapsedTime shootTimer = new ElapsedTime();

    private double shootingDuration = 2;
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
    public void startShooting()
    {
        if (shooting || !isAtSpeed())
        {
            return;
        }

        openPGate();
        startIntake(-0.5);

        shootTimer.reset();
        shooting = true;
    }
    public void updateShooting()
    {
        if (!shooting)
        {
            return;
        }

        if (shootTimer.seconds() >= shootingDuration)
        {
            closePGate();
            stopIntake();

            shooting = false;
        }
    }
    public boolean isShooting()
    {
        return shooting;
    }
    public Command shootCommand(double duration) {

        return Command.build()

                .setStart(() -> {
                    shooting = false;
                })

                .setExecute(() -> {

                    // Only open the gate when flywheel is ready
                    if (!shooting && isAtSpeed()) {

                        openPGate();
                        startIntake(-0.5);

                        shootTimer.reset();
                        shooting = true;
                    }
                })

                .setDone(() -> {

                    // Don't finish until shooting has started
                    // and the feeding duration has elapsed
                    return shooting && shootTimer.seconds() >= duration;
                })

                .setEnd(endCondition -> {
                    closePGate();
                    stopIntake();
                    shooting = false;
                });
    }
}
