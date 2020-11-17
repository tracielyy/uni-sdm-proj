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
import javafx.scene.layout.VBox;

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
        naviBox.setSpacing(200.0);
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
        naviBox.setSpacing(200.0);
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
        
        VBox documentBox = new VBox();
        documentBox.getChildren().addAll(documentLink);
        
        report = new Label("This documentation undoubtly has bugs. If you find a bug, please file them ");
        report.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 12));
        reportLink = new Hyperlink[1];
        reportLink[0] = new Hyperlink("here");
        reportLink[0].setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 12));
        reportLink[0].setOnAction(e -> bugReportControl.displayBugReportPage1(user));

        HBox reportBox = new HBox();
        reportBox.getChildren().addAll(report, reportLink[0]);
        
        documentBox.getChildren().addAll(reportBox);
        documentBox.setSpacing(50);
        gp.add(naviBox, 0, 0);
        gp.add(documentBox, 0, 1);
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
                
        Label label = new Label("This project is done by: ");
        Label label2 = new Label("Leader: Hiap Kai Xiang");
        Label label3 = new Label("Joel Koh");
        Label label4 = new Label("Gan Shi Jie");
        Label label5 = new Label("Tan Bo Jue");
        Label label6 = new Label("Yan Ying Ling");
        Label label7 = new Label("Ee Hao Shue");
        Label label8 = new Label("Lee Jin Hui");
        
        label.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        label2.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        label3.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        label4.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        label5.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        label6.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        label7.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        label8.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        
        VBox vbox = new VBox();
        vbox.getChildren().addAll(label,label2,label3, label4, label5, label6, label7, label8);
        vbox.setSpacing(10);
        gp.add(naviBox, 0, 0);
        gp.add(vbox, 0, 1);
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
                               
        VBox vbox1 = new VBox();
        VBox vbox2 = new VBox();
        VBox vbox3 = new VBox();
        VBox vbox4 = new VBox();
        VBox vbox5 = new VBox();
        VBox vbox6 = new VBox();
        VBox vbox7 = new VBox();
        VBox vbox8 = new VBox();
        VBox guideInfo = new VBox();
        
        Label label = new Label("2.1 Account Creation");
        label.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 15));
        
        Label label2 = new Label("Welcome to 1SEM4K Bug Reporting System");
        label2.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));        
        
        Label label3 = new Label("2.2 Report a Bug");
        label3.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 15));
        
        Label label4 = new Label("You can report a bug using the link below or proceed to home page report bug button");
        label4.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        
        Label label5 = new Label("2.3 Edit a Bug");
        label5.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 15));
        
        Label label6 = new Label("Only Triagers, Reviewers and Developers are allowed to make edits to a bug report");
        label6.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));           
        
        Label label7 = new Label("2.3.1 Adding attachments");
        label7.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 15));
        
        Label label8 = new Label("Only developers are allowed to add attachments that contain the bug fixes to the bug ");
        label8.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        
        Label label9 = new Label("2.4 Finding Bugs");
        label9.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 15));
        
        Label label10 = new Label("You can search for bug reports using the advanced search funciton if you want a specific kind of bug\nIf not you can use the search bar to find");
        label10.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));       
        
        Label label11 = new Label("2.4.1 Advanced Search");
        label11.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 15));
        
        Label label12 = new Label("Select one of each category and then click on search to find the bug");
        label12.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        
        vbox1.getChildren().addAll(label, label2);
        vbox2.getChildren().addAll(label3, label4);
        
                
        vbox3.getChildren().addAll(label5, label6);        
        vbox4.getChildren().addAll(label7, label8);        
        
        
        vbox5.getChildren().addAll(label9, label10);
        vbox6.getChildren().addAll(label11, label12);
        
        guideInfo.getChildren().addAll(vbox1, vbox2, vbox3, vbox4, vbox5, vbox6);
        guideInfo.setSpacing(20);
        
        gp.add(naviBox, 0, 0);
        gp.add(guideInfo, 0, 1);
                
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
        
        Label label = new Label("Any issues with the app please contact any of the team!!");
        label.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        gp.add(naviBox, 0, 0);
        gp.add(label, 0, 1, 2, 2);
        return gp;
    }    
    
}
