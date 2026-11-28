import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Starts the app.
 * VM options needed: --module-path "<your javafx-sdk>\lib" --add-modules javafx.controls,javafx.fxml
 */
public class HelloFX extends Application {

    @Override
    public void start(Stage stage) {
        BankData.loadDemoData();

        SceneSwitcher.setStage(stage);
        SceneSwitcher.switchTo("welcome-view.fxml");

        stage.setTitle("Nswazwi Village Community Bank");
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}