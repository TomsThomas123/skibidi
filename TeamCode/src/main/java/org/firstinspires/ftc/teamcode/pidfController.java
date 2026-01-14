package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.MotorFeedforward;
import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.controller.PIDFController;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;



@TeleOp(name="pidf", group="pidf")

public class pidfController extends OpMode {

    DcMotorEx motor;


    double kP = 225;
    double kI = 0.000;
    double kD = 0.000;
    double kV = 13.99;




    ElapsedTime timer = new ElapsedTime();
    private double lastError = 0;

    @Override
    public void init(){
        motor = hardwareMap.get(DcMotorEx.class, "outake2");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setVelocityPIDFCoefficients(kP,kI,kD,kV);



    }


    @Override
    public void loop() {

        double state = motor.getVelocity();
        telemetry.addData("Current Velocity:  Target:", "%.7f, %.7f", state, 1500.0);
        telemetry.update();



        motor.setVelocity(1500);





    }


}