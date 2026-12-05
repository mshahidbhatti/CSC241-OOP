package com.example.demo3;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {

    ArrayList<Student>  students=new ArrayList<>();

    @Override
    public void start(Stage stage) throws IOException {
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(20,20,20,20));
        Text title = new Text("Welcome to Data entry form");

        Label nameLabel = new Label("Name:");
        Label regNo = new Label("Reg:");
        Label email = new Label("Email:");

        TextField name = new TextField();
        TextField reg = new TextField();
        TextField eMail = new TextField();
        Scene scene = new Scene(gridPane, 500, 400);
        gridPane.add(title,0,0, 2,1);
        gridPane.add(nameLabel,0,1);
        gridPane.add(regNo,0,2);
        gridPane.add(email,0,3);
        gridPane.add(name,1,1);


        Button submit = new Button("Submit");
        submit.setOnAction(e -> {
                Student student = new Student(name.getText(),reg.getText(),eMail.getText());
                students.add(student);

                name.clear();
                reg.clear();
                eMail.clear();

        });

                Button display = new Button("Display");

                display.setOnAction(e -> {
                    for(Student student : students){
                        System.out.println(student);
                    }


                });

        Button exit = new Button("Exit");

        exit.setOnAction(e -> {
            GridPane gridPane1 = new GridPane();
            Scene scene1 = new Scene(gridPane1,300,300);
            TextArea textArea = new TextArea();
            StringBuilder data = new StringBuilder();
            for(Student student : students){
                data.append(student);
            }
            Button back = new Button("Back");
            back.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    stage.setScene(scene);
                }
            });

            textArea.setText(data.toString());
            gridPane1.add(textArea,0,0);
            gridPane1.add(back,1,0);

            stage.setScene(scene1);


        });


        HBox hBox = new HBox(10);
        hBox.getChildren().addAll(submit,display,exit);


        gridPane.add(reg,1,2);
        gridPane.add(eMail,1,3);
       // gridPane.add(name,1,4);
        gridPane.add(hBox,1,5);


        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
