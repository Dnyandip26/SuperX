package abc;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class FormPage extends Application {

    @Override
    public void start(Stage FormStage) {

        FormStage.setTitle("User Registration Form");
        FormStage.setWidth(1000);
        FormStage.setHeight(700);

       
        Image logoImage = new Image("images/core2web.png"); // apne logo add kr dena
        ImageView logoImageView = new ImageView(logoImage);
        logoImageView.setFitHeight(120);
        logoImageView.setFitWidth(120);

        Text logoTitle = new Text("Registration Portal");
        logoTitle.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        
        Text submittedTitle = new Text("Submitted Details");
        submittedTitle.setStyle("-fx-font-size:16px; -fx-font-weight:bold; -fx-fill:#2c3e50;");

        Text nameDetailText = new Text("Name: -");
        nameDetailText.setStyle("-fx-font-size:14px;");

        Text phoneDetailText = new Text("Phone: -");
        phoneDetailText.setStyle("-fx-font-size:14px;");

        Text genderDetailText = new Text("Gender: -");
        genderDetailText.setStyle("-fx-font-size:14px;");

        Text addressDetailText = new Text("Address: -");
        addressDetailText.setStyle("-fx-font-size:14px;");

      
        VBox detailsBox = new VBox(10, submittedTitle, nameDetailText, phoneDetailText, genderDetailText, addressDetailText);
        detailsBox.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-padding: 15;");
        detailsBox.setPrefWidth(300);

        
        VBox leftBox = new VBox(30, logoImageView, logoTitle, detailsBox);
        leftBox.setStyle("-fx-alignment: top-center; -fx-padding: 20;");
        leftBox.setPrefWidth(400);

       

        Text formTitle = new Text("Registration Form");
        formTitle.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

       
        Text nameLabel = new Text("Name:");
        nameLabel.setStyle("-fx-font-size:14px;");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");
        nameField.setPrefWidth(250);

        VBox nameBox = new VBox(5, nameLabel, nameField);

        Text phoneLabel = new Text("Phone:");
        phoneLabel.setStyle("-fx-font-size:14px;");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter your phone number");
        phoneField.setPrefWidth(250);

        VBox phoneBox = new VBox(5, phoneLabel, phoneField);

       
        Text passwordLabel = new Text("Password:");
        passwordLabel.setStyle("-fx-font-size:14px;");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setPrefWidth(250);

        VBox passwordBox = new VBox(5, passwordLabel, passwordField);

        
        Text genderLabel = new Text("Gender:");
        genderLabel.setStyle("-fx-font-size:14px;");

        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton maleButton = new RadioButton("Male");
        maleButton.setToggleGroup(genderGroup);

        RadioButton femaleButton = new RadioButton("Female");
        femaleButton.setToggleGroup(genderGroup);

        RadioButton otherButton = new RadioButton("Other");
        otherButton.setToggleGroup(genderGroup);

        HBox genderButtonsBox = new HBox(15, maleButton, femaleButton, otherButton);
        VBox genderBox = new VBox(5, genderLabel, genderButtonsBox);

        
        Text addressLabel = new Text("Address:");
        addressLabel.setStyle("-fx-font-size:14px;");
        TextArea addressField = new TextArea();
        addressField.setPromptText("Enter your address");
        addressField.setPrefWidth(250);
        addressField.setPrefHeight(80);
        addressField.setWrapText(true);

        VBox addressBox = new VBox(5, addressLabel, addressField);

      
        Button submitButton = new Button("Submit");
        submitButton.setStyle("-fx-font-size:14px; -fx-padding: 10px 40px; -fx-background-color: #27ae60; -fx-text-fill: white;");
      
        submitButton.setOnAction(e -> {
            String name = nameField.getText();
            String phone = phoneField.getText();
            String password = passwordField.getText();
            String gender = "";
            if (maleButton.isSelected()) {
                gender = "Male";
            } else if (femaleButton.isSelected()) {
                gender = "Female";
            } else if (otherButton.isSelected()) {
                gender = "Other";
            }
            String address = addressField.getText();

            
            if (!name.isEmpty() && !phone.isEmpty() && !gender.isEmpty() && !address.isEmpty() && !password.isEmpty()) {
                nameDetailText.setText("Name: " + name);
                phoneDetailText.setText("Phone: " + phone);
                genderDetailText.setText("Gender: " + gender);
                addressDetailText.setText("Address: " + address);

               
                nameField.clear();
                phoneField.clear();
                passwordField.clear();
                genderGroup.selectToggle(null);
                addressField.clear();
            
            }
        });

       
        VBox rightBox = new VBox(20, formTitle, nameBox, phoneBox, passwordBox, genderBox, addressBox, submitButton);
        rightBox.setStyle("-fx-padding: 20;");
        rightBox.setPrefWidth(500);


        HBox mainBox = new HBox(30, leftBox, rightBox);
        mainBox.setStyle("-fx-padding: 10;");

        VBox finalBox = new VBox(mainBox);
        finalBox.setLayoutX(10);
        finalBox.setLayoutY(10);

        Group root = new Group();
        root.getChildren().add(finalBox);

        Scene scene = new Scene(root, 1000, 700);

        FormStage.setScene(scene);
        FormStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
