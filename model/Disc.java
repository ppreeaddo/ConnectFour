package model;

/**
 * The three things a single cell of the Connect Four board can hold.
 * The model stores only WHO owns a disc, never what color it is. The UI decides
 * which Color each player's discs are drawn with.
 * 
 * This class is done for you
 */
public enum Disc {
    EMPTY,
    PLAYER_ONE,
    PLAYER_TWO
}
