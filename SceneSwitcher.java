import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/** Small helper: shows a different .fxml screen in the same window. */
public class SceneSwitcher {

    private static Stage stage;
    private static Scene scene;

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void switchTo(String fxmlFile) {
        try {
            URL url = SceneSwitcher.class.getResource("/" + fxmlFile);
            if (url == null) {
                throw new IllegalStateException("Cannot find " + fxmlFile + " - is it directly inside src?");
            }
            Parent root = FXMLLoader.load(url);

            if (scene == null) {
                scene = new Scene(root, 390, 800);
                URL css = SceneSwitcher.class.getResource("/style.css");
                if (css != null) scene.getStylesheets().add(css.toExternalForm());
                stage.setScene(scene);
            } else {
                scene.setRoot(root);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load " + fxmlFile, e);
        }
    }
}

