package abc;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class IPLPlayer extends Application {

    @Override
    public void start(Stage FormStage) {

        FormStage.setTitle("IPL Players");
        FormStage.setWidth(1000);
        FormStage.setHeight(700);

       
        Image logoImage = new Image("images/ipl.jpg"); 
        ImageView logoImageView = new ImageView(logoImage);
        logoImageView.setFitHeight(500);
        logoImageView.setFitWidth(700);
        

        Text pName = new Text("Player Name");
        pName.setStyle("-fx-font-size:14px;");

        Text tName = new Text("Team Name: -");
        tName.setStyle("-fx-font-size:14px;");

        Text jerNo = new Text("Jersey Number: -");
        jerNo.setStyle("-fx-font-size:14px;");

        VBox detailsBox = new VBox(10, pName, tName, jerNo);
        detailsBox.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-padding: 15;");

        VBox centBox = new VBox(30, logoImageView, detailsBox);
        centBox.setStyle("-fx-alignment: top-center; -fx-padding: 20;");

        Text formTitle = new Text("IPL Player Details");
        formTitle.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        Text nameLabel = new Text("Player Name:");
        nameLabel.setStyle("-fx-font-size:14px; -fx-font-weight:bold;");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter player name:");
        nameField.setPrefWidth(250);

        Text teamLabel = new Text("Team Name:");
        teamLabel.setStyle("-fx-font-size:14px; -fx-font-weight:bold;");
        TextField teamField = new TextField();
        teamField.setPromptText("Enter player's team:");
        teamField.setPrefWidth(250);

        Text jerseyLabel = new Text("Jersey Number:");
        jerseyLabel.setStyle("-fx-font-size:14px; -fx-font-weight:bold;");
        TextField jerseyField = new TextField();
        jerseyField.setPromptText("Enter player's jersey number:");
        jerseyField.setPrefWidth(250);

        Button submitButton = new Button("Submit");
        submitButton.setStyle("-fx-font-size:14px; -fx-padding: 5px 10px; -fx-background-color: #5ae71ece; -fx-text-fill: #ffffff; -fx-border-radius: 5; -fx-background-radius: 5;");

        submitButton.setOnAction(event -> {
            String playerName = nameField.getText();
            String teamName = teamField.getText();
            String jerseyNumber = jerseyField.getText();

            if (!playerName.isEmpty() && !teamName.isEmpty() && !jerseyNumber.isEmpty()) {
                pName.setText("Player Name: " + playerName);
                tName.setText("Team Name: " + teamName);
                jerNo.setText("Jersey Number: " + jerseyNumber);
            } else {
                pName.setText("Player Name: -");
                tName.setText("Team Name: -");
                jerNo.setText("Jersey Number: -");
            }
        });

     



        Scene scene = new Scene(centBox, 1000, 700);
        FormStage.setScene(scene);

        FormStage.show();





}
public static void main(String[] args) {
        launch(args);
    }
}
