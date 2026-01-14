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


        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, 10, 0))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(4)
                .splineToLinearHeading(new Pose2d(new Vector2d(4,15), Math.toRadians(-90)), Math.toRadians(-90))
                .splineToLinearHeading(new Pose2d(new Vector2d(15,30), Math.toRadians(-90)), Math.toRadians(-90))
                .strafeTo(new Vector2d(15,56))
                .strafeTo(new Vector2d(15,30))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(3)
                .splineToLinearHeading(new Pose2d(new Vector2d(56,60), Math.toRadians(-110)), Math.toRadians(-110))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(3)
                .splineToLinearHeading(new Pose2d(new Vector2d(38,20), Math.toRadians(-90)), Math.toRadians(-90))
                .strafeTo(new Vector2d(38,56))
                .splineToLinearHeading(new Pose2d(new Vector2d(58,11), Math.toRadians(-27)), Math.toRadians(-27))
                .waitSeconds(3.2)
                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_BLACK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}