package com.example.fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
    @FXML
    protected void onAlertButtonClick() {
        welcomeText.setText("Hi this is a example of alert Button!");
    }

    @FXML
    public void onSushilButtonClick() {welcomeText.setText("Hi this is Sushil Godiyal");}

    @FXML
    public void onMouseEntered(){System.out.println("Button Enterred");}

    @FXML
    public void onMouseReleased(){System.out.println("Button released");}

    @FXML
    public void onAlert(){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Button Enterred");
        alert.setHeaderText("Hi this is alert Button");
        alert.setContentText("You entered the button with the mouse");
        alert.showAndWait();
    }

}