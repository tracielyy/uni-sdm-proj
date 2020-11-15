/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package views;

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
import models.User;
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
    private VBox vbox = new VBox();
    
    public GridPane displayReport (User user)
    {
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
        
        Button generateReport = new Button("Generate Report");
        EventHandler<ActionEvent> generateReportEventHandler = (ActionEvent e) -> {
            if (reportType.getValue() != null && !reportType.getValue().toString().isEmpty()){
                reportControl.displayTable(reportType.getValue().toString());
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
        gp.add(row3, 0, 2, 3, 1);
        gp.add (vbox, 0, 3);
        
        return gp;
    }
    
    public void monthlyBugReportStat()
    {
        tableLabel = new Label("Bugs reported in a month");
        
        TableColumn monthCol = new TableColumn("Month");
        TableColumn numberCol = new TableColumn("Number of Bugs Reported");
        
        statsTable.getColumns().addAll(monthCol, numberCol);
        
        vbox.getChildren().addAll(tableLabel, statsTable);
   }
    
    public void weeklyBugFixedStat()
    {
        tableLabel = new Label ("Bugs resolved in a week");
        
        TableColumn weekCol = new TableColumn("Week");
        TableColumn numberCol = new TableColumn("Number of Bugs Fixed");
        
        statsTable.getColumns().addAll(weekCol, numberCol);
        vbox.getChildren().addAll(tableLabel, statsTable);
    }
    
    public void bestReporter()
    {
        tableLabel = new Label("Best performed reporters");
        
        TableColumn nameCol = new TableColumn("Reporter");
        TableColumn numberCol = new TableColumn("Number of Bugs Reported");
        
        statsTable.getColumns().addAll(nameCol, numberCol);
        vbox.getChildren().addAll(tableLabel, statsTable);
    }
    
    public void bestDeveloper()
    {
        tableLabel = new Label("Best performed Developers");
        
        TableColumn nameCol = new TableColumn("Developer");
        TableColumn numberCol = new TableColumn("Number of Bugs Fixed");
        
        statsTable.getColumns().addAll(nameCol, numberCol);
        vbox.getChildren().addAll(tableLabel, statsTable);
    }
}
