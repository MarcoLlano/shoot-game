package pane;

import javafx.scene.layout.BorderPane;

public class MainPane extends BorderPane {
    public MainPane() {
        setCenter(new GamePane());
        //setBottom(panel stats);
    }
}
