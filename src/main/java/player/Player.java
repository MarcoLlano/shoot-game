package player;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import pane.GamePane;

public class Player extends Rectangle {
    private GamePane gamePane;

    public Player() {
        super(225, 600, 50, 50);
        gamePane = GamePane.getGamePane();
        setFill(Color.MAGENTA);
    }
}
