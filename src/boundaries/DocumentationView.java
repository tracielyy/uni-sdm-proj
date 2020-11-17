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
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import static javafx.scene.layout.Region.USE_PREF_SIZE;

public class DocumentationView {
    
    private Hyperlink link[], documentLink[], reportLink[];
    private Label document, report;
    GridPane gp;
    HBox linkBox = new HBox(4);
    HBox naviBox = new HBox(2);

    public void displayTriagerNavi(User user) {
        HomeController homeControl = new HomeController();
        DashboardController dashControl = new DashboardController();
        LoginController loginControl = new LoginController();
        StatisticsController statsControl = new StatisticsController();
        
        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setMinWidth(USE_PREF_SIZE);

        linkBox.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft
        naviBox.getChildren().addAll(document, linkBox);
        naviBox.setSpacing(300.0);
        naviBox.setAlignment(Pos.CENTER);
    }

    public void displayNormalNavi(User user) {
        HomeController homeControl = new HomeController();
        DashboardController dashControl = new DashboardController();
        LoginController loginControl = new LoginController();
        
        
        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout"); // if user is logged in
        
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setMinWidth(USE_PREF_SIZE);

        linkBox.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft
        naviBox.getChildren().addAll(document, linkBox);
        naviBox.setSpacing(300.0);
        naviBox.setAlignment(Pos.CENTER);
    }
    
    public GridPane document(User user) {
        
        BugReportController bugReportControl = new BugReportController();
        DocumentationController documentControl = new DocumentationController();
        
        gp = Main.mainGrid(); // create default grid

        document = new Label("Documentation");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        if(user.getRole() == Role.Triager)
            displayTriagerNavi(user);
        else
            displayNormalNavi(user);        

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

        HBox reportBox = new HBox();
        reportBox.getChildren().addAll(report, reportLink[0]);
        
        gp.add(naviBox, 0, 0);
        gp.add(documentLink[0], 0, 1);
        gp.add(documentLink[1], 0, 2);
        gp.add(documentLink[2], 0, 3);
        gp.add(reportBox, 0, 4);
        return gp;
    }        
    
    public GridPane documentation(User user)
    {        
        gp = Main.mainGrid(); // create default grid

        document = new Label("About Us");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));        
        
        if(user.getRole() == Role.Triager)
            displayTriagerNavi(user);
        else
            displayNormalNavi(user);        
        
        gp.add(naviBox, 0, 0);
        return gp;
    }
    
    public GridPane userGuide(User user)
    {        
        gp = Main.mainGrid(); // create default grid

        document = new Label("User Guide");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));        
        
        if(user.getRole() == Role.Triager)
            displayTriagerNavi(user);
        else
            displayNormalNavi(user);      
        
        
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
        
        gp.add(naviBox, 0, 0);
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
        gp = Main.mainGrid(); // create default grid

        document = new Label("Administration Guide");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));        

        if(user.getRole() == Role.Triager)
            displayTriagerNavi(user);
        else
            displayNormalNavi(user);        
        
        gp.add(naviBox, 0, 0);
        return gp;
    }
}
