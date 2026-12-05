import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
public class GUI01 extends Application{

	@Override
	public void start(Stage stage){
		GridPane grid=new GridPane();

		Scene scene=new Scene(grid, 500, 400);
		Label name=new Label("Name");
		TextField nameField=new TextField();
		grid.setHgap(20);
		grid.add(name,0,0);
		grid.add(nameField,1,0);

		

		stage.setScene(scene);
		stage.show();

		

	}

	public static void main(String args[]){

		launch();
	}


}