package org.firstinspires.ftc.teamcode.hardware;


import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;


import androidx.annotation.NonNull;


import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;


public class Stop {


    private DcMotor stop;
    private OpMode myOpMode;


    public Stop(OpMode opMode) {
        myOpMode = opMode;


    }
    public void init() {
        stop = myOpMode.hardwareMap.get(DcMotor.class, "stopf");
    }
    public class nox implements Action {
        private boolean initialized = false;


        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            stop.setPower(1);
            return false;
        }
    }
    public Action nox() {
        return new nox();
    }


    public class Stopy implements Action {
        private boolean initialized = false;


        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            stop.setPower(-0.5);
            return false;
        }
    }
    public Action Stopy() {
        return new Stopy();
    }
    public class Stopx implements Action {
        private boolean initialized = false;


        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            stop.setPower(0);
            return false;
        }
    }
    public Action Stopx() {
        return new Stopx();
    }
}

