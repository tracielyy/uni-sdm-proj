package views;

import main.Main;
import models.*;
import controllers.*;
import enums.Role;
import java.text.ParseException;
import java.util.HashSet;
import javafx.collections.FXCollections;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import static javafx.scene.layout.Region.USE_PREF_SIZE;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class BugInfoView {

    private ScrollPane scrollInfoView;
    private GridPane gp;
    private Label titleLbl;

    private ComboBox statusDropDown;

    /* Controller Objects */
    LoginController loginControl = new LoginController();
    HomeController homeControl = new HomeController();
    DashboardController dashboardControl = new DashboardController();
    BugInfoController bugInfoControl = new BugInfoController();
    BugEditController bugEditControl = new BugEditController();
    /* Edit button */
    HBox editBtnBox = new HBox(2);

    /* Bug Info */
    VBox bugInfoSection = new VBox();

    /* Navigation */
    private Hyperlink link[];
    HBox linkBox = new HBox(4); // contain navi links

    /* Category */
    VBox categorySection = new VBox();
    HBox categoryRow1 = new HBox(2);

    /* People */
    VBox peopleSection = new VBox();
    HBox hb4 = new HBox(2);

    /* Details */
    VBox detailSection = new VBox();

    /* Attachment */
    VBox attachmentSection = new VBox();

    /* Comments */
    VBox commentSection = new VBox();

    /* Display Category Section */
    public void displayCategory(BugReport bugReport) {
        /* Fields */
        HBox productBox = new HBox(2);
        HBox typeBox = new HBox(2);
        HBox priorityBox = new HBox(2);

        categoryRow1.setSpacing(200);
        productBox.setSpacing(8);
        productBox.setAlignment(Pos.CENTER);
        typeBox.setSpacing(10);
        typeBox.setAlignment(Pos.CENTER);
        priorityBox.setSpacing(10);

        Label category = new Label("Category"); //Section label
        category.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        Label productLbl = new Label("Product:");
        productLbl.setTextFill(Color.DIMGREY);
        Label product = new Label(bugReport.getProduct());
        productBox.getChildren().addAll(productLbl, product);

        Label typeLbl = new Label("Type:");
        typeLbl.setTextFill(Color.DIMGREY);
        Label type = new Label(bugReport.getType());
        typeBox.getChildren().addAll(typeLbl, type);

        Label priorityLbl = new Label("Priority:");
        priorityLbl.setTextFill(Color.DIMGREY);
        Label priority = new Label(bugReport.getPriority());
        priorityBox.getChildren().addAll(priorityLbl, priority);

        categoryRow1.getChildren().addAll(productBox, typeBox);
        categorySection.setSpacing(10);
        categorySection.getChildren().addAll(category, categoryRow1, priorityBox);
    }

    /* Display People Section */
    public void displayPeople(BugReport bugReport) {
        /* Fields */
        HBox assigneeBox = new HBox(2);
        HBox triagerBox = new HBox(2);
        HBox reporterBox = new HBox(2);

        hb4.setSpacing(200);
        assigneeBox.setSpacing(10);
        assigneeBox.setAlignment(Pos.CENTER);
        triagerBox.setSpacing(10);
        triagerBox.setAlignment(Pos.CENTER);
        reporterBox.setSpacing(10);

        Label people = new Label("People");  // people section
        people.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        Label assigneeLbl = new Label("Assignee:");
        assigneeLbl.setTextFill(Color.DIMGREY);
        Label assignee = new Label(bugReport.getAssignee());
        assigneeBox.getChildren().addAll(assigneeLbl, assignee);

        Label triagerLbl = new Label("Triage Owner:");
        triagerLbl.setTextFill(Color.DIMGREY);
        Label triager = new Label(bugReport.getTriager());
        triagerBox.getChildren().addAll(triagerLbl, triager);

        Label reporterLbl = new Label("Reporter:");
        reporterLbl.setTextFill(Color.DIMGREY);
        Label reporter = new Label(bugReport.getReporter());
        reporterBox.getChildren().addAll(reporterLbl, reporter);

        hb4.getChildren().addAll(assigneeBox, triagerBox);
        peopleSection.setSpacing(10);
        peopleSection.getChildren().addAll(people, hb4, reporterBox);

    }

    /* Display Bug Details */
    public void displayDetails(BugReport bugReport, User user) {
        /* Fields */
        HBox bugStatusBox = new HBox(2);
        HBox descriptionBox = new HBox(2);
        bugStatusBox.setSpacing(10);
        descriptionBox.setSpacing(8);

        Label detail = new Label("Details"); // details section
        detail.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        Label bugStatusLbl = new Label("Bug Status:");
        bugStatusLbl.setTextFill(Color.DIMGREY);

        Label bugStatus = new Label(bugReport.getStatus());
        bugStatusBox.getChildren().addAll(bugStatusLbl, bugStatus);

        Label descriptionLbl = new Label("Description:");
        descriptionLbl.setTextFill(Color.DIMGREY);
        Label description = new Label(bugReport.getDescription());
        descriptionBox.getChildren().addAll(descriptionLbl, description);
        detailSection.setSpacing(10);
        detailSection.getChildren().addAll(detail, bugStatusBox, descriptionBox);
    }

    /* Display UI Navigation */
    public void displayNavigation(User user) {
        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout");

        /* ActionEvents */
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashboardControl.displayDashboard(user));
        link[2].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.BOTTOM_CENTER);
    }

    /* Display Attachment Section */
    public void displayAttachment(User user) {
        Label attachment = new Label("Attachments");
        attachment.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        Button attachFile = new Button("Add New File");
        attachmentSection.setSpacing(10);
        attachmentSection.getChildren().addAll(attachment, attachFile);
    }

    /* Display Bug Info */
    public void displayBugInfo(BugReport bugReport) {

        //VBox to hold the open date, close date, bug id and bug title in one section
        HBox infoRow1 = new HBox();  //hold the id hbox and title hbox together       
        HBox idBox = new HBox();//hold the id box and the text field together
        HBox titleBox = new HBox();//hold the title box and the text field together
        infoRow1.setSpacing(400);
        idBox.setSpacing(10);
        idBox.setAlignment(Pos.CENTER);
        titleBox.setSpacing(10);

        /* Bug Info */
        Label idLbl = new Label("Bug ID:");
        Label id = new Label(bugReport.getBugId());
        idBox.getChildren().addAll(idLbl, id);
        HBox dateBox = new HBox();

        Label openDateLbl = new Label("Opened " + bugInfoControl.getDuration(bugReport.getDateReported()) + " day(s) ago");
        if (bugReport.getDateClosed() != null) {
            Label closeDateLbl = new Label("Closed " + bugInfoControl.getDuration(bugReport.getDateClosed())+ " day(s) ago");
            dateBox.getChildren().addAll(openDateLbl, closeDateLbl);
        } else {
            dateBox.getChildren().addAll(openDateLbl);
        }
        infoRow1.getChildren().addAll(idBox, dateBox);
        Label bugTitleLbl = new Label("Bug Title:");
        Label bugTitle = new Label(bugReport.getTitle().getText());
        titleBox.getChildren().addAll(bugTitleLbl, bugTitle);

        bugInfoSection.setSpacing(10);
        bugInfoSection.getChildren().addAll(infoRow1, titleBox);
    }

    /* Edit button */
    public void editButton(BugReport bugReport, User user) {
        editBtnBox.setSpacing(100);
        Button editBtn = new Button("Edit Bug");  // should disable for reporter
        editBtn.setOnAction(e -> bugEditControl.displayEditView(bugReport, user));
        editBtnBox.getChildren().add(editBtn);
    }

    /* Comments Section */
    public void displayComments(BugReport bugReport, User user) {
        Label comments = new Label("Comments"); // comment section header
        comments.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));

        TextField newComment = new TextField();
        newComment.setEditable(false);
        newComment.setDisable(true);

        /* Cancel and Comment */
        HBox commentBtnBox = new HBox();
        Button cancelBtn = new Button();
        Button commentBtn = new Button();
        commentBtnBox.getChildren().addAll(cancelBtn, commentBtn);

        /* Comment TextField (similar to youtube comments) */
        TextField commentField = new TextField();
        commentField.setOnAction(e -> {
            cancelBtn.setVisible(true);
            commentBtn.setVisible(true);
        });

        TextArea displayComments = new TextArea();
        displayComments.setEditable(false);
        displayComments.setDisable(true);
        displayComments.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));
        displayComments.setPrefHeight(300);
        newComment.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent ke) {
                if (ke.getCode().equals(KeyCode.ENTER)) {
//                    bugInfoControl.storeNewComment(newComment.getText());
//                    displayComments.appendText(newComment.getText());
//                    displayComments.appendText("\n");
//                    newComment.setText("");
                }
            }
        });

