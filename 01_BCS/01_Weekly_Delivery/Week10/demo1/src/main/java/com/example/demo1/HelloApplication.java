package com.example.demo1;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {

    ArrayList<Student> students = new ArrayList<>();


    @Override
    public void start(Stage stage) throws IOException {
        GridPane grid = new GridPane();


        Label nameLabel=new Label("Name");
        Label regLabel=new Label("Reg");
        Label emailLabel=new Label("Email");
        TextField name=new TextField();
        TextField reg=new TextField();
        TextField email=new TextField();
        Text welcome=new Text("Welcome to BAI Login Form");

        //grid.add(welcome,0,0);
        grid.add(welcome,0,0,2,1);
        grid.add(nameLabel,0,1);
        grid.add(regLabel,0,2);
        grid.add(emailLabel,0,3);


        grid.add(name,1,1);
        grid.add(reg,1,2);
        grid.add(email,1,3);
        grid.setPadding(new Insets(20,20,20,20));
        grid.setHgap(15);
        grid.setVgap(15);
        HBox hb = new HBox(10);
        Button save = new Button("Save");

//        save.setOnAction(e->
//        {
//            int a=Integer.parseInt(name.getText());
//            int b=Integer.parseInt(reg.getText());
//            System.out.println("Sum"+(a/b));
//
//        });


        save.setOnAction(event -> {

            Student student = new Student(name.getText(),reg.getText(),email.getText());
            students.add(student);
            name.setText("");
            reg.setText("");
            email.setText("");


        });





        Button cancel = new Button("Cancel");

        cancel.setOnAction(event -> {

            for(Student student : students){
                System.out.println(student);
            }


        });



        Button display = new Button("Display");
        hb.getChildren().addAll(save,display,cancel);

        grid.add(hb,1,4);
        hb.setAlignment(Pos.BOTTOM_RIGHT);

        Scene scene = new Scene(grid, 320, 240);



        display.setOnAction(event -> {
            stage.setScene(createScene(stage));

        });

        cancel.setOnAction(event -> {System.exit(0);});
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
    public  Scene createScene(Stage stage){
        GridPane grid = new GridPane();
        Scene scene1 = new Scene(grid,320,240);
        Label label = new Label("Welcome to BAI Login Form");

        grid.add(label,0,0);
        Button back = new Button("Back");
        grid.add(back,1,0);
        back.setOnAction(event -> {

            
            System.out.println("back button clicked");;});
        return scene1;
    }
}
