import javafx.fxml.FXML;

/**
 * BOUNDARY CLASS - controller for welcome-view.fxml.
 * Only reacts to button clicks and changes screen.
 */
public class WelcomeView {

    @FXML
    private void handleGetStarted() {
        SceneSwitcher.switchTo("signup-view.fxml");
    }

    @FXML
    private void handleHaveAccount() {
        SceneSwitcher.switchTo("login-view.fxml");
    }
}