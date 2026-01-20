package com.icefek;
import com.icefek.models.*;
public class Launcher {
    public static void main(String[] args){

        GameField gameField = new GameField();
        Worm worm = new Worm();
        AnnouncerImpl announcer = new ConsoleAnnouncer();

        Judger judger = new Judger(announcer,worm);

        ObserverSettings observerSettings = new ObserverSettings(gameField,judger);
        Observer observer = new Observer(observerSettings);

        Thread threadTest = new Thread(observer);


        threadTest.start();

    }
}
