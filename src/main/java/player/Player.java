package player;

import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import pane.GamePane;

public class Player extends Rectangle {
    private GamePane gamePane;
    private boolean moveLeft, moveRight;

    public Player() {
        super(225, 600, 50, 50);
        setFill(Color.MAGENTA);
        startAction();
        animatePlayer();
    }

    private void startAction() {
        sceneProperty().addListener((observe, oldScene, newScene) ->
        {
            if (newScene != null) {
                requestFocus();
            }
        });

        this.setOnKeyPressed(e -> 
            {
                if (e.getCode() == KeyCode.A || e.getCode() == KeyCode.LEFT) {
                    moveLeft = true;
                }

                if (e.getCode() == KeyCode.D || e.getCode() == KeyCode.RIGHT) {
                    moveRight = true;
                }
            });

            this.setOnKeyReleased(e -> 
            {
                if (e.getCode() == KeyCode.A || e.getCode() == KeyCode.LEFT) {
                    moveLeft = false;
                }

                if (e.getCode() == KeyCode.D || e.getCode() == KeyCode.RIGHT) {
                    moveRight = false;
                }
            });
    }

    private void move() {
        gamePane = GamePane.getGamePane();

        if(moveLeft && getBoundsInParent().getMinX() > 0) {
            setLayoutX(getLayoutX() - 3);
        }

        if (moveRight && getBoundsInParent().getMaxX() < gamePane.getWidth()) {
            setLayoutX(getLayoutX() + 3);
        }
    }

    private void animatePlayer() {
            AnimationTimer aTimer = new AnimationTimer() {

                @Override
                public void handle(long now) {
                    move();
                }
            };
            aTimer.start();
    }
}
