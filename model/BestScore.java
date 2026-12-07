package model;

public class BestScore {
    
private String playerName;
private int numMoves;
    
    
    public BestScore(String playerName, int numMoves) {
        this.playerName = playerName;
        this.numMoves = numMoves;
    }

    public String getPlayerName() {
        return playerName;
    }


    public int getNumMoves() {
        return numMoves;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setNumMoves(int numMoves) {
        this.numMoves = numMoves;
    }

}
