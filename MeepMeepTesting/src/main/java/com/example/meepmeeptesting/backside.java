package com.example.meepmeeptesting;


import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class backside {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        // First Robot (Your Bot)
        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(75, 75, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, 10, 0))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(337.5)), Math.toRadians(337.5))
                .waitSeconds(6)

                .splineToLinearHeading(new Pose2d(new Vector2d(36,52), Math.toRadians(315)), Math.toRadians(337.5))
                .splineToSplineHeading(new Pose2d(new Vector2d(58,10), Math.toRadians(335)),  Math.toRadians(335))
                .waitSeconds(6)
                .turn(Math.toRadians(-100))
                .strafeTo(new Vector2d(58,60))
                .waitSeconds(1)
                .strafeTo(new Vector2d(59,10))
                .waitSeconds(6)
                .build());

        // Second Robot (Alliance Partner or Alternative Route)
        RoadRunnerBotEntity allianceBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(75, 75, Math.toRadians(180), Math.toRadians(180), 15)

                .build();

        allianceBot.runAction(allianceBot.getDrive().actionBuilder(new Pose2d(-62, 10, Math.toRadians(180)))
                // Add your second robot's autonomous routine here
                .lineToX(-58)
                .waitSeconds(2)
                .strafeTo(new Vector2d(-58, 52))
                .waitSeconds(2)
                .strafeTo(new Vector2d(-58, 10))
                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_BLACK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .addEntity(allianceBot)  // Add the second robot
                .start();
    }
}