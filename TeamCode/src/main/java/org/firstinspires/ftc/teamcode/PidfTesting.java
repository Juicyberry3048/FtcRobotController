package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
@Disabled
@TeleOp
public class PidfTesting extends OpMode {
    DcMotorEx flywheel;
    private Servo nGate; //EH servo port 4
    private Servo pGate; //EH servo port 5

    double flywheelVelocity = 1740;

    double F = 0;
    double P = 0;
    //double I = 0;

    double[] stepSizes = {10.0, 1.0, 0.1, 0.01, 0.001};
    int stepIndex = 1;

    @Override
    public void init()
    {
        nGate = hardwareMap.get(Servo.class, "nGate");
        pGate = hardwareMap.get(Servo.class, "pGate");
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheel.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
    }

    @Override
    public void loop()
    {
        if(gamepad1.right_bumper)
        {
            nGate.setPosition(0.5);
        }
        else
        {
            nGate.setPosition(1);
        }
        if(gamepad1.left_bumper)
        {
            pGate.setPosition(0.4);
        }
        else
        {
            pGate.setPosition(0.5);
        }
        //increment steps
        if (gamepad1.bWasPressed())
        {
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        //change P, I and F
        if (gamepad1.dpadLeftWasPressed())
        {
            F -= stepSizes[stepIndex];
        }
        if (gamepad1.dpadRightWasPressed())
        {
            F += stepSizes[stepIndex];
        }

        if (gamepad1.dpadUpWasPressed())
        {
            P += stepSizes[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed())
        {
            P -= stepSizes[stepIndex];
        }
        /*
        if (gamepad1.backWasPressed())
        {
            I -= stepSizes[stepIndex];
        }
        if (gamepad1.startWasPressed())
        {
            I += stepSizes[stepIndex];
        }
        */
        //set new pidf coefficients every loop
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheel.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        //set velocity
        flywheel.setVelocity(flywheelVelocity);

        double curVelocity = flywheel.getVelocity();
        double error = flywheelVelocity - curVelocity;
        double percentError = (error / flywheelVelocity) * 100;

        telemetry.addData("Error Percentage", "%.2f%%", percentError);
        telemetry.addData("Target Velocity", flywheelVelocity);
        telemetry.addData("Current Velocity", "%2f", curVelocity);
        telemetry.addData("Error", "%2f", error);
        telemetry.addLine("------------------------------------------------");
        telemetry.addData("Tuning P", "%4f", P);
        //telemetry.addData("Tuning I", "%4f", I);
        telemetry.addData("Tuning F", "%4f", F);
        telemetry.addData("Step Size", "%4f (B Button)", stepSizes[stepIndex]);
    }
}
