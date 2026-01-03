package org.example.midtermretake;

/*
question Q1

A.
private static final String  STUDENT_NAME = "NIGG"
private static final String  STUDENT_PASS = "LigMaBall"


*/
// B.

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


public class loginScreen extends Application{
//quesiton a
    private static final String  STUDENT_NAME = "NIGG";
    private static final String  STUDENT_PASS = "LigMaBall";


            @Override
            public void start(Stage stage) {

                Label userLabel = new Label("Enter your name:");
                TextField stdSurname = new TextField();

                Label passLabel = new Label("Enter your password:");
                PasswordField stdPassword = new PasswordField();

                Button loginBtn = new Button("Login Now!");

// qustion C event handaler part

                loginBtn.setOnAction(e -> {
                    String enteredUser = stdSurname.getText();
                    String enteredPass = stdPassword.getText();

                    if (enteredUser.equals(STUDENT_NAME) && enteredPass.equals(STUDENT_PASS)) {
                        System.out.println("login successful");
                    } else {
                        System.out.println("login unsuccessful");
                    }


                    System.out.println("AI Model Used: GEMINI (3.5 PRO)");
                });

                GridPane grid = new GridPane();
                grid.setVgap(10);
                grid.setHgap(10);

                grid.add(userLabel, 1, 1);
                grid.add(stdSurname, 2, 1);
                grid.add(passLabel, 1, 2);
                grid.add(stdPassword, 2, 2);
                grid.add(loginBtn, 1, 3);

                stage.setScene(new Scene(grid, 500, 200));
                stage.setTitle("Login Form");
                stage.show();
            }

    public static void main(String[] args) {
        launch(args);
    }
}