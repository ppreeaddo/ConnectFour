package ui;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

/**
 * The picture of ONE cell of the board. A CellView does not know the rules of the game.
 * It only knows how to look empty, show a disc, show a see-through preview, or look
 * highlighted. A StackPane is a JavaFX container that holds child nodes (here, one Circle).
 */
public class CellView extends StackPane {
    // TODO: The class attributes are already defined for you. You won't need to initialize any others in this class

    private static final double RADIUS = 26;
    // The normal outline. clear() uses these to undo a highlight, so they are named once here.
    private static final Color NORMAL_STROKE = Color.NAVY;
    private static final double NORMAL_STROKE_WIDTH = 2;

    private final int row;
    private final int col;

    // The circle that is drawn for this cell.
    private final Circle circle = new Circle(RADIUS);

    /**
     * Creates the picture of the cell at the given position, looking empty.
     *
     * @param row the row of this cell on the board (0 is the top)
     * @param col the column of this cell on the board
     */
    public CellView(int row, int col) {
        // TODO: Complete the constructor. Set the row and column class attributes accordingly
        this.row = row;
        this.col = col;

        // TODO: Also, while still in the constructor, set the preferred size for both width and height to be 2 * RADIUS + 8 (use setPrefSize())
        //       This is done because StackPanes naturally resize to be the size of their contents. When we go to increase the stroke width later
        //       in the highlight method, this would nudge the entire grid as the pane itself would resize to accommodate the slightly larger circle 

        
        // TODO: Call getChildren().add() and add circle. Each StackPane only contains this one child
    

        // TODO: Finally, call clear(). This automatically gives the circle its starting empty appearance

    }

    
    // TODO: Write a public getter that returns the row attribute (int)


    // TODO: Write a public getter that returns the col attribute (int)
    //       This is mainly used to know which column a click occured in

    

    /**
     * Shows an empty hole. This undoes everything showPreview() and highlight() can change
     * (fill, opacity, stroke color, stroke width), so one call returns the cell to normal.
     */
    public void clear() {
        // TODO: On circle call the following methods:
        //       setFill, and set the color to white
        //       setOpacity, and set it to 1.0 to be fully solid
        //       setStroke, and set it to NORMAL_STROKE (this is the color of the border)
        //       setStrokeWidth, and set it to NORMAL_STROKE_WIDTH (this is the size of the border)

    }

    /**
     * Shows a solid disc of the color of the player who owns that disc.
     */
    public void showDisc(Color color) {
        // TODO: Set the fill of circle to be color, and set the opacity to be 1.0 (since it's possible the cell was showing a transparent preview)


    }

    /**
     * Shows a translucent disc to preview the column the disc will fall into in the color of the player whose turn it is.
     */
    public void showPreview(Color color) {
        // TODO: Set the fill of circle to color, and set the opacity to something somewhat transparent (not 1.0)


    }

    /**
     * Makes this cell stand out as part of the winning four. Only the outline (stroke) changes
     * (not the fill), so the player can still see whose disc it is
     */
    public void highlight() {
        // TODO: Set circle's stroke to some notable color to stand out and set the stroke width to something larger than the normal (2)


    }
}
