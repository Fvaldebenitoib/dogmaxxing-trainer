package cl.duoc.dogmaxxingtrainer;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("dog-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1160, 744);
        scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
        scene.getStylesheets().add(App.class.getResource("dog-view.css").toExternalForm());
        stage.setMinWidth(820);
        stage.setMinHeight(650);
        stage.setTitle("DogMaxxing Trainer!");
        stage.setScene(scene);
        stage.show();
    }
}
