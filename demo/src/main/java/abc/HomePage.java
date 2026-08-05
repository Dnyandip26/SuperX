package abc;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HomePage extends Application {
    public static Stage homeStage;
    private Scene scene;
    @Override
    public void start(Stage HomeStage) {
        homeStage = HomeStage;
        scene = new Scene(new Group());

        HomeStage.setTitle("Programming Languages and Frameworks");
        HomeStage.setWidth(800);
        HomeStage.setHeight(600);
        Text title = new Text("Programming Languages and Frameworks");
        title.setStyle("-fx-font-size:24px; -fx-font-weight:bold;");
       

        Text text1 = new Text("Java");
        text1.setStyle("-fx-font-size:16px;");

        Text text2 = new Text("Python");
        text2.setStyle("-fx-font-size:16px;");

        Text text3 = new Text("JavaScript");
        text3.setStyle("-fx-font-size:16px;");

        Text text4 = new Text("C#");
        text4.setStyle("-fx-font-size:16px;");

        Image image1 = new Image("images/JavaLogo.jpg");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitHeight(100);
        imageView1.setFitWidth(100);

        Image image2 = new Image("images/PythonLogo.jpg");
        ImageView imageView2 = new ImageView(image2);
        imageView2.setFitHeight(100);
        imageView2.setFitWidth(100);

        Image image3 = new Image("images/JSLogo.png");
        ImageView imageView3 = new ImageView(image3);
        imageView3.setFitHeight(100);
        imageView3.setFitWidth(100);

        Image image4 = new Image("images/C#Logo.png");
        ImageView imageView4 = new ImageView(image4);
        imageView4.setFitHeight(100);
        imageView4.setFitWidth(100);

        

        Text fr1 = new Text("Spring");
        fr1.setStyle("-fx-font-size:16px;");

        Text fr2 = new Text("Django");
        fr2.setStyle("-fx-font-size:16px;");

        Text fr3 = new Text("React");
        fr3.setStyle("-fx-font-size:16px;");

        Text fr4 = new Text("ASP.NET");
        fr4.setStyle("-fx-font-size:16px;");

        Image frImage1 = new Image("images/SpringLogo.png");
        ImageView frImageView1 = new ImageView(frImage1);
        frImageView1.setFitHeight(100);
        frImageView1.setFitWidth(100);

        Image frImage2 = new Image("images/DjangoLogo.png");
        ImageView frImageView2 = new ImageView(frImage2);
        frImageView2.setFitHeight(100);
        frImageView2.setFitWidth(100);

        Image frImage3 = new Image("images/ReactLogo.jpg");
        ImageView frImageView3 = new ImageView(frImage3);
        frImageView3.setFitHeight(100);
        frImageView3.setFitWidth(100);

        Image frImage4 = new Image("images/ASPLogo.png");
        ImageView frImageView4 = new ImageView(frImage4);
        frImageView4.setFitHeight(100);
        frImageView4.setFitWidth(100);

        

        VBox javaBox = new VBox(5, text1, imageView1);
        VBox pythonBox = new VBox(5, text2, imageView2);
        VBox jsBox = new VBox(5, text3, imageView3);
        VBox csharpBox = new VBox(5, text4, imageView4);

        VBox languageBox = new VBox(20, javaBox, pythonBox, jsBox, csharpBox);

        

        VBox springBox = new VBox(5, fr1, frImageView1);
        VBox djangoBox = new VBox(5, fr2, frImageView2);
        VBox reactBox = new VBox(5, fr3, frImageView3);
        VBox aspBox = new VBox(5, fr4, frImageView4);

        VBox frameworkBox = new VBox(20, springBox, djangoBox, reactBox, aspBox);


        HBox mainBox = new HBox(100, languageBox, frameworkBox);

        Button goToFormButton = new Button("Go to Form Page");
        goToFormButton.setStyle("-fx-font-size:14px; -fx-padding: 5px 10px; -fx-background-color: #5ae71ece; -fx-text-fill: #ffffff; -fx-border-radius: 5; -fx-background-radius: 5;");
        goToFormButton.setOnAction(event -> {
            FormPage formPage = new FormPage();
            System.out.println("Navigating to Form Page...");
            formPage.start(HomeStage);
        });

        VBox finalBox = new VBox(20, title, mainBox, goToFormButton);
        finalBox.setLayoutX(30);
        finalBox.setLayoutY(20);

        Group root = new Group();
        root.getChildren().add(finalBox);

        Scene scene = new Scene(root, 800, 600);

        HomeStage.setScene(scene);
        HomeStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}