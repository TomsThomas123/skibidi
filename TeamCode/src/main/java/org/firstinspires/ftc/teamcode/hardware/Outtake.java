package org.firstinspires.ftc.teamcode.hardware;


import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;


import androidx.annotation.NonNull;


import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import javax.annotation.Nonnull;


public class Outtake {


    private DcMotorEx Outtake;
    private OpMode myOpMode;


    public Outtake(OpMode opMode) {
        myOpMode = opMode;


    }
    public void init() {
        Outtake = myOpMode.hardwareMap.get(DcMotorEx.class, "outake2");
        Outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Outtake.setVelocityPIDFCoefficients(225,0,0,13.99);
    }


    public class Outtakeforeward implements Action {
        private boolean initialized = false;


        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            Outtake.setVelocity(2020);
            return false;
        }
    }
    public Action Outakeforeward() { return new Outtakeforeward(); }
    public class Outtakeforewardless implements Action {
        private boolean initialized = false;


        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            Outtake.setVelocity(2000);
            return false;
        }
    }
    public Action Outakeforewardless() { return new Outtakeforewardless(); }
    public class Stop implements Action {
        private boolean initialized = false;


        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            Outtake.setPower(0);
            return false;
        }
    }
    public Action Stop() {return new Stop();}
}

