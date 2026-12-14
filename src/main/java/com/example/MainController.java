/*
* File: MainController.java
* Author: Lovas Viktor
* Copyright: 2026, Lovas Viktor
* Group: Szoft II-E
* Date: 2026-12-15
* Github: https://github.com/LoViki
* Licenc: MIT
*/

/* https://szit.hu/doku.php?id=oktatas:programozas:feladatok:altalanos#feladat_0319 */

package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class MainController {

    @FXML
    private TextField radiusCircleField;

    @FXML
    private TextField radiusTorusField;

    @FXML
    private TextField volumeField;

    @FXML
    void onClickAboutBtn(ActionEvent event) {
        Alert a = new Alert(AlertType.INFORMATION);
        // a.setWidth(500.0);
        a.setTitle("Névjegy");
        a.setHeaderText("toruszterf");
        a.setContentText(
            "Hengfel 1.0\n" + 
            "Szoft II-E\n" + 
            "Licenc: MIT\n" + 
            "JavaFX\nKészült: 2026-12-15\n" +
            "készítette: Lovas Viktor");
        a.getDialogPane().setPrefWidth(420);
        a.getDialogPane().setPrefHeight(300);
        a.initOwner(App.currentStage);
        a.show();
    }

    @FXML
    void onClickCalcBtn(ActionEvent event) {
        String radiusCircleStr = radiusCircleField.getText().trim().replace(',', '.');
        String radiusTorusStr = radiusTorusField.getText().trim().replace(',', '.');
        
        if (radiusCircleStr.isEmpty() || radiusTorusStr.isEmpty()) {
            showError ("Hiányzó adat", "Kérlek, töltsd ki mindkét sugár mezőt!");
        }
        
        double r;
        double R;
        try {
            r = Double.parseDouble(radiusCircleStr);
            R = Double.parseDouble(radiusTorusStr);
        } catch (NumberFormatException e) {
            // TODO Auto-generated catch block
            showError("Érvénytelen formátum", "Csak érvényes számokat adj meg (pl. 10 vagy 12.5)!");
            return;
        }

        if (r <= 0 || R <= 0){
            showError("Érvénytelen érték", "A sugarak nullánál nagyobbak legyenek!");
            return;
        }

        if (R < r){
            showError("Érvénytelen arány", "A R >= r -nek kell teljesülnie!");
            return;
        }
        
        double volume = calcTorusVolume(r, R);
        String volumeStr = String.format("%.3f", volume);
        volumeField.setText(volumeStr);
    }
    
    private void showError(String title, String message) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'showError'");
        volumeField.clear();
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText("toruszterf");
        alert.setContentText(message);
        // középen nyitás beállítása:
        alert.initOwner(App.currentStage);
        alert.showAndWait();
    }

    double calcTorusVolume(double r, double R){
        return 2 * Math.pow(Math.PI, 2) * R * Math.pow(r, 2);
    }

    @FXML
    void onClickExitBtn(ActionEvent event) {
        Platform.exit();
    }

}
