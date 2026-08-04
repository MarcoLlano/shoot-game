package pane;

import javafx.scene.layout.Pane;
import player.Player;
import enemies.CreateEnemies;

public class GamePane extends Pane {
    private static GamePane gamePane;
    private Player player;

    public GamePane() {
        gamePane = this;
        player = new Player();
        startScene();
        CreateEnemies.Start();
    }

    private void startScene() {
        getChildren().add(player);
    }

    public static GamePane getGamePane() {
        return gamePane;
    }
}
