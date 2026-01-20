package com.icefek.models;

import java.util.Arrays;

public class Judger {
    private final AnnouncerImpl announcer;
    private final Worm worm;

    public Judger(AnnouncerImpl announcer,Worm worm){
        this.announcer = announcer;
        this.worm = worm;
    }

    public boolean judge(int[] userGuessPosition){
        boolean keepGameAlive = true;

        int userGuessX = userGuessPosition[0];
        int userGuessY = userGuessPosition[1];

        int wormX = worm.getPosition()[0];
        int wormY = worm.getPosition()[1];

        if(userGuessX != wormX){
            announcer.loseAnnounce();
            return true;
        }

        int distance = Math.abs(userGuessY - wormY);
        if(distance <= 2 && distance != 0){
            announcer.distanceAnnounce(distance);
            return true;
        }
        else{
            announcer.winAnnounce();
            keepGameAlive = false;
        }
    return keepGameAlive;
    }

}
