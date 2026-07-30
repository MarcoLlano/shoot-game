package actions;

import javafx.scene.shape.Rectangle;
import javafx.animation.AnimationTimer;
import pane.GamePane;

public class Shoot extends Rectangle{
    private GamePane gamePane;
    private AnimationTimer shootTimer;

    public Shoot(double posX, double posY) {
        super(posX, posY, 5, 10);
        gamePane = GamePane.getGamePane();
        goUp();

    }

    private void goUp() {
        shootTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                setLayoutY(getLayoutY() - 2);
            }
        };

        shootTimer.start();
    }
}
