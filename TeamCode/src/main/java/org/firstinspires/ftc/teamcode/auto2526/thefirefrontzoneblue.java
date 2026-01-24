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
@Autonomous(name = "bluefrontsidefr", group = "Autonomous")
public class thefirefrontzoneblue extends LinearOpMode {
    Pose2d startPose;
    MecanumDrive drive;




    Outtake outtake = new Outtake(this);
    Transfer transfer = new Transfer(this);
    InTake inTake= new InTake(this);
    Stop stop= new Stop(this);











    @Override
    public void runOpMode() throws InterruptedException {
        startPose = new Pose2d(-54, -45, Math.toRadians(45));
        drive = new MecanumDrive(hardwareMap, startPose);
        TrajectoryActionBuilder build = drive.actionBuilder(startPose)
                .afterTime(0.1, outtake.Outakeforeward())
                .strafeTo(new Vector2d(-22,-15))
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())

                .afterTime(0.1, inTake.IntakeForward())
                .turn(-0.1)
                .splineToLinearHeading(new Pose2d(new Vector2d(-15,-23), Math.toRadians(76)), 0)
                .afterTime(0.1, stop.Stopx())
                .strafeTo(new Vector2d(-15,-57))
                .strafeTo(new Vector2d(-15,-40))
                .afterTime(0.1, inTake.Stopq())
                .splineToLinearHeading(new Pose2d(new Vector2d(-22,-15), Math.toRadians(45)),Math.toRadians(315) )
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())

                .afterTime(0.1, inTake.IntakeForward())
                .splineToLinearHeading(new Pose2d(new Vector2d(12,-23), Math.toRadians(90)), 0)
                .afterTime(0.1, stop.Stopx())
                .strafeTo(new Vector2d(12,-67))
                .strafeTo(new Vector2d(12,-40))
                .afterTime(0.1, inTake.Stopq())
                .splineToLinearHeading(new Pose2d(new Vector2d(-22,-15), Math.toRadians(45)), 0)
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())
                .splineToLinearHeading(new Pose2d(new Vector2d(36,-23), Math.toRadians(90)), 0)
                .afterTime(0.1, stop.Stopx())
                .strafeTo(new Vector2d(36,-67))
                .strafeTo(new Vector2d(12,-40))
                .afterTime(0.1, inTake.Stopq())
                .splineToLinearHeading(new Pose2d(new Vector2d(-22,-15), Math.toRadians(45)), 0)
                .afterTime(0.1, inTake.IntakeForward())
                .afterTime(0.1, stop.Stopx())
                .afterTime(0.1, transfer.transferforeward())
                .afterTime(0.1, stop.nox())
                .waitSeconds(1.8)
                .afterTime(0.1, transfer.Stopo())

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









