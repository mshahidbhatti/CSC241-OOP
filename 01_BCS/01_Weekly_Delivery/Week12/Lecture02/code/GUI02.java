import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.util.Locale;

public class GUI02 extends Application {
    @Override
    public void start(Stage stage) {
        TextField obtained = new TextField();
        TextField total = new TextField();
        Label result = new Label("Enter the marks and click Calculate.");
        Button calculate = new Button("Calculate");
        calculate.setDefaultButton(true);
        calculate.setOnAction(event ->
            result.setText(percentage(obtained.getText(), total.getText())));

        GridPane form = new GridPane();
        form.setPadding(new Insets(20));
        form.setHgap(12);
        form.setVgap(12);
        form.addRow(0, new Label("Obtained marks"), obtained);
        form.addRow(1, new Label("Total marks"), total);
        form.add(calculate, 1, 2);
        form.add(result, 0, 3, 2, 1);

        stage.setTitle("GUI02 - Marks Calculator");
        stage.setScene(new Scene(form));
        stage.show();
    }

    private String percentage(String obtainedText, String totalText) {
        try {
            double obtained = Double.parseDouble(obtainedText.trim());
            double total = Double.parseDouble(totalText.trim());
            if (!Double.isFinite(total) || total <= 0) {
                return "Total marks must be a positive, finite number.";
            }
            if (!Double.isFinite(obtained) || obtained < 0 || obtained > total) {
                return "Obtained marks must be between zero and total marks.";
            }
            return String.format(Locale.ROOT, "Percentage: %.2f%%", obtained / total * 100);
        } catch (NumberFormatException ex) {
            return "Enter a number in both fields.";
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
