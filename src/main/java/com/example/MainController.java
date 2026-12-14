package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField radiusCircleField;

    @FXML
    private TextField radiusTorusField;

    @FXML
    private TextField volumeField;

    @FXML
    void onClickAboutBtn(ActionEvent event) {

    }

    @FXML
    void onClickCalcBtn(ActionEvent event) {
        String radiusCircleStr = radiusCircleField.getText();
        double r = Double.parseDouble(radiusCircleStr);

        String radiusTorusStr = radiusTorusField.getText();
        double R = Double.parseDouble(radiusTorusStr);

        volumeField.setText(Double.toString(calcTorusVolume(r, R)));

    }
    
    double calcTorusVolume(double r, double R){
        return 2 * Math.pow(Math.PI, 2) * R * Math.pow(r, 2);
    }

    @FXML
    void onClickExitBtn(ActionEvent event) {

    }

}
