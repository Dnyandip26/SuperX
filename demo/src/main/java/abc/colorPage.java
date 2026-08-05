package abc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class colorPage extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Color Page");

        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color:#000000;");

        Label title = new Label("Color Page");
        title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#ffffff; -fx-padding:15px;");
        BorderPane.setAlignment(title, Pos.CENTER);
        borderPane.setTop(title);

        ListView<String> listView = new ListView<>();
        listView.getItems().addAll("Orange", "Red", "Blue");
        listView.setStyle("-fx-background-color:#ffffff; -fx-font-size:16px; -fx-padding:10px;");
        listView.setPrefWidth(160);
        borderPane.setLeft(listView);

        Label colorName = new Label("Select a color");
        colorName.setStyle("-fx-font-size:28px; -fx-font-weight:bold; -fx-text-fill:#000000;");

        VBox colorBox = new VBox(colorName);
        colorBox.setAlignment(Pos.CENTER);
        colorBox.setPadding(new Insets(20));
        colorBox.setStyle("-fx-background-color:#ffffff;");
        borderPane.setCenter(colorBox);

        listView.setOnMouseClicked(event -> {
            String selectedItem = listView.getSelectionModel().getSelectedItem();

            if (selectedItem == null) {
                return;
            }

            String backgroundColor = "#ffffff";
            String textColor = "#000000";

            switch (selectedItem) {
                case "Orange":
                    backgroundColor = "orange";
                    textColor = "black";
                    break;
                case "Red":
                    backgroundColor = "red";
                    textColor = "white";
                    break;
                case "Blue":
                    backgroundColor = "blue";
                    textColor = "white";
                    break;
                default:
                    break;
            }

            colorBox.setStyle("-fx-background-color:" + backgroundColor + ";");
            colorName.setText(selectedItem);
            colorName.setStyle("-fx-font-size:28px; -fx-font-weight:bold; -fx-text-fill:" + textColor + ";");
        });

        Scene scene = new Scene(borderPane, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
