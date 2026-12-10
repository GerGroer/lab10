package lab10.calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(CalculatorApp.class.getResource("calculator.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Калькулятор");
        stage.setScene(scene);
        stage.setMinWidth(320);
        stage.setMinHeight(480);
        stage.show();
    }
}
