import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.Scene;

public class GUI01 extends Application{

	public void start(Stage stage){
		GridPane pane=new GridPane();

		Scene scene=new Scene(pane,400,400);


		stage.setScene(scene);
		stage.show();



	}


	public static void main(String args[]){
		launch();
	}


}