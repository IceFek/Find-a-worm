package com.icefek.models;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class GameField {
    private final String RESOURCES_PATH = "src/main/java/resources";
    private final List<File> holesPresentationInFiles = new ArrayList<>();

    public GameField(){
        setUpField();
    }

    private void setUpField(){
        clearResourcesDirectory();
        makeHoles();
    }

    private void makeHoles(){
        for(int holeIndex = 1; holeIndex <= GameSettings.HOLES_QUANTITY; holeIndex++){
            String holePath = RESOURCES_PATH + File.separator + "Hole_" + holeIndex;

            File hole = new File(holePath);
            hole.mkdir();
            holesPresentationInFiles.add(hole);

            for(int wormHouseIndex = 1; wormHouseIndex <= GameSettings.WORM_HOUSE_QUANTITY; wormHouseIndex++){
                File wormHouse = new File(holePath + File.separator + "Worm_House_" + wormHouseIndex + ".txt");
                try {
                    wormHouse.createNewFile();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        }
    }

    private void clearResourcesDirectory(){
        File resources = new File(RESOURCES_PATH);
        File[] holes = resources.listFiles();

        if(holes == null){
            return;
        }

        for(File hole : holes){
            clearDirectory(hole);
        }

        clearDirectory(resources);
    }

    private void clearDirectory(File directory){
        boolean empty = true;
        File[] children = directory.listFiles();

        if(children == null){
            return;
        }

        for(File child : children) {
            child.delete();
        }
    }

    public List<File> getHolesPresentationInFiles(){
        return holesPresentationInFiles;
    }
}
