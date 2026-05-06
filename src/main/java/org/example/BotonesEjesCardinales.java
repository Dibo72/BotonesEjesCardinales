package org.example;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class BotonesEjesCardinales extends Application {
    @Override
    public void start(Stage primaryStage) {
        BorderPane layout = new BorderPane();

        Button norte = new Button("Norte");
        Button sur = new Button("Sur");
        Button este = new Button("Este");
        Button oeste = new Button("Oeste");
        Button centro = new Button("Centro");

        layout.setTop(norte);
        layout.setBottom(sur);
        layout.setRight(este);
        layout.setLeft(oeste);
        layout.setCenter(centro);

        Scene scene = new Scene(layout, 400, 300);
        primaryStage.setTitle("Ejes cardinales");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}