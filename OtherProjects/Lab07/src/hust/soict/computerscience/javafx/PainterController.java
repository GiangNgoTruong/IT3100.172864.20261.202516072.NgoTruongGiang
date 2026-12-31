package hust.soict.computerscience.javafx;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.control.RadioButton;
import javafx.scene.shape.Rectangle;

public class PainterController {
    @FXML private Pane drawingAreaPane;
    @FXML private RadioButton eraser;

    @FXML private void initialize() {
        Rectangle bounds = new Rectangle();
        bounds.widthProperty().bind(drawingAreaPane.widthProperty());
        bounds.heightProperty().bind(drawingAreaPane.heightProperty());
        drawingAreaPane.setClip(bounds);
    }

    @FXML private void drawingAreaMouseDragged(MouseEvent event) {
        drawingAreaPane.getChildren().add(new Circle(event.getX(), event.getY(),
                eraser.isSelected() ? 8 : 2, eraser.isSelected() ? Color.WHITE : Color.BLACK));
    }

    @FXML private void clearButtonPressed() {
        drawingAreaPane.getChildren().clear();
    }
}
