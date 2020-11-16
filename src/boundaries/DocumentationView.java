package boundaries;

// project library
import main.Main;
import controllers.*;
import enums.Role;

// java library
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import entities.User;

public class DocumentationView {
    
    private Hyperlink link[], documentLink[], reportLink[];
    private Label document, report;
    GridPane gp;

    public GridPane document(User user) {
        HomeController homeControl = new HomeController();
        DashboardController dashControl = new DashboardController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        DocumentationController documentControl = new DocumentationController();
        StatisticsController statsControl = new StatisticsController();
        gp = Main.mainGrid(); // create default grid

        document = new Label("Documentation");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        HBox hb = new HBox(4);

        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user));
        link[2].setOnAction(e -> statsControl.displayReport(user));        
        link[3].setOnAction(e -> loginControl.LogOut());
        
        if(user.getRole() == Role.Triager)
            link[2].setVisible(true);
        else
            link[2].setVisible(false);

        hb.getChildren().addAll(link);

        documentLink = new Hyperlink[3];
        documentLink[0] = new Hyperlink("1. About this document");
        documentLink[0].setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 20));
        documentLink[1] = new Hyperlink("2. User Guide");
        documentLink[1].setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 20));
        documentLink[2] = new Hyperlink("3. Admin Guide");
        documentLink[2].setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 20));

        documentLink[0].setOnAction(e -> documentControl.displayDocumentGuide(user));
        documentLink[1].setOnAction(e -> documentControl.displayUserGuide(user));
        documentLink[2].setOnAction(e -> documentControl.displayAdminGuide(user));
        
        report = new Label("This documentation undoubtly has bugs. If you find a bug, please file them ");
        report.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 12));
        reportLink = new Hyperlink[1];
        reportLink[0] = new Hyperlink("here");
        reportLink[0].setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 12));
        reportLink[0].setOnAction(e -> bugReportControl.displayBugReportPage1(user));

        gp.add(document, 0, 0);
        gp.add(hb, 4, 0);
        gp.add(documentLink[0], 2, 1);
        gp.add(documentLink[1], 2, 2);
        gp.add(documentLink[2], 2, 3);
        gp.add(report, 2, 4);
        gp.add(reportLink[0], 3, 4);
        return gp;
    }
    
    public GridPane documentation(User user)
    {
        HomeController homeControl = new HomeController();
        DashboardController dashControl = new DashboardController();
        LoginController loginControl = new LoginController();
        StatisticsController statsControl = new StatisticsController();
        
        gp = Main.mainGrid(); // create default grid

        document = new Label("About Us");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        
        HBox hb = new HBox(4);

        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user));
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());
        
        if(user.getRole() == Role.Triager)
            link[2].setVisible(true);
        else
            link[2].setVisible(false);
        
        hb.getChildren().addAll(link);
        
        gp.add(document, 0, 0);
        gp.add(hb, 4, 0);
        return gp;
    }
    
    public GridPane userGuide(User user)
    {
        HomeController homeControl = new HomeController();
        DashboardController dashControl = new DashboardController();
        LoginController loginControl = new LoginController();
        StatisticsController statsControl = new StatisticsController();
        
        gp = Main.mainGrid(); // create default grid

        document = new Label("User Guide");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        
        HBox hb = new HBox(4);

        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user));
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());
        
        if(user.getRole() == Role.Triager)
            link[2].setVisible(true);
        else
            link[2].setVisible(false);
        
        hb.getChildren().addAll(link);
        
        Label label = new Label("2.1 Account Creation");
        label.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
        Label label2 = new Label("2.2 Report a Bug");
        label2.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
        Label label3 = new Label("2.3 Edit a Bug");
        label3.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
        Label label4 = new Label("2.3.1 Adding attachments");
        label4.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
        Label label5 = new Label("2.4 Finding Bugs");
        label4.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
        Label label6 = new Label("2.4.1 Advanced Search");
        label6.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
        
        gp.add(document, 0, 0);
        gp.add(hb, 4, 0);
        gp.add(label, 0, 1);
        gp.add(label2, 0, 2);
        gp.add(label3, 0, 3);
        gp.add(label4, 0 , 4);
        gp.add(label5, 0 , 5);
        gp.add(label6, 0 , 6);
        
        return gp;
    }
    
    public GridPane adminGuide(User user)
    {
        HomeController homeControl = new HomeController();
        DashboardController dashControl = new DashboardController();
        LoginController loginControl = new LoginController();
        StatisticsController statsControl = new StatisticsController();
        
        gp = Main.mainGrid(); // create default grid

        document = new Label("Administration Guide");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        
        HBox hb = new HBox(4);

        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user));
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());

        if(user.getRole() == Role.Triager)
            link[2].setVisible(true);
        else
            link[2].setVisible(false);
        
        hb.getChildren().addAll(link);
        
        gp.add(document, 0, 0);
        gp.add(hb, 4, 0);
        return gp;
    }
}
