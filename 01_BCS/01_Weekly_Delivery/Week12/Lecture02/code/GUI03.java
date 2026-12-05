import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class GUI03 extends Application {
    private final Pane canvas = new Pane();
    private Rectangle active;
    private boolean drawing;
    private double startX, startY;
    private double offsetX, offsetY;

    @Override
    public void start(Stage stage) {
        Label instructions = new Label(
            "Drag on empty space to draw a rectangle. Drag inside a rectangle to move it.");
        instructions.setPadding(new Insets(10));
        canvas.setStyle("-fx-background-color: aliceblue;");
        canvas.setPrefSize(620, 360);
        canvas.setOnMousePressed(this::press);
        canvas.setOnMouseDragged(this::drag);
        canvas.setOnMouseReleased(this::release);

        BorderPane root = new BorderPane();
        root.setTop(instructions);
        root.setCenter(canvas);
        stage.setTitle("GUI03 - Draw and Move");
        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.show();
    }

    private void press(MouseEvent event) {
        if (event.getButton() != MouseButton.PRIMARY) return;
        startX = event.getX();
        startY = event.getY();

        if (event.getTarget() instanceof Rectangle rectangle) {
            // Remember the grab point so the rectangle does not jump.
            drawing = false;
            active = rectangle;
            offsetX = startX - active.getX();
            offsetY = startY - active.getY();
            active.toFront();
        } else {
            drawing = true;
            active = new Rectangle(startX, startY, 0, 0);
            active.setFill(Color.CORNFLOWERBLUE);
            canvas.getChildren().add(active);
        }
    }

    private void drag(MouseEvent event) {
        if (active == null || !event.isPrimaryButtonDown()) return;
        double x = clamp(event.getX(), canvas.getWidth());
        double y = clamp(event.getY(), canvas.getHeight());

        if (drawing) {
            // The first press and current pointer form opposite corners.
            active.setX(Math.min(startX, x));
            active.setY(Math.min(startY, y));
            active.setWidth(Math.abs(x - startX));
            active.setHeight(Math.abs(y - startY));
        } else {
            active.setX(clamp(x - offsetX, canvas.getWidth() - active.getWidth()));
            active.setY(clamp(y - offsetY, canvas.getHeight() - active.getHeight()));
        }
    }

    private void release(MouseEvent event) {
        if (event.getButton() != MouseButton.PRIMARY || active == null) return;
        if (drawing && (active.getWidth() < 1 || active.getHeight() < 1)) {
            canvas.getChildren().remove(active);
        }
        active = null;
    }

    private double clamp(double value, double maximum) {
        return Math.max(0, Math.min(value, maximum));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
