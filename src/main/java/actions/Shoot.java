package actions;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.animation.AnimationTimer;
import pane.GamePane;

public class Shoot extends Rectangle{
    private GamePane gamePane;
    private AnimationTimer shootTimer;
    private boolean onScreen;
    private static int nShoots = 0;

    public Shoot(double posX, double posY) {
        super(posX - 1.5, posY - 15, 3, 15);
        nShoots++;
        gamePane = GamePane.getGamePane();
        onScreen = true;
        setFill(Color.PINK);
        goUp();

    }

    private void goUp() {
        shootTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                setLayoutY(getLayoutY() - 2.5);

                if(getBoundsInParent().getMaxY() <= 0) {
                    onScreen = false;
                }

                if(!onScreen) {
                    nShoots--;
                    shootTimer.stop();
                    gamePane.getChildren().remove(Shoot.this);
                }
            }
        };

        shootTimer.start();
    }

    public static int getNShoots() {
        return nShoots;
    }
}
