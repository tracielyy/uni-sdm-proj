/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package boundaries;

import controllers.*;
import entities.BugReport;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import main.Main;
import entities.User;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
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
    StatisticsController statsControl = new StatisticsController();
    DashboardController dashControl = new DashboardController();
    
    private TableView<BugReport> statsTable = new TableView();
    private Label tableLabel;
    
    
    public GridPane displayReport (User user)
    {
        statsTable.setPrefWidth(150);        
        
        gp = Main.mainGrid();
        
        HBox linkBox = new HBox(); // contain hyperlinks
        Hyperlink link[] = new Hyperlink[3]; // navigation links
        
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout");
        
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user));
        link[2].setOnAction(e -> loginControl.LogOut());
        linkBox.getChildren().addAll(link);
        linkBox.setSpacing(20);
        linkBox.setAlignment(Pos.BOTTOM_CENTER);
        
        HBox topBox = new HBox();
        
        Label reportView = new Label("View Statistics of Bugs Reported");
        reportView.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        topBox.getChildren().addAll(reportView, linkBox);
        topBox.setSpacing(150);
        
        HBox row3 = new HBox();
        HBox buttonBox = new HBox();
        ComboBox reportType = new ComboBox();
        reportType.getItems().addAll("Bugs reported in a month", "Bugs resolved in a week", "Best performed reporters", "Best performed Developers");
        VBox vbox = new VBox();
        Button generateReport = new Button("Generate Report");
        EventHandler<ActionEvent> generateStatsEventHandler = (ActionEvent e) -> {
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
        generateReport.addEventFilter(ActionEvent.ACTION, generateStatsEventHandler);
        
        Label statLabel = new Label("");
        statLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
        Button saveReport = new Button ("Save Report");
        EventHandler<ActionEvent> saveStatsEventHandler = (ActionEvent e) -> {            
            StringBuilder sb = new StringBuilder();
            sb.append(tableLabel.getText());
            sb.append(",");
            sb.append("\n");
            for (int i=0; i<statsTable.getColumns().size(); i++) {
                sb.append(statsControl.setStr(statsTable.getColumns().get(i).getText()));
            }
            sb.append("\n");
            for (int i=0; i<statsTable.getItems().size(); i++) {
                sb.append (statsControl.setStr(statsTable.getItems().get(i).statProperty().getValue()));
                sb.append(statsTable.getItems().get(i).countProperty().getValue());
                sb.append("\n");
            }
            sb.append("\n");
            if(statsControl.storeData(sb.toString())){
                statLabel.setText("Stats successfully saved to Report.xls");
                
            }
            else {
                statLabel.setText("Unable to save report");
            }
        };
        saveReport.addEventFilter(ActionEvent.ACTION, saveStatsEventHandler);
        
        buttonBox.getChildren().addAll(reportType, generateReport, saveReport, statLabel);
        buttonBox.setSpacing(20);        
        
        gp.add (topBox, 0, 0);
        gp.add (buttonBox, 0, 1);
        gp.add (row3, 0, 2, 2, 1);
        gp.add (vbox, 0, 3);
        
        return gp;
    }
    
    public void monthlyBugReportStat()
    {
        tableLabel = new Label("Bugs reported in a month");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn monthYearCol = new TableColumn("Year/Month");
        TableColumn countCol = new TableColumn("Number of Bugs Reported");
        
        statsTable.getColumns().addAll(monthYearCol, countCol);     
        
        monthYearCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("stat"));
        countCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("count"));
        
        String statement = "SELECT CONCAT(YEAR(dateReported),'/', MONTH(dateReported)) AS month_year, COUNT(bugId) AS total_bugs FROM BugReports GROUP BY month_year ORDER BY month_year DESC;";
      
        ObservableList<BugReport> data = FXCollections.observableArrayList(statsControl.getStats(statement));    
        statsTable.setItems(data);
   }
    
    public void weeklyBugFixedStat()
    {
        tableLabel = new Label ("Bugs resolved in a week");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn weekCol = new TableColumn("Week");
        TableColumn countCol = new TableColumn("Number of Bugs Fixed");
        
        statsTable.getColumns().addAll(weekCol, countCol);
        
        weekCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("stat"));
        countCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("count"));
        
        String statement = "SELECT FROM_DAYS(TO_DAYS(dateReported) -MOD(TO_DAYS(dateReported) -1, 7)) AS week_beginning, COUNT(bugId) AS total_bugs FROM BugReports WHERE dateClosed IS NOT NULL GROUP BY week_beginning ORDER BY week_beginning DESC;";
        ObservableList<BugReport> data = FXCollections.observableArrayList(statsControl.getStats(statement));
        statsTable.setItems(data);
    }
    
    public void bestReporter()
    {
        tableLabel = new Label("Best performed reporters");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn nameCol = new TableColumn("Reporter");
        TableColumn countCol = new TableColumn("Number of Bugs Reported");
        
        statsTable.getColumns().addAll(nameCol, countCol);
        
        nameCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("stat"));
        countCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("count"));
        
        String statement = "SELECT reporter, COUNT(bugId) AS total_bugs FROM BugReports WHERE reporter  IS NOT NULL GROUP BY reporter ORDER By total_bugs DESC;";
        ObservableList<BugReport> data = FXCollections.observableArrayList(statsControl.getStats(statement));
        statsTable.setItems(data);
    }
    
    public void bestDeveloper()
    {
        tableLabel = new Label("Best performed Developers");
        tableLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        TableColumn nameCol = new TableColumn("Developer");
        TableColumn countCol = new TableColumn("Number of Bugs Fixed");
        
        statsTable.getColumns().addAll(nameCol, countCol);
        
        nameCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("stat"));
        countCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("count"));
        
        String statement = "SELECT developer, COUNT(bugId) AS total_bugs FROM BugReports WHERE developer  IS NOT NULL GROUP BY developer ORDER By total_bugs DESC;";
        ObservableList<BugReport> data = FXCollections.observableArrayList(statsControl.getStats(statement));
        statsTable.setItems(data);
    }
}
