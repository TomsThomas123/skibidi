/* Copyright (c) 2021 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.Rotation2d;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

@TeleOp(name="tele op with RR + Limelight", group="Linear OpMode")
public class BasicOmniOpmode_Test extends LinearOpMode {

    // Declare OpMode members
    private ElapsedTime runtime = new ElapsedTime();

    // Limelight camera
    private Limelight3A cam;
    double angleFromGoal = 0;
    double limelightX = 0;
    double limelightY = 0;
    double limelightZ = 0;
    boolean limelightHasValidData = false;

    // RoadRunner drive - NOT initialized until button press
    private MecanumDrive drive = null;
    private Action goToAction = null;
    private boolean autoDriving = false;
    private boolean roadRunnerInitialized = false;

    // Drive motors (for manual control before RR init)
    private DcMotorEx frontLeftDrive = null;
    private DcMotorEx backLeftDrive = null;
    private DcMotorEx frontRightDrive = null;
    private DcMotorEx backRightDrive = null;

    // Subsystem motors
    private DcMotor intake = null;
    private DcMotorEx outake2 = null;
    private DcMotor transfer1 = null;
    private DcMotor stopx = null;
    private Servo stop = null;

    @Override
    public void runOpMode() {

        // Initialize Limelight camera
        cam = hardwareMap.get(Limelight3A.class, "cam");
        cam.pipelineSwitch(0);
        cam.start();

        // Initialize drive motors in RUN_WITHOUT_ENCODER mode (no PIDF)
        frontLeftDrive = hardwareMap.get(DcMotorEx.class, "front_Left_drive");
        backLeftDrive = hardwareMap.get(DcMotorEx.class, "back_Left_drive");
        frontRightDrive = hardwareMap.get(DcMotorEx.class, "front_Right_drive");
        backRightDrive = hardwareMap.get(DcMotorEx.class, "back_Right_drive");

        // Set to RUN_WITHOUT_ENCODER - pure voltage control, no PIDF
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Initialize subsystem hardware
        intake = hardwareMap.get(DcMotor.class, "intake");
        outake2 = hardwareMap.get(DcMotorEx.class, "outake2");
        outake2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outake2.setVelocityPIDFCoefficients(225, 0, 0, 13.99);
        transfer1 = hardwareMap.get(DcMotor.class, "transfer99");
        stop = hardwareMap.get(Servo.class, "stop");
        stopx = hardwareMap.get(DcMotor.class, "stopf");

        telemetry.addData("Status", "Initialized");
        telemetry.addData("Drive Mode", "BASIC POWER (No Encoders)");
        telemetry.addData("INFO", "Press DPAD DOWN to enable RoadRunner + Odometry Pods");
        telemetry.update();

        waitForStart();
        runtime.reset();

        while (opModeIsActive()) {

            // =========================
            // LIMELIGHT STATUS AND DATA
            // =========================
            LLStatus status = cam.getStatus();
            LLResult r = cam.getLatestResult();
            if(r != null && r.isValid()){
                Pose3D botpose = r.getBotpose();
                angleFromGoal = botpose.getOrientation().getYaw();
                limelightX = botpose.getPosition().x;
                limelightY = botpose.getPosition().y;
                limelightZ = botpose.getPosition().z;
                limelightHasValidData = true;
            } else {
                limelightHasValidData = false;
            }

            // =========================
            // INITIALIZE ROADRUNNER ON BUTTON PRESS
            // =========================
            if(!roadRunnerInitialized){
                telemetry.addData("STATUS", "⚠ BASIC DRIVE MODE");
                telemetry.addData("Drive Control", "Direct Power (No PIDF)");

                // Display Limelight info
                telemetry.addData("Limelight Name", "%s", status.getName());
                telemetry.addData("LL", "Temp: %.1fC, CPU: %.1f%%, FPS: %d",
                        status.getTemp(), status.getCpu(),(int)status.getFps());
                telemetry.addData("Pipeline", "Index: %d, Type: %s",
                        status.getPipelineIndex(), status.getPipelineType());

                if(limelightHasValidData) {
                    telemetry.addData("AprilTag Status", "✓ DETECTED");
                    telemetry.addData("Limelight X", limelightX);
                    telemetry.addData("Limelight Y", limelightY);
                    telemetry.addData("Limelight Z", limelightZ);
                    telemetry.addData("angle from goal(YAW)", angleFromGoal);
                    telemetry.addData("INFO", "Press DPAD DOWN to use this position");
                } else {
                    telemetry.addData("AprilTag Status", "✗ NOT DETECTED");
                    telemetry.addData("INFO", "Point Limelight at AprilTag");
                }

                if(gamepad1.dpad_down){

                    if(!limelightHasValidData) {
                        telemetry.addData("ERROR", "⚠ No AprilTag Detected!");
                        telemetry.addData("INFO", "Point Limelight at AprilTag first");
                        telemetry.update();
                        sleep(1000);
                    } else {
                        // Stop all motors before switching modes
                        frontLeftDrive.setPower(0);
                        backLeftDrive.setPower(0);
                        frontRightDrive.setPower(0);
                        backRightDrive.setPower(0);

                        // Note: Drive motors stay in RUN_WITHOUT_ENCODER mode
                        // RoadRunner will use odometry pods for localization instead

                        // Use Limelight coordinates for starting position
                        // Convert from meters to inches (Limelight uses meters, RoadRunner typically uses inches)
                        double startX = limelightX * 39.3701; // meters to inches
                        double startY = limelightY * 39.3701; // meters to inches
                        double startHeading = Math.toRadians(angleFromGoal); // convert yaw to radians

                        Pose2d startPose = new Pose2d(startX, startY, startHeading);

                        // Initialize RoadRunner NOW (it will use odometry pods for tracking)
                        drive = new MecanumDrive(hardwareMap, startPose);
                        roadRunnerInitialized = true;

                        telemetry.addData("STATUS", "✓ ROADRUNNER ACTIVE");
                        telemetry.addData("Drive Control", "RoadRunner with Odometry Pods");
                        telemetry.addData("Start X (inches)", startX);
                        telemetry.addData("Start Y (inches)", startY);
                        telemetry.addData("Start Heading (deg)", angleFromGoal);
                        telemetry.update();
                        sleep(500); // Brief pause to show message
                    }
                }

                // Manual drive BEFORE RoadRunner init - BASIC POWER MODE
                double axial = -gamepad1.left_stick_y;
                double lateral = gamepad1.left_stick_x;    // REVERSED strafe
                double yaw =gamepad1.right_stick_x;       // REVERSED turn

                double frontLeftPower = axial + lateral + yaw;
                double frontRightPower = axial - lateral - yaw;
                double backLeftPower = axial - lateral + yaw;
                double backRightPower = axial + lateral - yaw;

                double max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
                max = Math.max(max, Math.abs(backLeftPower));
                max = Math.max(max, Math.abs(backRightPower));

                if (max > 1.0) {
                    frontLeftPower /= max;
                    frontRightPower /= max;
                    backLeftPower /= max;
                    backRightPower /= max;
                }

                // Direct setPower - no PIDF, just voltage control
                frontLeftDrive.setPower(frontLeftPower);
                frontRightDrive.setPower(frontRightPower);
                backLeftDrive.setPower(backLeftPower);
                backRightDrive.setPower(backRightPower);

                telemetry.update();

                // Run subsystems
                runSubsystems();
                continue;
            }

            // =========================
            // ROADRUNNER IS NOW ACTIVE (PIDF ENABLED)
            // =========================

            drive.updatePoseEstimate();
            Pose2d pose = drive.localizer.getPose();

            // =========================
            // AUTO DRIVE BUTTONS
            // =========================
            // DPAD RIGHT - Original position
            if(gamepad1.dpad_right && !autoDriving){

                goToAction = drive.actionBuilder(pose)
                        .strafeTo(new Vector2d(54, 15))
                        .turnTo(Rotation2d.fromDouble(Math.toRadians(-24)))
                        .build();

                autoDriving = true;
            }

            // DPAD LEFT - New position
            if(gamepad1.dpad_left && !autoDriving){

                goToAction = drive.actionBuilder(pose)
                        .strafeTo(new Vector2d(54, -15))
                        .turnTo(Rotation2d.fromDouble(Math.toRadians(24)))
                        .build();

                autoDriving = true;
            }

            // =========================
            // RUN AUTO ACTION
            // =========================
            if(autoDriving && goToAction != null){
                TelemetryPacket packet = new TelemetryPacket();
                boolean running = goToAction.run(packet);

                if(!running){
                    autoDriving = false;
                    goToAction = null;
                }
            }

            // =========================
            // MANUAL DRIVE (RoadRunner control with PIDF)
            // =========================
            if(!autoDriving){
                double axial = -gamepad1.left_stick_y;
                double lateral = -gamepad1.left_stick_x;    // REVERSED strafe
                double yaw = -gamepad1.right_stick_x;       // REVERSED turn

                drive.setDrivePowers(
                        new PoseVelocity2d(
                                new Vector2d(axial, lateral),
                                yaw
                        )
                );
            }

            // =========================
            // SUBSYSTEM CONTROLS
            // =========================
            runSubsystems();

            // Show telemetry
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Drive Mode", "✓ RoadRunner + Odometry Pods");
            telemetry.addData("X", pose.position.x);
            telemetry.addData("Y", pose.position.y);
            telemetry.addData("Heading", Math.toDegrees(pose.heading.toDouble()));
            telemetry.addData("AutoDriving", autoDriving);

            // Display Limelight info during RoadRunner mode too
            telemetry.addData("Limelight Name", "%s", status.getName());
            telemetry.addData("LL", "Temp: %.1fC, CPU: %.1f%%, FPS: %d",
                    status.getTemp(), status.getCpu(),(int)status.getFps());
            telemetry.addData("Limelight X", limelightX);
            telemetry.addData("Limelight Y", limelightY);
            telemetry.addData("Limelight Z", limelightZ);
            telemetry.addData("angle from goal(YAW)", angleFromGoal);

            telemetry.update();
        }
    }

    // =========================
    // SUBSYSTEM CONTROL METHOD
    // =========================
    private void runSubsystems() {
        // Default intake off
        intake.setPower(0);

        // Left bumper - intake only
        if (gamepad1.left_bumper) {
            intake.setPower(1);
        }

        // A button - full scoring sequence
        if (gamepad1.a) {
            intake.setPower(1);
            transfer1.setPower(-1);
            stopx.setPower(1);
            outake2.setVelocity(2200);
        }

        // Right bumper - outtake sequence
        if (gamepad1.right_bumper) {
            outake2.setVelocity(1950);
            intake.setPower(1);
            transfer1.setPower(-1);
            stopx.setPower(1);
        }

        // Gamepad 2 controls
        if (gamepad2.left_bumper) {
            stopx.setPower(-1);
        }

        if (gamepad2.right_bumper) {
            transfer1.setPower(1);
        }

        // Default stopx off
        stopx.setPower(0);

        if (gamepad2.dpad_up) {
            outake2.setVelocity(2200);
            intake.setPower(-1);
            transfer1.setPower(1);
            stopx.setPower(-1);
        }

        // Default outtake velocity
        outake2.setVelocity(2200);

        if (gamepad2.y) {
            transfer1.setPower(-1);
        }

        // Default transfer off
        transfer1.setPower(0);

        if (gamepad2.square) {
            outake2.setPower(-1);
        }
    }
}