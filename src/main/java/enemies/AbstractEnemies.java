package enemies;

import javafx.animation.AnimationTimer;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import pane.GamePane;

public abstract class AbstractEnemies extends Rectangle{
    protected GamePane gamePane;
    protected double speed;
    protected int health;
    protected Image image;
    protected AnimationTimer animationTimer;
    protected static double level = 0;

    public AbstractEnemies(double posX, double posY, double sizeX, double sizeY,
         double speed, int health) {
        super(posX, posY, sizeX, sizeY);
        this.speed = speed;
        this.health = health;
        gamePane = GamePane.getGamePane();
    }
    
    protected abstract void goDown();

    public int getHealth() {
        return health;
    }

    public void reducetHealth() {
        health--;
    }
}
