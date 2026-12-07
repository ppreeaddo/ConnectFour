package model;

/**
 * One participant in the game: a name, the disc that belongs to them, and whether
 * the computer is controlling them. Player objects never change after they are created.
 */
public class Player {
    private final String name;
    private final Disc disc;
    private final boolean computer;

    /**
     * Creates a player
     *
     * @param name     the name shown in the interface (for example "Player 1")
     * @param disc     which disc this player drops (PLAYER_ONE or PLAYER_TWO)
     * @param computer true if the computer picks this player's columns, false if a human clicks
     */
    public Player(String name, Disc disc, boolean computer) {
       this.name = name;
       this.disc = disc;
       this.computer = computer;

    }

public String getName(){
    return name;
}

public Disc getDisc(){
    return disc;
}

    /**
     * The turn loop in the UI calls this after switching players. If it returns true, the UI
     * asks ComputerStrategy for a column instead of waiting for a mouse click.
     * returns true if the computer controls this player
     */
public boolean isComputer(){
    return computer;
}
}
