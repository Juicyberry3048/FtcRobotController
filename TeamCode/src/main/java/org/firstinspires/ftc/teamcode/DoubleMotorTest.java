package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp
public class DoubleMotorTest extends OpMode {
    DcMotorEx flywheel;
    DcMotorEx flywheel2;
    private static final double MOTOR_TICKS_PER_REV = 28.0;
    public void init()
    {
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");
    }
    public void loop()
    {
        double ticksPerSec = flywheel.getVelocity();
        double motorRpm = ticksPerSec / MOTOR_TICKS_PER_REV * 60.0/3;
        double ticksPerSec2 = flywheel2.getVelocity();
        double motorRpm2 = ticksPerSec2 / MOTOR_TICKS_PER_REV * 60.0/3;
        flywheel.setPower(1);
        flywheel2.setPower(1);
        telemetry.addData("flywheel 1", motorRpm);
        telemetry.addData("flywheel 2", motorRpm2);
        telemetry.update();
    }
}
