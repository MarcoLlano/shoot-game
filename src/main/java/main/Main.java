package main;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import pane.MainPane;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        Scene scn = new Scene(new MainPane(), 500, 800);
        stage.setScene(scn);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
