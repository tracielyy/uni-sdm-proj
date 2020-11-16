/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package boundaries;

import controllers.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import main.Main;
import entities.User;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class StatisticsView
{
    GridPane gp;
    HomeController homeControl = new HomeController();
    LoginController loginControl = new LoginController();
    BugInfoController bugInfoControl = new BugInfoController();    
    StatisticsController reportControl = new StatisticsController();
    
    private TableView statsTable = new TableView();
    private Label tableLabel;
    
    
    public GridPane displayReport (User user)
    {
        statsTable.setPrefWidth(300);
        
        HBox linkBox = new HBox(); // contain hyperlinks
        Hyperlink link[] = new Hyperlink[2]; // navigation links
        gp = Main.mainGrid();
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout");
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> loginControl.LogOut());
        linkBox.getChildren().addAll(link);
        linkBox.setSpacing(20);
        linkBox.setAlignment(Pos.BOTTOM_CENTER);
        
        HBox topBox = new HBox();
        
        Label reportView = new Label("View Statistics of Bugs Reported");
        reportView.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        topBox.getChildren().addAll(reportView, linkBox);
        topBox.setSpacing(450);
        
        HBox row3 = new HBox();
        HBox buttonBox = new HBox();
        ComboBox reportType = new ComboBox();
        reportType.getItems().addAll("Bugs reported in a month", "Bugs resolved in a week", "Best performed reporters", "Best performed Developers");
        VBox vbox = new VBox();
        Button generateReport = new Button("Generate Report");
        EventHandler<ActionEvent> generateReportEventHandler = (ActionEvent e) -> {
            if (reportType.getValue() != null && !reportType.getValue().toString().isEmpty()){
                if (!vbox.getChildren().isEmpty()){
                    tableLabel.setText("");
                    statsTable.getColumns().clear();
                    vbox.getChildren().clear();
                }
                
                switch(reportType.getValue().toString())
                {
                    case "Bugs reported in a month":
                        monthlyBugReportStat();                        
                        break;
                    case "Bugs resolved in a week":
                        weeklyBugFixedStat();                        
                        break;
                    case "Best performed reporters":
                        bestReporter();                        
                        break;
                    case "Best performed Developers":
                        bestDeveloper();                        
                        break;
                }                
                    vbox.getChildren().addAll(tableLabel, statsTable);                
            }
            else {
                Label note = new Label("Please select a search option");
                note.setTextFill(Color.RED);
                note.setVisible(true);

                row3.getChildren().add(note);
                row3.setAlignment(Pos.CENTER);
            }           
        };
        generateReport.addEventFilter(ActionEvent.ACTION, generateReportEventHandler);
        Button saveReport = new Button ("Save Report");
        
        buttonBox.getChildren().addAll(reportType, generateReport, saveReport);
        buttonBox.setSpacing(20);        
        
        gp.add (topBox, 0, 0);
        gp.add (buttonBox, 0, 1);
        gp.add (row3, 0, 2, 3, 1);
        gp.add (vbox, 0, 3);
        
        return gp;
    }
    
    public void monthlyBugReportStat()
    {
        tableLabel = new Label("Bugs reported in a month");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn monthCol = new TableColumn("Month");
        TableColumn numberCol = new TableColumn("Number of Bugs Reported");
        
        statsTable.getColumns().addAll(monthCol, numberCol);     
        String statement = "SELECT DATE(DATE_FORMAT(dateReported, '%Y-%m-01')) AS month_beginning, COUNT(*) AS total_bugs FROM BugReports GROUP BY DATE(DATE_FORMAT(dateReported, '%Y-%m-01')) ORDER BY DATE(DATE_FORMAT(dateReported, '%Y-%m-01'));";
        //ObservableList<> data = FXCollections.observableArrayList(statsControl.getStats(statement));
        //statsTable.setItems(data);
   }
    
    public void weeklyBugFixedStat()
    {
        tableLabel = new Label ("Bugs resolved in a week");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn weekCol = new TableColumn("Week");
        TableColumn numberCol = new TableColumn("Number of Bugs Fixed");
        
        statsTable.getColumns().addAll(weekCol, numberCol);
        String statement = "SELECT FROM_DAYS(TO_DAYS(dateReported) -MOD(TO_DAYS(dateReported) -1, 7)) AS week_beginning, COUNT(*) AS total_bugs FROM BugReports GROUP BY FROM_DAYS(TO_DAYS(dateReported) -MOD(TO_DAYS(dateReported) -1, 7)) ORDER BY FROM_DAYS(TO_DAYS(dateReported) -MOD(TO_DAYS(dateReported) -1, 7));";
        //ObservableList<> data = FXCollections.observableArrayList(statsControl.getStats(statement));
        //statsTable.setItems(data);
    }
    
    public void bestReporter()
    {
        tableLabel = new Label("Best performed reporters");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn nameCol = new TableColumn("Reporter");
        TableColumn numberCol = new TableColumn("Number of Bugs Reported");
        
        statsTable.getColumns().addAll(nameCol, numberCol);
        String statement = "SELECT reporter, COUNT(*) AS total_bugs FROM BugReports GROUP BY reporter ORDER By total_bugs DESC;";
        //ObservableList<> data = FXCollections.observableArrayList(statsControl.getStats(statement));
        //statsTable.setItems(data);
    }
    
    public void bestDeveloper()
    {
        tableLabel = new Label("Best performed Developers");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn nameCol = new TableColumn("Developer");
        TableColumn numberCol = new TableColumn("Number of Bugs Fixed");
        
        statsTable.getColumns().addAll(nameCol, numberCol);
        String statement = "SELECT developer, COUNT(*) AS total_bugs FROM BugReports GROUP BY developer ORDER By total_bugs DESC;";
        //ObservableList<> data = FXCollections.observableArrayList(statsControl.getStats(statement));
        //statsTable.setItems(data);
    }
}
