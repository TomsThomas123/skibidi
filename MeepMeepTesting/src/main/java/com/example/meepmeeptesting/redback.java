package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class redback {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(75, 75, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-54, -45, Math.toRadians(45)))
                .strafeTo(new Vector2d(-22,-15))
                .waitSeconds(4)
                .turn(-0.1)
                .splineToLinearHeading(new Pose2d(new Vector2d(-11.2,-23), Math.toRadians(90)), 0)

                .strafeTo(new Vector2d(-11.2,-57))
                .strafeTo(new Vector2d(-11.2,-40))

                .splineToLinearHeading(new Pose2d(new Vector2d(-22,-15), Math.toRadians(45)),Math.toRadians(315) )

                .waitSeconds(4)
                .splineToLinearHeading(new Pose2d(new Vector2d(12,-23), Math.toRadians(90)), 0)

                .strafeTo(new Vector2d(12,-57))
                .strafeTo(new Vector2d(12,-40))

                .splineToLinearHeading(new Pose2d(new Vector2d(-22,-15), Math.toRadians(45)), 0)
                .waitSeconds(4)


                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_BLACK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}