//        if (!bugReport.getComments().isEmpty())
//            displayComments.setText(bugInfoControl.displayComments(bugReport.getComments()));           
//        else
//            displayComments.setText("");
        commentSection.getChildren().addAll(commentBtnBox);

    }

    public void basicDisplay(BugReport bugReport, User user) {
        gp = Main.mainGrid();

        titleLbl = new Label("Bug Information");
        titleLbl.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));

        displayBugInfo(bugReport);
        displayNavigation(user);
        displayCategory(bugReport);
        displayPeople(bugReport);
        displayDetails(bugReport, user);
        displayAttachment(user);

        gp.setAlignment(Pos.TOP_CENTER);
        gp.add(titleLbl, 0, 0);
        /* Custom Edit Button Inclusion */
        gp.add(linkBox, 2, 0);
        gp.add(bugInfoSection, 0, 2);
        gp.add(categorySection, 0, 3);
        gp.add(peopleSection, 0, 4);
        gp.add(detailSection, 0, 5);
        gp.add(attachmentSection, 0, 6);
        gp.add(commentSection, 0, 7);

        scrollInfoView = new ScrollPane();
        scrollInfoView.setFitToWidth(true);
        scrollInfoView.setFitToHeight(true);
        scrollInfoView.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollInfoView.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollInfoView.setContent(gp);
    }

    public ScrollPane ReporterBugInfo(BugReport bugReport, User user) {

        return scrollInfoView;
    }


    /* BugInfo Layout with Edit Function */
    public ScrollPane BugInfo(BugReport bugReport, User user)  {
        editButton(bugReport, user);
        basicDisplay(bugReport, user);
        gp.add(editBtnBox, 0, 1);

        //used when searching for bug reports
        return scrollInfoView;
    }

}
