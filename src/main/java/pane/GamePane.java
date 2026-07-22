package pane;

import javafx.scene.layout.Pane;
import player.Player;

public class GamePane extends Pane {
    private static GamePane gamePane;
    private Player player;

    public GamePane() {
        player = new Player();
        gamePane = this;
        startScene();
    }

    private void startScene() {
        getChildren().add(player);
    }

    public static GamePane getGamePane() {
        return gamePane;
    }
}
