package com.icefek.models;
import java.io.*;
import java.util.List;

public class Observer implements Runnable{
    private final String RESOURCES_PATH = "src/main/java/resources";

    private int[] userGuessAsPosition = new int[2];
    private final GameField gameField;
    private final List<File> holes;
    private final Judger judger;

    public Observer(ObserverSettings settings){
        gameField = settings.gameField();
        holes = gameField.getHolesPresentationInFiles();
        judger = settings.judger();
    }

    @Override
    public void run(){
        boolean keepGameAlive = true;
        while(watchToUser()){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private boolean watchToUser(){
        boolean keepGameAlive = true;
        for(File hole : holes){
            File[] wormHouses = hole.listFiles();
            assert wormHouses != null;

            userGuessAsPosition[0] = convertFileToPosition(hole);

            for(File wormHouse : wormHouses){
                String wormHouseText = readATextFile(wormHouse);

                if(wormHouseText.equals(GameSettings.USER_GUESS_WORD)){
                    userGuessAsPosition[1] = convertFileToPosition(wormHouse);
                    keepGameAlive = judger.judge(userGuessAsPosition);
                    clearUserInput(wormHouse);
                    return keepGameAlive;
                }
                clearUserInput(wormHouse);
            }
        }
        return keepGameAlive;
    }

    private String readATextFile(File file){
        String result = "";
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(file))){
            result = bufferedReader.readLine();

            if(result == null){
               result = "";
               return result;
            }

        }
        catch(FileNotFoundException e ){
            e.printStackTrace();
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return result;
    }

    private void clearUserInput(File file){
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))){
            bufferedWriter.write("");
        }
        catch(FileNotFoundException e ){
            e.printStackTrace();
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    private int convertFileToPosition(File file){
        String fileName = file.getName();
        StringBuilder number = new StringBuilder();

        for(int i = 0; i < fileName.length(); i++){
            char currentChar = fileName.charAt(i);

            if(Character.isDigit(currentChar)){
                number.append(currentChar);
            }
        }

        return Integer.parseInt(number.toString());
    }


}
