package views;

import  main.Main;
import controllers.*;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.collections.*;
import javafx.geometry.Pos;
import javafx.scene.layout.Priority;

public class BugReportView {

    
    GridPane gp;
    private Hyperlink link[];
    private Label submitBugLabel, bugCategoryLabel, categoryLabel1, categoryLabel2, categoryLabel3;
    private TextField titleField;
    private TextArea descriptionField;
    private Label newBug, title, description;
    private Button google, firefox, ie, back, submit;
    private Image chrome, ff, IE;
    private ImageView chromeIcon, ffIcon, IEIcon;

    // page 1
    public GridPane bugReport() {
        // controller object
        HomeController homeControl = new HomeController();
        DashboardController dashboardControl = new DashboardController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        gp = Main.mainGrid(); // create default grid
        HBox hb = new HBox(4);

        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
        link[1].setOnAction(e -> dashboardControl.displayDashboard());
        link[2].setOnAction(e -> loginControl.LogOut());

        hb.getChildren().addAll(link);

        submitBugLabel = new Label("Submit a bug");
        submitBugLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        bugCategoryLabel = new Label("Bug Category");
        bugCategoryLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 15));

        chrome = new Image("icons/Chrome.jpg");
        chromeIcon = new ImageView(chrome);
        chromeIcon.setFitHeight(80);
        chromeIcon.setPreserveRatio(true);
        google = new Button("Google Chrome");
        google.setGraphic(chromeIcon);

        categoryLabel1 = new Label("Bugs only found in Google Chrome");
        categoryLabel1.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 12));

        ff = new Image("icons/Firefox.jpg");
        ffIcon = new ImageView(ff);
        ffIcon.setFitHeight(80);
        ffIcon.setPreserveRatio(true);
        firefox = new Button("Mozilla FireFox");
        firefox.setGraphic(ffIcon);
        categoryLabel2 = new Label("Bugs only found in Firefox");
        categoryLabel2.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 12));

        IE = new Image("icons/IE.jpg");
        IEIcon = new ImageView(IE);
        IEIcon.setFitHeight(80);
        IEIcon.setPreserveRatio(true);
        ie = new Button("Internet Explorer");
        ie.setGraphic(IEIcon);
        categoryLabel3 = new Label("Bugs only found in Internet Explorer");
        categoryLabel3.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 12));

        EventHandler<ActionEvent> categoryHandler = (ActionEvent e) -> {
            bugReportControl.displayBugReportPage2();
        };
        google.addEventFilter(ActionEvent.ACTION, categoryHandler);
        firefox.addEventFilter(ActionEvent.ACTION, categoryHandler);
        ie.addEventFilter(ActionEvent.ACTION, categoryHandler);

        gp.add(submitBugLabel, 0, 0);
        gp.add(hb, 4, 0);
        gp.add(bugCategoryLabel, 0, 1);
        gp.add(google, 2, 2);
        gp.add(firefox, 3, 2);
        gp.add(ie, 4, 2);
        gp.add(categoryLabel1, 2, 3);
        gp.add(categoryLabel2, 3, 3);
        gp.add(categoryLabel3, 4, 3);
        return gp;
    }

    // page 2
    public GridPane bugReport2() {
        HomeController homeControl = new HomeController();
        DashboardController dashboardControl = new DashboardController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        gp = Main.mainGrid(); // create default grid
        HBox hb = new HBox(4);
        HBox buttonBox = new HBox(2);

        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
        link[1].setOnAction(e -> dashboardControl.displayDashboard());
        link[2].setOnAction(e -> loginControl.LogOut());

        hb.getChildren().addAll(link);

        newBug = new Label("New Bug");
        newBug.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        title = new Label("Title: ");
        title.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));

        titleField = new TextField();

        description = new Label("Description: ");
        title.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        descriptionField = new TextArea();

        back = new Button("Back");
        submit = new Button("Submit");
        back.setOnAction(e -> bugReportControl.displayBugReportPage1());
        
        buttonBox.getChildren().addAll(back, submit);
        buttonBox.setSpacing(400);
        buttonBox.setAlignment(Pos.CENTER);
        
        gp.add(newBug, 0, 0);
        gp.add(hb, 4, 0);
        gp.add(title, 0, 1);
        gp.add(titleField, 1, 1, 2,1);
        gp.add(description, 0, 2);
        gp.add(descriptionField, 1, 2, 2, 1);
        gp.add(buttonBox, 1, 3,2,1);
//        gp.add(submit, 2, 3);
        return gp;
    }

}
