package views;

import controllers.*;
import main.Main;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.geometry.Insets;

public class DashboardView{
    
    GridPane gp;
    private Hyperlink link[];
    private Label dashboardLabel;
    private final TableView table = new TableView();
    private final TableColumn bugIdCol = new TableColumn("Bug ID");
    private final TableColumn titleCol = new TableColumn("Title");
    private final TableColumn priorityCol = new TableColumn("Priority");
    private final TableColumn statusCol = new TableColumn("Status");
    private final TableColumn assignedToCol = new TableColumn("Assigned To");
    private final TableColumn dateReportedCol = new TableColumn("Date Reported");    
    private final HBox hb = new HBox(4);
    
    HomeController homeControl = new HomeController();
    LoginController loginControl = new LoginController();
//dashboard for bug reporters
    public GridPane reporterDashboard()
    {        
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
        
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol);
        Button reportBug = new Button ("Report bug");
        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.getChildren().addAll(reportBug, table);
        
        gp.add(hb,0,0);
        gp.add(vbox, 0, 1);        
        return gp;
    }
    
    //dashboard for developers
    public GridPane developerDashboard()
    {
        gp = Main.mainGrid();
        hb.setSpacing(20);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
//        link[1].setOnAction(e -> LoginView.LogOut());

        dashboardLabel = new Label("Bugs assigned to you");
        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        hb.getChildren().add(dashboardLabel);
        hb.getChildren().addAll(link);

        TableColumn submitSolutionCol = new TableColumn("Submit Solution");
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol, submitSolutionCol);

        gp.add(hb, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }

    //dashboard for triagers
    public GridPane triagerDashboard()
    {
	gp = Main.mainGrid();
        table.setEditable(true);
        hb.setSpacing(20);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
//        link[1].setOnAction(e -> LoginView.LogOut());

        dashboardLabel = new Label("Bugs reported");
        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        hb.getChildren().add(dashboardLabel);
        hb.getChildren().addAll(link);

        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol);

        gp.add(hb, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }
    
    //dashboard for reviewers
    public GridPane reviewerDashboard()
    {
        gp = Main.mainGrid();
        hb.setSpacing(20);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout"); 

        link[0].setOnAction(e -> homeControl.displayHome());
//        link[1].setOnAction(e -> LoginView.LogOut());  // logout method

        dashboardLabel = new Label("Bugs repotered");
        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        hb.getChildren().add(dashboardLabel);
        hb.getChildren().addAll(link);

        TableColumn viewBugCol = new TableColumn("View Bug");
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, statusCol, assignedToCol, dateReportedCol, viewBugCol);

        gp.add(hb, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }
}
