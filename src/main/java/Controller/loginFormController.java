package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class loginFormController {
    public TextField txtUserName;
    public PasswordField passwordField;
    public Button btnLogIn;

    public void btnLogIn(ActionEvent actionEvent) {
        final String userName = "Visal";
        final String password = "12345";

        if (txtUserName.getText().equalsIgnoreCase(userName) && passwordField.getText().equals(password)) {
            try {
                Stage stage = new Stage();
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/View/dashBoard.fxml"))));
                stage.show();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Login Status");
                alert.setHeaderText(null);
                alert.setContentText("Login successful!");
                alert.showAndWait();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Status");
            alert.setHeaderText(null);
            alert.setContentText("Login Unsuccessful!");
            alert.showAndWait();
            txtUserName.clear();
            passwordField.clear();
        }
    }
}