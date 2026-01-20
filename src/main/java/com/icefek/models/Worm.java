package com.icefek.models;

public class Worm {
    private final int[] wormPosition = new int[2];

    public Worm(){
        infect();
    }

    private void infect(){
        wormPosition[0] = (int) (Math.random() * GameSettings.HOLES_QUANTITY);
        wormPosition[1] = (int) (Math.random() * GameSettings.WORM_HOUSE_QUANTITY);
    }

    public void hide(int[] userGuessPosition){
        wormPosition[0] = userGuessPosition[0];
        wormPosition[1] = (int) (Math.random() * GameSettings.WORM_HOUSE_QUANTITY);
    }

    public int[] getPosition(){
        return wormPosition;
    }
}
