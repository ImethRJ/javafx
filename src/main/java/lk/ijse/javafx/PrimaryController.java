package lk.ijse.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private Button btnClear;

    @FXML
    private Button btnOk;

    @FXML
    private Label lblText;

    @FXML
    private TextField txtId;

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtId.setText("");
        lblText.setText("Welcome");
    }

    @FXML
    void btnOkOnAction(ActionEvent event) {
        String text= txtId.getText(); // get value
        lblText.setText(text); //set value
    }

}
