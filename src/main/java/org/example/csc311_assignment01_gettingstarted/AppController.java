package org.example.csc311_assignment01_gettingstarted;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AppController {

    // ToDo 01: add two text fields to the GUI so that the user can find the sum

    // ToDo 02: when the button is clicked show the output on the screen

    // ToDo 03: you should accept only the numeric values

    // ToDo 04: modify the CSS file to make the background of the application Lightblue and the button color red

    // ToDo 05: commit changes and push back to the same repo


    @FXML
    private Label answer;

    @FXML
    private Button calculateButton;

    @FXML
    private TextField firstNum;

    @FXML
    private TextField secondNum;


    @FXML
    void calculate(ActionEvent event) {
        int num1 = getInteger(firstNum.getText());
        int num2 = getInteger(secondNum.getText());

        if(num1 == Integer.MIN_VALUE || num2 == Integer.MIN_VALUE){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Error");
            alert.setContentText("Please enter only valid numbers");
            alert.showAndWait();
            return;
        }

        int calculated = num1 + num2;
        answer.setText("" + calculated); // needs to have some type of string entered for no error.

    }

    /**
     * @author Charles Gonzalez
     * This helper method checks if a string is a valid number, then returns the value
     * @param str The String we are verifying is a number
     * @return returns number value of string. If it is not a valid number, return Minimum value of INTEGER
     */
    private int getInteger(String str){
        // -?//d+ checks for 1 or more negative or positive numbers
        return str != null && str.matches("-?\\d+") ? Integer.parseInt(str) : Integer.MIN_VALUE; // Regex checks if it is an integer.
    }
}