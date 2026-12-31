package hust.soict.computerscience.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Painter extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("Painter.fxml"))));
        stage.setTitle("Painter");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
