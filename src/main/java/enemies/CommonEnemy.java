package enemies;

import javafx.animation.AnimationTimer;
import javafx.scene.paint.Color;

public class CommonEnemy extends AbstractEnemies {

    public CommonEnemy() {
        super(Math.random() * 450, -50, 50, 50, 1, 
        Math.random() > 0.5 ? 1 : 2);
        setFill(Color.RED);
        goDown();
    }

    @Override
    protected void goDown() {
        animationTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {

                setLayoutY(getLayoutY() + speed);

                if (getBoundsInParent().getMaxY() >= gamePane.getHeight()) {
                    gamePane.getChildren().remove(CommonEnemy.this);
                    animationTimer.stop();
                }
            }
        };

        animationTimer.start();
    }
}
