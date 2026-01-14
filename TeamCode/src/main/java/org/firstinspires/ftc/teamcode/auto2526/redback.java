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
@Autonomous(name = "redback", group = "Autonomous")
public class redback extends LinearOpMode {
    Pose2d startPose;
    MecanumDrive drive;




    Outtake outtake = new Outtake(this);
    Transfer transfer = new Transfer(this);
    InTake inTake= new InTake(this);
    Stop stop= new Stop(this);











    @Override
    public void runOpMode() throws InterruptedException {
        startPose = new Pose2d(62, 10, Math.toRadians(0));
        drive = new MecanumDrive(hardwareMap, startPose);
        TrajectoryActionBuilder build = drive.actionBuilder(startPose)
                .afterTime(0.1, outtake.Outakeforeward())
                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(342)), Math.toRadians(342))
                .afterTime(0.1, stop.nox())
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, transfer.transferforeward())
                .splineToLinearHeading(new Pose2d(new Vector2d(56,56), Math.toRadians(270)), Math.toRadians(270))
                .afterTime(0.1, stop.Stopx())
                .waitSeconds(5)
                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(342)), Math.toRadians(342))
                .afterTime(0.1, stop.nox())

                .splineToSplineHeading(new Pose2d(new Vector2d(58,10), Math.toRadians(342)),  Math.toRadians(342))
                .afterTime(0.1, stop.Stopx())
                .turn(Math.toRadians(270))
                .strafeTo(new Vector2d(58,60))
                .waitSeconds(1)
                .strafeTo(new Vector2d(59,10))
                .afterTime(0.1, stop.nox())

                ;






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









