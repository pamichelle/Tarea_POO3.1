package utng.gtid232.pmga;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("Mac Os.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1200, 700);

        stage.setTitle("Mac OS");
        stage.setScene(scene);

        // Abrir maximizada
        stage.setMaximized(true);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}