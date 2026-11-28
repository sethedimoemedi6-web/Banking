import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * BOUNDARY CLASS - controller for signup-view.fxml.
 * Collects the form and hands it to BankService. All the rules live there.
 */
public class SignupView {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextField addressField;
    @FXML private TextField kinField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmField;
    @FXML private Label errorLabel;

    @FXML
    private void handleCreate() {
        String error = BankService.signUp(
                nameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                addressField.getText().trim(),
                kinField.getText().trim(),
                passwordField.getText(),
                confirmField.getText());

        if (error != null) {
            errorLabel.setText(error);
            errorLabel.setVisible(true);
            errorLabel.setManaged(true);
            return;
        }
        SceneSwitcher.switchTo("dashboard-view.fxml");   // signUp() already logged the new customer in
    }

    @FXML
    private void handleLogin() {
        SceneSwitcher.switchTo("login-view.fxml");
    }
}
