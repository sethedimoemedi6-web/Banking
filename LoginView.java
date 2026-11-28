import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * BOUNDARY CLASS - controller for login-view.fxml.
 * Collects the email and password, asks BankService to check them, shows the result.
 */
public class LoginView {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    private void handleLogin() {
        String error = BankService.login(emailField.getText().trim(), passwordField.getText());
        if (error != null) {
            showError(error);
            return;
        }
        SceneSwitcher.switchTo("dashboard-view.fxml");
    }

    @FXML
    private void handleCreateAccount() {
        SceneSwitcher.switchTo("signup-view.fxml");
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }
}