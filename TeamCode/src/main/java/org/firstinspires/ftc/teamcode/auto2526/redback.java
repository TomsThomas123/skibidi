package org.firstinspires.ftc.teamcode.auto2526;








// RR-specific imports




import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;




import org.firstinspires.ftc.teamcode.MecanumDrive;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import org.firstinspires.ftc.teamcode.hardware.Stop;
import org.firstinspires.ftc.teamcode.hardware.Transfer;
import org.firstinspires.ftc.teamcode.hardware.Outtake;
import org.firstinspires.ftc.teamcode.hardware.InTake;








@Config
@Autonomous(name = "redback12", group = "Autonomous")
public class redback extends LinearOpMode {
    Pose2d startPose;
    MecanumDrive drive;




    Outtake outtake = new Outtake(this);
    Transfer transfer = new Transfer(this);
    InTake inTake= new InTake(this);
    Stop stop= new Stop(this);











    @Override
    public void runOpMode() throws InterruptedException {
        startPose = new Pose2d(62, 15, Math.toRadians(0));
        drive = new MecanumDrive(hardwareMap, startPose);
        TrajectoryActionBuilder build = drive.actionBuilder(startPose)
                .afterTime(0.1, outtake.Outakeforeward())
                .splineToLinearHeading(new Pose2d(new Vector2d(54,15), Math.toRadians(-23.5)), Math.toRadians(-23.5))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(2.6)
                .afterTime(0.1, transfer.Stopo())


                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())


                .splineToLinearHeading(new Pose2d(new Vector2d(20,15), Math.toRadians(-90)), Math.toRadians(-90))
                .strafeTo(new Vector2d(20,56))
                .strafeTo(new Vector2d(20,30))


                .splineToLinearHeading(new Pose2d(new Vector2d(54,15), Math.toRadians(-23.5)), Math.toRadians(-23.5))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.6)
                .afterTime(0.1, transfer.Stopo())


                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .turn(Math.toRadians(-90))
                .strafeTo(new Vector2d(70,60))
                .strafeTo(new Vector2d(75,60))
                .strafeTo(new Vector2d(54,30))
                .splineToLinearHeading(new Pose2d(new Vector2d(54,15), Math.toRadians(-24)), Math.toRadians(-24))

                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(2)
                .afterTime(0.1, transfer.Stopo())


                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .splineToLinearHeading(new Pose2d(new Vector2d(46,20), Math.toRadians(-90)), Math.toRadians(-90))
                .strafeTo(new Vector2d(46,56))
                .strafeTo(new Vector2d(46,56))
                .splineToLinearHeading(new Pose2d(new Vector2d(54,14), Math.toRadians(-24.3)), Math.toRadians(-24.3))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(2)
                .afterTime(0.1, transfer.Stopo())


                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())


                ;







        outtake.init();
        transfer.init();
        stop.init();
        inTake.init();
        int position= 1;
        while (!isStopRequested() && !opModeIsActive()) {
            Actions.runBlocking(new SequentialAction(




            ));








        }




        waitForStart();
        Actions.runBlocking(new SequentialAction(
                build.build()
        ));




































    }




}









