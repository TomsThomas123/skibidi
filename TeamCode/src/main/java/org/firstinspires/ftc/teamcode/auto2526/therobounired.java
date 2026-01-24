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

import org.firstinspires.ftc.teamcode.hardware.Stop;
import org.firstinspires.ftc.teamcode.hardware.Transfer;
import org.firstinspires.ftc.teamcode.hardware.Outtake;
import org.firstinspires.ftc.teamcode.hardware.InTake;








@Config
@Autonomous(name = "therobouniblue", group = "Autonomous")
public class therobounired extends LinearOpMode {
    Pose2d startPose;
    MecanumDrive drive;




    Outtake outtake = new Outtake(this);
    Transfer transfer = new Transfer(this);
    InTake inTake= new InTake(this);
    Stop stop= new Stop(this);











    @Override
    public void runOpMode() throws InterruptedException {
        startPose = new Pose2d(62, -15, 0);
        drive = new MecanumDrive(hardwareMap, startPose);
        TrajectoryActionBuilder build = drive.actionBuilder(startPose)
                .afterTime(0.1, outtake.Outakeforeward())
                .splineToLinearHeading(new Pose2d(new Vector2d(54,-15), Math.toRadians(24)), Math.toRadians(24))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())

                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .turnTo(Math.toRadians(100))
                .strafeTo(new Vector2d(51,-75))
                .strafeTo(new Vector2d(56,-85))
                .strafeTo(new Vector2d(51,-75))
                .strafeTo(new Vector2d(51,-75))
                .strafeTo(new Vector2d(54,-11))
                .turnTo(Math.toRadians(24))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())

                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .turnTo(Math.toRadians(90))
                .strafeTo(new Vector2d(51,-75))
                .strafeTo(new Vector2d(54,-11))
                .turnTo(Math.toRadians(24))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())

                .afterTime(0.1, inTake.IntakeForward())
                .turnTo(Math.toRadians(90))
                .strafeTo(new Vector2d(51,-75))
                .strafeTo(new Vector2d(54,-11))
                .turnTo(Math.toRadians(24))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())

                .afterTime(0.1, inTake.IntakeForward())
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









