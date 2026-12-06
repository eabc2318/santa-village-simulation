package fr.exemple.app;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private Label label;   // lié à <Label fx:id="label"> dans le FXML

    @FXML
    private void onButtonClick() {   // lié à onAction="#onButtonClick"
        label.setText("Bouton cliqué !");
    }
}