package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class trying12ball {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(75, 75, Math.toRadians(180), Math.toRadians(180), 15)
                .build();


        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, 15, 0))

                .splineToLinearHeading(new Pose2d(new Vector2d(54,15), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(2)

                .splineToLinearHeading(new Pose2d(new Vector2d(9,25), Math.toRadians(-90)), Math.toRadians(-90))
                .strafeTo(new Vector2d(9,56))
                .strafeTo(new Vector2d(9,30))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(2)
                .turn(Math.toRadians(-110))
                .strafeTo(new Vector2d(52,60))
                .strafeTo(new Vector2d(59,60))
                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(2)
                .splineToLinearHeading(new Pose2d(new Vector2d(38,30), Math.toRadians(-90)), Math.toRadians(-90))
                .strafeTo(new Vector2d(38,56))
                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(2)
                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_BLACK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}