package org.firstinspires.ftc.teamcode.Reference;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
@Disabled
@TeleOp
public class LedTest extends OpMode {
    public Servo lightOne;
    public Servo lightTwo;
    @Override
    public void init()
    {
        lightOne = hardwareMap.get(Servo.class, "lightOne");
        lightTwo = hardwareMap.get(Servo.class, "lightTwo");
        lightOne.setPosition(.388);
        lightTwo.setPosition(.388);
        /*
    Black – 0
    Red – 0.279
    Orange – 0.333
    Gold – 0.357
    Yellow – 0.388
    Sage – 0.444
    Green – 0.500
    Azure – 0.555
    Blue – 0.611
    Indigo – 0.666
    Violet – 0.722
    White – 1
        */
    }
    @Override
    public void loop()
    {
        lightOne.setPosition(.279);
        lightTwo.setPosition(.611);
        lightOne.setPosition(.611);
        lightTwo.setPosition(.279);


    }
}
