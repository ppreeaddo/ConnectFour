package ui;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class CellView extends StackPane {

    private static final double RADIUS = 26;
  
    private static final Color NORMAL_STROKE = Color.NAVY;
    private static final double NORMAL_STROKE_WIDTH = 2;

    private final int row;
    private final int col;

    private final Circle circle = new Circle(RADIUS);

    /**
     * Creates the picture of the cell at the given position, looking empty.
     *
     * @param row the row of this cell on the board (0 is the top)
     * @param col the column of this cell on the board
     */
    public CellView(int row, int col) {
        this.row = row;
        this.col = col;

        setPrefSize(2 * RADIUS + 8, 2 * RADIUS + 8);

        getChildren().add(circle);

        clear();
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void clear() {
        circle.setFill(Color.WHITE);
        circle.setOpacity(1.0);
        circle.setStroke(NORMAL_STROKE);
        circle.setStrokeWidth(NORMAL_STROKE_WIDTH);

    }

    public void showDisc(Color color) {
        circle.setFill(color);
        circle.setOpacity(1.0);

    }

    public void showPreview(Color color) {
        circle.setFill(color);
        circle.setOpacity(0.5);

    }

    public void highlight() {
        circle.setStroke(Color.GOLD);
        circle.setStrokeWidth(4);
    }
}
