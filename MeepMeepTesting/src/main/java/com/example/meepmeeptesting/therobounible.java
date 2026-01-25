package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class therobounible {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(75, 75, Math.toRadians(180), Math.toRadians(180), 15)
                .build();


        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, -10, 0))


                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-24)), Math.toRadians(-24))

                .waitSeconds(1.7)

                .splineToLinearHeading(new Pose2d(new Vector2d(30,16), Math.toRadians(-90)), Math.toRadians(-90))

                .strafeTo(new Vector2d(30,80))
                .strafeTo(new Vector2d(36,40))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-24)), Math.toRadians(-24))

                .waitSeconds(1.7)

                .splineToLinearHeading(new Pose2d(new Vector2d(8.5,16), Math.toRadians(-80)), Math.toRadians(-80))

                .strafeTo(new Vector2d(8.5,80))
                .strafeTo(new Vector2d(36,40))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-24)), Math.toRadians(-24))

                .waitSeconds(1.7)

                .splineToLinearHeading(new Pose2d(new Vector2d(8.5,16), Math.toRadians(-80)), Math.toRadians(-80))

                .strafeTo(new Vector2d(8.5,80))
                .strafeTo(new Vector2d(36,40))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-24)), Math.toRadians(-24))

                .waitSeconds(1.7)

                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_BLACK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}