package boundaries;

import main.Main;
import controllers.*;

import enums.Category;
import enums.Role;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.geometry.Pos;
import entities.User;

public class BugReportView {

    GridPane gp;
    private Hyperlink link[];
    private Label submitBugLabel, bugCategoryLabel, categoryLabel1, categoryLabel2, categoryLabel3;
    private TextField titleField;
    private TextArea descriptionField;
    private Label newBug, classification, title, description;
    private Button google, firefox, ie, back, submit;
    private Image chrome, ff, IE;
    private ImageView chromeIcon, ffIcon, IEIcon;
    private RadioButton defect, enhance, task;


    // page 1
    public GridPane bugReport(User user) {
        // controller object
        HomeController homeControl = new HomeController();
        DashboardController dashboardControl = new DashboardController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        StatisticsController statsControl = new StatisticsController();
        gp = Main.mainGrid(); // create default grid
        HBox hb = new HBox(4);

        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashboardControl.displayDashboard(user));
        link[2].setOnAction(e -> statsControl.displayReport(user));        
        link[3].setOnAction(e -> loginControl.LogOut());
        
        if(user.getRole() == Role.Triager)
            link[2].setVisible(true);
        else
            link[2].setVisible(false);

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
        firefox = new Button("Mozilla Firefox");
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

        /* Category use enum for input control */
        google.setOnAction(e -> bugReportControl.displayBugReportPage2(Category.Chrome, user));
        firefox.setOnAction(e -> bugReportControl.displayBugReportPage2(Category.Mozilla, user));
        ie.setOnAction(e -> bugReportControl.displayBugReportPage2(Category.IE, user));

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
    public GridPane bugReport2(Category product, User user) {
        HomeController homeControl = new HomeController();
        DashboardController dashboardControl = new DashboardController();
        LoginController loginControl = new LoginController();
        BugReportController bugReportControl = new BugReportController();
        StatisticsController statsControl = new StatisticsController();
        gp = Main.mainGrid(); // create default grid
        HBox hb = new HBox(4);
        HBox buttonBox = new HBox(2);

        /* Navigation */
        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashboardControl.displayDashboard(user));
        link[2].setOnAction(e -> statsControl.displayReport(user));
        if(user.getRole() != Role.Triager)
        {
            link[2].setVisible(false);
        }
        link[3].setOnAction(e -> loginControl.LogOut());

        hb.getChildren().addAll(link);

        /* Header */
        newBug = new Label("Submit New Bug");
        newBug.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        /* Title */
        title = new Label("Title: ");
        title.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        titleField = new TextField();

        /* Classification Type */
        classification = new Label("Classification Type: ");
        classification.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        HBox typeRadioBtn = new HBox(3);
        ToggleGroup classGrp = new ToggleGroup();
        defect = new RadioButton("Defect");
        enhance = new RadioButton("Enhancement");
        task = new RadioButton("Task");
        defect.setToggleGroup(classGrp);
        enhance.setToggleGroup(classGrp);
        task.setToggleGroup(classGrp);
        typeRadioBtn.getChildren().addAll(defect, enhance, task);
        typeRadioBtn.setSpacing(15);
        Label type = new Label(); /* Use label to get radiobutton value */
        classGrp.selectedToggleProperty().addListener((ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) -> {
            RadioButton selectedRB = (RadioButton) classGrp.getSelectedToggle();
            if (selectedRB != null) {
                String s = selectedRB.getText();
                type.setText(s);
            }
        });


        /* Descriptions */
        description = new Label("Description: ");
        description.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        descriptionField = new TextArea();

        /* Buttons */
        back = new Button("Back");
        submit = new Button("Submit");
        back.setOnAction(e -> bugReportControl.displayBugReportPage1(user));
        submit.setOnAction(e -> {
            if (type.getText() != null) {
                bugReportControl.submitBug(titleField, descriptionField, product, type.getText(), user);
            } else {
                System.out.println("Radio button not selected");
            }
        });

        /* Contain the buttons */
        buttonBox.getChildren().addAll(back, submit);
        buttonBox.setSpacing(400);
        buttonBox.setAlignment(Pos.CENTER);

        /* Add to gridpane */
        gp.add(newBug, 0, 0);
        gp.add(title, 0, 1);
        gp.add(classification, 0, 2);
        gp.add(typeRadioBtn, 1, 2);
        gp.add(titleField, 1, 1, 2, 1);
        gp.add(description, 0, 3);
        gp.add(descriptionField, 1, 3, 2, 1);
        gp.add(hb, 4, 0);
        gp.add(buttonBox, 1, 4, 2, 1);
        return gp;
    }

}
