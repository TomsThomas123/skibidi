package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class testing {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(75, 75, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-54, -45, Math.toRadians(45)))
                .strafeTo(new Vector2d(-34,-27))
                .waitSeconds(5)
                .turn(-0.1)
                .splineToSplineHeading(new Pose2d(new Vector2d(-11.2,-10), Math.toRadians(90)), 0)

                .strafeTo(new Vector2d(-11.2,-57))
                .strafeTo(new Vector2d(-11.2,-40))

                .splineToLinearHeading(new Pose2d(new Vector2d(-34,-27), Math.toRadians(45)),Math.toRadians(315) )

                .waitSeconds(5)
                .splineToSplineHeading(new Pose2d(new Vector2d(12,-10), Math.toRadians(90)), 0)

                .strafeTo(new Vector2d(12,-57))
                .strafeTo(new Vector2d(12,-40))

                .splineToSplineHeading(new Pose2d(new Vector2d(-34,-27), Math.toRadians(45)), 0)
                .waitSeconds(5)
                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_BLACK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}