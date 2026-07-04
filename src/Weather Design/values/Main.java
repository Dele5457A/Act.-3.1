import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.fxml.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    @FXML
    private VBox body;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        body.setStyle("-fx-background-image: url('/img/background.jpg');" +
                "-fx-background-repeat: stretch;" +
                "-fx-background-position: center");
    }
}