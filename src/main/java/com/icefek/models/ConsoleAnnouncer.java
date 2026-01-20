package com.icefek.models;

public class ConsoleAnnouncer implements AnnouncerImpl{
    @Override
    public void winAnnounce(){
        System.out.println("You win");
    }

    @Override
    public void loseAnnounce(){
        System.out.println("You missed");
    }

    @Override
    public void statsAnnounce(){
        System.out.println("Stats");
    }

    @Override
    public void distanceAnnounce(int number){
        System.out.println(number);
    }

}
