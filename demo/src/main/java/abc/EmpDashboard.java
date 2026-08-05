package abc;

import java.util.List;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.scene.Scene;
import abc.model.Employee;
import javafx.scene.text.Text;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;

public class EmpDashboard  extends Application {
    @Override
    public void start(javafx.stage.Stage primaryStage) throws Exception {
        primaryStage.setTitle("Employee Dashboard");
        primaryStage.show();

        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color:#000000;");

        Text text = new Text(" Employee Dashboard");
        text.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-fill:#ffffff;");
        borderPane.setTop(text);

        ListView<String> listView = new ListView<>();
        listView.getItems().addAll("Dashboard", "Students List", "Colleges");
        borderPane.setLeft(listView);

        listView.setStyle("-fx-background-color:#ffffff; -fx-font-size:16px; -fx-padding:10px;");
        listView.setOnMouseClicked(event->{
            String selectedItem = listView.getSelectionModel().getSelectedItem();
            System.out.println("Selected Item: " + selectedItem);
            if (selectedItem != null) {
                switch (selectedItem) {
                    case "Dashboard":
                        
                        break;
                    case "Students List":
                        
                        break;
                    case "Colleges":
                       
                        break;
                }
            }
        });

        TableView<Employee> tableView = new TableView<>();
        tableView.setStyle("-fx-background-color:#ffffff; -fx-font-size:16px; -fx-padding:10px;");

        TableColumn<Employee, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setPrefWidth(100);
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        tableView.getColumns().add(idColumn);



        TableColumn<Employee, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setPrefWidth(200);
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        tableView.getColumns().add(nameColumn);


        TableColumn<Employee, Double> salaryColumn = new TableColumn<>("Salary");
        salaryColumn.setPrefWidth(150);
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
        tableView.getColumns().add(salaryColumn);

        tableView.getItems().addAll(
                new Employee(1, "Rohit Sharma", 70000.0),
                new Employee(2, "Virat Kohli", 60000.0),
                new Employee(3, "Jasprit Bumrah", 55000.0)
        );

        tableView.setOnMouseClicked(mouseEvent->{
            Employee selectedEmployee = tableView.getSelectionModel().getSelectedItem();
            System.out.println(selectedEmployee.getName());
        });

        borderPane.setCenter(tableView);

        Text CopyrightText = new Text("© 2026 Employee Dashboard. All rights reserved.");
        borderPane.setStyle("-fx-background-color:#000000; -fx-padding:10px;");
        borderPane.setBottom(CopyrightText);

        Text websiteText = new Text("Visit our website: www.core2web.com");
        websiteText.setStyle("-fx-fill:#ffffff;");

        HBox hbox = new HBox(10, CopyrightText, websiteText);
        hbox.setStyle("-fx-alignment:center; -fx-padding:10px;");
        borderPane.setBottom(hbox);

        Scene scene = new Scene(borderPane, 1400, 700);
        primaryStage.setScene(scene);

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}    
