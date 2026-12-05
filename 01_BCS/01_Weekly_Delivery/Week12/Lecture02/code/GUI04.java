import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class GUI04 extends Application {
    @Override
    public void start(Stage stage) {
        Circle circle = new Circle(200, 150, 20, Color.DODGERBLUE);
        Pane pane = new Pane(circle);

        pane.setOnMouseMoved(event -> {
            circle.setCenterX(event.getX());
            circle.setCenterY(event.getY());
        });

        stage.setTitle("GUI04 - Follow the Mouse");
        stage.setScene(new Scene(pane, 400, 300));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
