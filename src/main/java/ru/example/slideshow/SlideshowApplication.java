package ru.example.slideshow;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SlideshowApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ru/example/slideshow/slideshow-view.fxml"));
        VBox root = loader.load();

        // Размеры окна: ширина 800, высота 600
        Scene scene = new Scene(root, 800, 600);

        primaryStage.setTitle("Слайд-шоу");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}