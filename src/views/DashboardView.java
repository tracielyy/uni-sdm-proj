package views;

import controllers.*;
import models.*;
import main.Main;

import javafx.event.EventHandler;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.util.Callback;

public class DashboardView{
    
    GridPane gp;   
    
//dashboard for bug reporters
    public GridPane reporterDashboard(String username)
    {   
        BugReport bugReport = new BugReport();
        HomeController homeControl = new HomeController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        DashboardController dashboardControl = new DashboardController();
        Hyperlink link[];
        Label dashboardLabel;        
        HBox hb = new HBox(4);
        
        ObservableList<BugReport> data = FXCollections.observableArrayList(dashboardControl.retrieveUserBugReports(username));
        gp = Main.mainGrid();		
        hb.setSpacing(20);
	
        link = new Hyperlink[2];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
        link[1].setOnAction(e -> loginControl.LogOut());

        dashboardLabel = new Label ("Bugs reported by you");
        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));        
	hb.getChildren().add(dashboardLabel);        
        hb.getChildren().addAll(link);        
        
        TableView<BugReport> table = new TableView<BugReport>();
        TableColumn bugIdCol = new TableColumn("Bug ID");
        bugIdCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("bugId"));
        TableColumn titleCol = new TableColumn("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("title"));
        TableColumn priorityCol = new TableColumn("Priority");
        priorityCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("priority"));
        TableColumn statusCol = new TableColumn("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("status"));
        TableColumn assignedToCol = new TableColumn("Assigned To");
        assignedToCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("assignee"));
        TableColumn dateReportedCol = new TableColumn("Date Reported");
        dateReportedCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("dateReported"));       
        
        table.setItems(data);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol);
        
        Button reportBug = new Button ("Report bug");
        reportBug.setOnAction(e -> bugReportControl.displayBugReportPage1());
        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.getChildren().addAll(reportBug, table);
        
        gp.add(hb,0,0);
        gp.add(vbox, 0, 1);        
        return gp;
    }
    
    //dashboard for developers
    public GridPane developerDashboard(String username)
    {
        BugReport bugReport = new BugReport();
        HomeController homeControl = new HomeController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        DashboardController dashboardControl = new DashboardController();
        BugInfoController bugInfoControl = new BugInfoController();
        Hyperlink link[];
        Label dashboardLabel;        
        HBox hb = new HBox(4);
        ObservableList<BugReport> data = FXCollections.observableArrayList(dashboardControl.retrieveUserBugReports(username));
        
        gp = Main.mainGrid();
        hb.setSpacing(20);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
        link[1].setOnAction(e -> loginControl.LogOut());

        dashboardLabel = new Label("Bugs assigned to you");
        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        hb.getChildren().add(dashboardLabel);
        hb.getChildren().addAll(link);
        
        TableView<BugReport> table = new TableView<BugReport>();
        TableColumn bugIdCol = new TableColumn("Bug ID");
        bugIdCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("bugId"));
        TableColumn titleCol = new TableColumn("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("title"));
        TableColumn priorityCol = new TableColumn("Priority");
        priorityCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("priority"));
        TableColumn statusCol = new TableColumn("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("status"));
        TableColumn assignedToCol = new TableColumn("Assigned To");
        assignedToCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("assignee"));
        TableColumn dateReportedCol = new TableColumn("Date Reported");
        dateReportedCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("dateReported"));
        
        //button to move user to bug info page
        TableColumn submitSolutionCol = new TableColumn("Submit Solution");
        Callback<TableColumn<BugReport, String>, TableCell<BugReport, String>> cellFactory
                = new Callback<TableColumn<BugReport, String>, TableCell<BugReport, String>>() {
            @Override
            public TableCell call(final TableColumn<BugReport, String> param) {
                final TableCell<BugReport, String> cell = new TableCell<BugReport, String>() {

                    final Button btn = new Button("Click here");

                    @Override
                    public void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                            setText(null);
                        } else {
                            btn.setOnAction(event -> {
                                BugReport bugReport = getTableView().getItems().get(getIndex());
                                bugInfoControl.displayBugInfo(bugReport);
                            });
                            setGraphic(btn);
                            setText(null);
                        }
                    }
                };
                return cell;
            }
        };
        submitSolutionCol.setCellFactory(cellFactory);
        table.setItems(data);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol, submitSolutionCol);
        
        gp.add(hb, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }

    //dashboard for triagers
    public GridPane triagerDashboard(String username)
    {
        BugReport bugReport = new BugReport();
        HomeController homeControl = new HomeController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        DashboardController dashboardControl = new DashboardController();
        Hyperlink link[];
        Label dashboardLabel;        
        HBox hb = new HBox(4);
        ObservableList<BugReport> data = FXCollections.observableArrayList(dashboardControl.retrieveUserBugReports(username));
        
	gp = Main.mainGrid();
        
        hb.setSpacing(20);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
        link[1].setOnAction(e -> loginControl.LogOut());

        dashboardLabel = new Label("Bugs reported");
        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        hb.getChildren().add(dashboardLabel);
        hb.getChildren().addAll(link);
        
        TableView<BugReport> table = new TableView<BugReport>();
        table.setEditable(true);
        TableColumn bugIdCol = new TableColumn("Bug ID");
        bugIdCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("bugId"));
        TableColumn titleCol = new TableColumn("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("title"));
        TableColumn priorityCol = new TableColumn("Priority");
        priorityCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("priority"));
        TableColumn statusCol = new TableColumn("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("status"));
        TableColumn assignedToCol = new TableColumn("Assigned To");
        assignedToCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("assignee"));
        TableColumn dateReportedCol = new TableColumn("Date Reported");
        dateReportedCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("dateReported"));
        
        assignedToCol.setOnEditCommit(new EventHandler<CellEditEvent<BugReport, String>>()
        {
            @Override
            public void handle(CellEditEvent<BugReport, String> t)
            {
                ((BugReport) t.getTableView().getItems().get(t.getTablePosition().getRow())).setAssignee(t.getNewValue());
            }
        }
        );
        
        table.setItems(data);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol);
        
        gp.add(hb, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }
    
    //button to move user to bug info page
    public GridPane reviewerDashboard(String username)
    {
        BugReport bugReport = new BugReport();
        HomeController homeControl = new HomeController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        DashboardController dashboardControl = new DashboardController();
        BugInfoController bugInfoControl = new BugInfoController();
        Hyperlink link[];
        Label dashboardLabel;        
        HBox hb = new HBox(4);
        ObservableList<BugReport> data = FXCollections.observableArrayList(dashboardControl.retrieveUserBugReports(username));
       
        gp = Main.mainGrid();
        hb.setSpacing(20);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout"); 

        link[0].setOnAction(e -> homeControl.displayHome());
        link[1].setOnAction(e -> loginControl.LogOut());

        dashboardLabel = new Label("Bugs repotered");
        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        hb.getChildren().add(dashboardLabel);
        hb.getChildren().addAll(link);
        
        TableView<BugReport> table = new TableView<BugReport>();
        TableColumn bugIdCol = new TableColumn("Bug ID");
        bugIdCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("bugId"));
        TableColumn titleCol = new TableColumn("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("title"));
        TableColumn priorityCol = new TableColumn("Priority");
        priorityCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("priority"));
        TableColumn statusCol = new TableColumn("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("status"));
        TableColumn assignedToCol = new TableColumn("Assigned To");
        assignedToCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("assignee"));
        TableColumn dateReportedCol = new TableColumn("Date Reported");
        dateReportedCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("dateReported"));
        //hyperlink
        TableColumn viewBugCol = new TableColumn("View Bug");
        Callback<TableColumn<BugReport, String>, TableCell<BugReport, String>> cellFactory
                = new Callback<TableColumn<BugReport, String>, TableCell<BugReport, String>>() {
            @Override
            public TableCell call(final TableColumn<BugReport, String> param) {
                final TableCell<BugReport, String> cell = new TableCell<BugReport, String>() {

                    final Button btn = new Button("Click here");

                    @Override
                    public void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                            setText(null);
                        } else {
                            btn.setOnAction(event -> {
                                BugReport bugReport = getTableView().getItems().get(getIndex());
                                bugInfoControl.displayBugInfo(bugReport);
                            });
                            setGraphic(btn);
                            setText(null);
                        }
                    }
                };
                return cell;
            }
        };
        viewBugCol.setCellFactory(cellFactory);
        table.setItems(data);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol, viewBugCol);
        
        gp.add(hb, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }
}
