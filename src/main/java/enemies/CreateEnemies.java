package enemies;

import javafx.animation.AnimationTimer;
import pane.GamePane;

public class CreateEnemies {

    private static AnimationTimer animationTimer;
    private static GamePane gamePane;
    private static long displayTime = 2_000_000_000;
    private static long previousTime = 0;

    public static void Start() {

        gamePane = GamePane.getGamePane();

        animationTimer = new AnimationTimer() {

            @Override
            public void handle(long now) {
                if (now - previousTime >= displayTime) {
                    AbstractEnemies enemy = new CommonEnemy();
                    gamePane.getChildren().add(enemy);
                    previousTime = now;
                }
            }
        };

        animationTimer.start();
    }

}
