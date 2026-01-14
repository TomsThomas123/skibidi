package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class blueback {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();


        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, -10, 0))

                .splineToLinearHeading(new Pose2d(new Vector2d(58,-11), Math.toRadians(27)), Math.toRadians(27))
                .waitSeconds(4)
                .splineToLinearHeading(new Pose2d(new Vector2d(36,-16), Math.toRadians(90)), Math.toRadians(90))
                .strafeTo(new Vector2d(36,-60))
                .strafeTo(new Vector2d(36,-40))
                .splineToLinearHeading(new Pose2d(new Vector2d(58,-11), Math.toRadians(27)), Math.toRadians(27))
                .waitSeconds(4)
                .splineToLinearHeading(new Pose2d(new Vector2d(13,-16), Math.toRadians(90)), Math.toRadians(90))
                .strafeTo(new Vector2d(13,-60))
                .strafeTo(new Vector2d(36,-40))
                .splineToLinearHeading(new Pose2d(new Vector2d(58,-11), Math.toRadians(27)), Math.toRadians(27))
                .waitSeconds(4)



                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_BLACK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}