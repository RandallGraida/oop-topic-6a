package com.example.studentsubsidyapp;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;

public class SubsidyController implements Initializable {

    @FXML
    private TextField txtHours;
    @FXML
    private Label lblResult;
    
    @FXML
    private ChoiceBox<SubsidyType> subsidyChoiceBox;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Load Enum values into the ChoiceBox
        subsidyChoiceBox.getItems().setAll(SubsidyType.values());
        
        // Optional: Set a default selection
        subsidyChoiceBox.setValue(SubsidyType.BASIC);
    }

    @FXML
    protected void onCalculateClick() {
        try {
            double hours = Double.parseDouble(txtHours.getText());
            
            // Get the selected Enum object directly
            SubsidyType selectedType = subsidyChoiceBox.getValue();
            double rate = selectedType.getHourlyRate();

            double totalSubsidy = hours * rate;

            lblResult.setText(String.format("Total: ₱%.2f (%s)", 
                              totalSubsidy, selectedType.toString()));
            
        } catch (NumberFormatException e) {
            lblResult.setText("Error: Enter valid hours.");
        } catch (NullPointerException e) {
            lblResult.setText("Error: Select a subsidy type.");
        }
    }
}
