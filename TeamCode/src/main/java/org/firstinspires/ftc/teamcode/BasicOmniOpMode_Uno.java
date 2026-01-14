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

@TeleOp(name="tele op with RR", group="Linear OpMode")
public class BasicOmniOpMode_Uno extends LinearOpMode {

    // Declare OpMode members for each of the 4 motors.
    private ElapsedTime runtime = new ElapsedTime();

    // RoadRunner drive
    private MecanumDrive drive;
    private Action goToAction = null;
    private boolean autoDriving = false;
    private boolean odometryStarted = false;

    // Subsystem motors
    private DcMotor intake = null;
    private DcMotorEx outake2 = null;
    private DcMotor transfer1 = null;
    private DcMotor stopx = null;
    private Servo stop = null;

    @Override
    public void runOpMode() {

        // Initialize RoadRunner drive (this handles the drive motors)
        Pose2d startPose = new Pose2d(0, 0, 0);
        drive = new MecanumDrive(hardwareMap, startPose);

        // Initialize subsystem hardware
        intake = hardwareMap.get(DcMotor.class, "intake");
        outake2 = hardwareMap.get(DcMotorEx.class, "outake2");
        outake2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outake2.setVelocityPIDFCoefficients(225, 0, 0, 13.99);
        transfer1 = hardwareMap.get(DcMotor.class, "transfer99");
        stop = hardwareMap.get(Servo.class, "stop");
        stopx = hardwareMap.get(DcMotor.class, "stopf");

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized with RoadRunner");
        telemetry.addData("INFO", "Press START on Gamepad1 to begin odometry tracking");
        telemetry.update();

        waitForStart();
        runtime.reset();

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            // =========================
            // START ODOMETRY TRACKING
            // =========================
            if(!odometryStarted){
                telemetry.addData("STATUS", "WAITING FOR GAMEPAD1.START");
                telemetry.addData("INFO", "Press START to begin odometry tracking");
                telemetry.update();

                if(gamepad1.start){
                    odometryStarted = true;
                    telemetry.addData("STATUS", "ODOMETRY ACTIVE");
                    telemetry.update();
                }

                // Allow manual drive even before odometry starts
                double axial = -gamepad1.left_stick_y;
                double lateral = gamepad1.left_stick_x;
                double yaw = gamepad1.right_stick_x;

                drive.setDrivePowers(
                        new PoseVelocity2d(
                                new Vector2d(axial, lateral),
                                yaw
                        )
                );

                // Skip the rest of the loop until odometry starts
                continue;
            }

            // =========================
            // UPDATE ROADRUNNER (only after odometry started)
            // =========================
            drive.updatePoseEstimate();
            Pose2d pose = drive.localizer.getPose();

            // =========================
            // AUTO DRIVE BUTTONS
            // =========================
            // DPAD RIGHT - Original position
            if(gamepad1.dpad_right && !autoDriving){

                goToAction = drive.actionBuilder(pose)
                        .strafeTo(new Vector2d(58, 11))
                        .turnTo(Rotation2d.fromDouble(Math.toRadians(24)))
                        .build();

                autoDriving = true;
            }

            // DPAD LEFT - New position
            if(gamepad1.dpad_left && !autoDriving){

                goToAction = drive.actionBuilder(pose)
                        .splineToLinearHeading(new Pose2d(new Vector2d(58,-11), Math.toRadians(-4)), Math.toRadians(24))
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
            // MANUAL DRIVE (only when NOT auto)
            // =========================
            if(!autoDriving){
                double axial = -gamepad1.left_stick_y;
                double lateral = gamepad1.left_stick_x;
                double yaw = gamepad1.right_stick_x;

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
                outake2.setVelocity(1925);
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

            // REMOVED OLD DPAD_LEFT OUTTAKE CONTROL - now used for auto-nav

            if (gamepad2.y) {
                transfer1.setPower(-1);
            }

            // Default transfer off
            transfer1.setPower(0);

            if (gamepad2.square) {
                outake2.setPower(-1);
            }

            // Show telemetry
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Odometry", odometryStarted ? "TRACKING" : "WAITING");
            telemetry.addData("X", pose.position.x);
            telemetry.addData("Y", pose.position.y);
            telemetry.addData("Heading", Math.toDegrees(pose.heading.toDouble()));
            telemetry.addData("AutoDriving", autoDriving);
            telemetry.update();
        }
    }
}