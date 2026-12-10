package lab10.shapes;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ShapesApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(ShapesApp.class.getResource("shapes.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Геометрические фигуры");
        stage.setScene(scene);
        stage.setMinWidth(440);
        stage.setMinHeight(360);
        stage.show();
    }
}
