package boundaries;

import entities.User;
import entities.BugReport;
import entities.Comment;
import main.Main;
import controllers.*;
import entities.Attachment;
import enums.Role;
import java.io.File;
import java.text.ParseException;
import java.util.ArrayList;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import static javafx.scene.layout.Region.USE_PREF_SIZE;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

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
    StatisticsController statsControl = new StatisticsController();
    /* Header */
    private HBox topBox;
    /* Edit button */
    private HBox editBtnBox = new HBox(2);

    /* Bug Info */
    private VBox bugInfoSection = new VBox();

    /* Navigation */
    private Hyperlink link[];
    private HBox linkBox = new HBox(4); // contain navi links

    /* Category */
    private VBox categorySection = new VBox();
    private HBox leftCategoryBox = new HBox();
    private HBox rightCategoryBox = new HBox();

    /* People */
    private VBox peopleSection = new VBox();
    private HBox hb4 = new HBox(2);
    private HBox leftPeopleBox = new HBox();
    private HBox rightPeoplBox = new HBox();

    /* Details */
    private VBox detailSection = new VBox();

    /* Attachment */
    private Label attachment;
    private VBox attachmentSection = new VBox();
    private VBox attachmentDisplay = new VBox();

    /* Comments */
    private VBox commentSection = new VBox();
    private VBox commentDisplay = new VBox(); // contain all comments

    /* Display Category Section */
    private void displayCategory(BugReport bugReport) {
        /* Fields */
        VBox leftLabelBox = new VBox();
        VBox leftInfoBox = new VBox();

        VBox rightLabelBox = new VBox();
        VBox rightInfoBox = new VBox();

        HBox categoryContent = new HBox();
        leftCategoryBox.setSpacing(15);
        rightCategoryBox.setSpacing(15);

        /* Left Content */
        Label category = new Label("Category"); //Section label
        category.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        Label productLbl = new Label("Product:");
        productLbl.setTextFill(Color.DIMGREY);
        Label product = new Label(bugReport.getProduct());

        Label priorityLbl = new Label("Priority:");
        priorityLbl.setTextFill(Color.DIMGREY);
        Label priority = new Label(bugReport.getPriority());

        leftLabelBox.getChildren().addAll(productLbl, priorityLbl);
        leftLabelBox.setAlignment(Pos.CENTER_RIGHT);
        leftLabelBox.setSpacing(10);
        leftInfoBox.getChildren().addAll(product, priority);
        leftInfoBox.setSpacing(10);

        leftCategoryBox.getChildren().addAll(leftLabelBox, leftInfoBox);
        leftCategoryBox.setAlignment(Pos.CENTER_LEFT);

        /* Right Content */
        Label typeLbl = new Label("Type:");
        typeLbl.setTextFill(Color.DIMGREY);
        Label type = new Label(bugReport.getType());

        rightLabelBox.getChildren().add(typeLbl);
        rightLabelBox.setSpacing(10);
        rightInfoBox.getChildren().add(type);
        rightInfoBox.setSpacing(10);

        rightCategoryBox.getChildren().addAll(rightLabelBox, rightInfoBox);
        rightCategoryBox.setMinWidth(USE_PREF_SIZE);
        rightCategoryBox.setAlignment(Pos.CENTER_LEFT);
        categoryContent.getChildren().addAll(leftCategoryBox, rightCategoryBox);
        categoryContent.setSpacing(150);
        HBox.setHgrow(leftCategoryBox, Priority.ALWAYS);
        HBox.setHgrow(rightCategoryBox, Priority.ALWAYS);

        categorySection.setSpacing(10);
        categorySection.setMinWidth(USE_PREF_SIZE);
        categorySection.getChildren().addAll(category, categoryContent);
    }

    /* Display People Section */
    private void displayPeople(BugReport bugReport) {
        /* Fields */
        HBox assigneeBox = new HBox(2);
        HBox triagerBox = new HBox(2);
        HBox reporterBox = new HBox(2);

        hb4.setSpacing(300);
        assigneeBox.setSpacing(10);
        assigneeBox.setAlignment(Pos.CENTER);
        triagerBox.setSpacing(10);
        triagerBox.setAlignment(Pos.CENTER_RIGHT);
        reporterBox.setSpacing(10);

        Label people = new Label("People");  // people section
        people.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        Label assigneeLbl = new Label("Assignee:");
        assigneeLbl.setTextFill(Color.DIMGREY);
        Label assignee = new Label(bugReport.getAssignee());
        assigneeBox.getChildren().addAll(assigneeLbl, assignee);

        Label reporterLbl = new Label("Reporter:");
        reporterLbl.setTextFill(Color.DIMGREY);
        Label reporter = new Label(bugReport.getReporter());
        reporterBox.getChildren().addAll(reporterLbl, reporter);

        /* Right Content */
        Label triagerLbl = new Label("Triage Owner:");
        triagerLbl.setTextFill(Color.DIMGREY);
        Label triager = new Label(bugReport.getTriager());
        triagerBox.getChildren().addAll(triagerLbl, triager);

        hb4.getChildren().addAll(assigneeBox, triagerBox);
        peopleSection.setSpacing(10);
        peopleSection.setMinWidth(USE_PREF_SIZE);
        peopleSection.getChildren().addAll(people, hb4, reporterBox);

    }

    /* Display Bug Details */
    private void displayDetails(BugReport bugReport, User user) {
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
        detailSection.setMinWidth(USE_PREF_SIZE);
        detailSection.getChildren().addAll(detail, bugStatusBox, descriptionBox);
    }

    /* Display Triager's UI Navigation */
    private void displayNormalNavi(User user) {
        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout");

        /* ActionEvents */
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashboardControl.displayDashboard(user));
        link[2].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setMinWidth(USE_PREF_SIZE);
        linkBox.setAlignment(Pos.BOTTOM_CENTER);

        /* Header */
        topBox = new HBox();
        titleLbl = new Label("Bug Information");
        titleLbl.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        titleLbl.setMinWidth(USE_PREF_SIZE);

        topBox.setSpacing(400);
        topBox.getChildren().addAll(titleLbl, linkBox);
    }

    /* Display Triager's UI Navigation */
    private void displayTriagerNavi(User user) {
        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout");

        /* ActionEvents */
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashboardControl.displayDashboard(user));
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setMinWidth(USE_PREF_SIZE);
        linkBox.setAlignment(Pos.BOTTOM_CENTER);

        /* Header */
        topBox = new HBox();
        titleLbl = new Label("Bug Information");
        titleLbl.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        titleLbl.setMinWidth(USE_PREF_SIZE);

        topBox.setSpacing(400);
        topBox.getChildren().addAll(titleLbl, linkBox);
    }

    private void displayAttachmentTitle() {
        attachment = new Label("Solution");
        attachment.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        attachmentSection.getChildren().addAll(attachment);
        attachmentSection.setSpacing(10);
        attachmentSection.setMinWidth(USE_PREF_SIZE); // prevent ellipsis

    }

    private void displayAttachmentBtn(BugReport bugReport, User user) {
        HBox attachBox = new HBox();
        Button attachBtn = new Button("Upload Solution");

        Label fileName = new Label();
        HBox fileBox = new HBox();
        /* Open up the file explorer */
        attachBtn.setOnAction(e -> {
            fileName.setText("");  // clear the text
            FileChooser fileUpload = new FileChooser();
            fileUpload.setTitle("Upload Attachment"); // title of the file explorer
            fileUpload.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Text Files", "*.txt"),
                    new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.png")
            );
            File file = fileUpload.showOpenDialog(new Stage());
            // Check if there is file choosen from the file explorer
            try {
                fileName.setText(file.getName() + " successfully uploaded");
                Attachment txtFile = new Attachment(file.getName(), user.getUsername(), Integer.parseInt(bugReport.getBugId()));
                bugInfoControl.uploadFile(txtFile);
                loadAttachment(txtFile);
            } catch (NullPointerException ex) {
                fileName.setText("No File Selected");
            }
//            /* Less than 60 kb file size */
//           if ((double) file.length() / 1024 < 60){
//               
//           }

        });
        fileBox.getChildren().addAll(fileName);
        fileBox.setAlignment(Pos.CENTER);
        attachBox.getChildren().addAll(attachBtn, fileBox);
        attachBox.setSpacing(10);
        attachmentSection.getChildren().addAll(attachBox);

    }

    /* Display Attachment Section (For all Users) */
    private void displayAttachmentList(BugReport bugReport) {

        // Display All the Attachments
        ArrayList<Attachment> attachList = bugInfoControl.getAttachmentList(bugReport);
        /* Display the attachment related to the bug report */
        if (!attachList.isEmpty()) { // check if the list is empty
            for (Attachment a : attachList) {
                String username = a.getUsername();
                Label theFileName = new Label(a.getFileName());
                theFileName.setId("fileName");
                Label userLabel = new Label(" by " + username);
                userLabel.setId("userLabel");
                // Attachment file name

                // Add all to the each comment box
                HBox oneAttachment = new HBox();
                oneAttachment.getChildren().addAll(theFileName, userLabel);
                oneAttachment.setId("oneAttachment");
                attachmentDisplay.getChildren().addAll(oneAttachment);
                attachmentDisplay.setSpacing(2);
            }
        }

        attachmentSection.getChildren().addAll(attachmentDisplay);
    }
    // Load attachment after each upload

    private void loadAttachment(Attachment a) {
        String username = a.getUsername();
        Label theFileName = new Label(a.getFileName());
        theFileName.setId("fileName");
        Label userLabel = new Label(" by " + username);
        userLabel.setId("userLabel");
        // Attachment file name

        // Add all to the each comment box
        HBox oneAttachment = new HBox();
        oneAttachment.getChildren().addAll(theFileName, userLabel);
        oneAttachment.setId("oneAttachment");
        attachmentDisplay.getChildren().addAll(oneAttachment);

    }

    private void displayDeveloperAttachment(BugReport bugReport, User user) {
        displayAttachmentTitle();
        displayAttachmentBtn(bugReport, user);
        displayAttachmentList(bugReport);
    }

    private void displayNormalAttachment(BugReport bugReport, User user) {
        displayAttachmentTitle();
        displayAttachmentList(bugReport);
    }

    /* Display Bug Info */
    private void displayBugInfo(BugReport bugReport) {

        //VBox to hold the open date, close date, bug id and bug title in one section
        HBox infoRow1 = new HBox();  //hold the id hbox and title hbox together       
        HBox idBox = new HBox();//hold the id box and the text field together
        HBox titleBox = new HBox();//hold the title box and the text field together
        infoRow1.setSpacing(350);
        idBox.setSpacing(10);
        idBox.setAlignment(Pos.CENTER);
        titleBox.setSpacing(10);

        /* Bug Info */
        Label idLbl = new Label("Bug ID:");
        Label id = new Label(bugReport.getBugId());
        idBox.getChildren().addAll(idLbl, id);
        HBox dateBox = new HBox();

        Label openDateLbl = new Label("Opened " + bugInfoControl.getDuration(bugReport.getDateReported()));
        if (bugReport.getDateClosed() != null && !"".equals(bugReport.getDateClosed())) {
            Label closeDateLbl = new Label("Closed " + bugInfoControl.getDuration(bugReport.getDateClosed()));
            dateBox.getChildren().addAll(openDateLbl, closeDateLbl);
        } else {
            dateBox.getChildren().addAll(openDateLbl);
        }
        dateBox.setSpacing(15);
        infoRow1.getChildren().addAll(idBox, dateBox);
        Label bugTitleLbl = new Label("Bug Title:");
        Label bugTitle = new Label(bugReport.getTitle().getText());
        titleBox.getChildren().addAll(bugTitleLbl, bugTitle);

        bugInfoSection.setSpacing(10);
        bugInfoSection.setMinWidth(USE_PREF_SIZE);
        bugInfoSection.getChildren().addAll(infoRow1, titleBox);
    }

    /* Edit button */
    private void editButton(BugReport bugReport, User user) {
        editBtnBox.setSpacing(100);
        editBtnBox.setMinWidth(USE_PREF_SIZE);
        Button editBtn = new Button("Edit Bug");  // should disable for reporter
        editBtn.setOnAction(e -> bugEditControl.displayEditView(bugReport, user));
        editBtnBox.getChildren().add(editBtn);
    }

    /* Comments Section */
    private void displayComments(BugReport bugReport, User user) {
        String uName = user.getUsername();
        int bugId = Integer.parseInt(bugReport.getBugId());
        Label comments = new Label("Comments"); // comment section header
        comments.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));

        /* Cancel and Comment */
        HBox commentBtnBox = new HBox();
        Button cancelBtn = new Button("Cancel");
        Button commentBtn = new Button("Comment");
        cancelBtn.setVisible(false);
        commentBtn.setVisible(false);
        commentBtn.setDisable(true);
        commentBtnBox.getChildren().addAll(cancelBtn, commentBtn);
        commentBtnBox.setAlignment(Pos.CENTER_RIGHT);
        commentBtnBox.setSpacing(15);

        /* Comment TextField (similar to youtube comments) */
        TextField newComment = new TextField();
        newComment.setId("commentId"); // for styling in MainCSS.css (call this Id)
        newComment.setPromptText("Add Comment....");
        newComment.focusedProperty().addListener((ObservableValue<? extends Boolean> ov, Boolean oldBool, Boolean newBool) -> {
            if (newBool) { // On focused
                System.out.println("Comment textfield on focused");
                cancelBtn.setVisible(true);
                commentBtn.setVisible(true);
            } else {
                System.out.println("Comment textfield out of focused");
            }
        });

        // Comment Text Field Value Listener
        newComment.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newComment.getText().trim().isEmpty()) { // empty or only contain spaces
                commentBtn.setDisable(false);
            } else {
                commentBtn.setDisable(true);

            }
        });
        /* Button Action Register */
        cancelBtn.setOnAction(e -> {
            newComment.clear();
            cancelBtn.setVisible(false);
            commentBtn.setVisible(false);
            commentBtn.setDisable(true);
            comments.requestFocus(); // Make sure it does not jump to the top
        });
        commentBtn.setOnAction(e -> {
            String remarks = newComment.getText();
            newComment.clear();
            /* Call controller to add the comment */
            Comment currentComment = new Comment(uName,
                    bugId, remarks);
            boolean added = bugInfoControl.addComments(currentComment);
            cancelBtn.setVisible(false);
            commentBtn.setVisible(false);
            commentBtn.setDisable(true);
            comments.requestFocus(); // Make sure it does not jump to the top
            if (added) {
                loadComment(currentComment);
            }

        });

        ArrayList<Comment> commentList = bugInfoControl.getComments(bugReport);
        /* Display the comment related to the bug report */
        if (commentList.size() > 0) { // check if the list is empty
            for (Comment c : commentList) {
                String cName = c.getUsername();
                // Username
                HBox userBox = new HBox();
                userBox.setId("userCommentBox");
                Label commentUser = new Label(cName);
                commentUser.setId("userCommentLabel");

                // User Role
                Label commentRole = new Label(bugInfoControl.getUserRole(cName).name());
                commentRole.setId("commentRole");
                userBox.getChildren().addAll(commentUser, commentRole);
                userBox.setSpacing(10);

                // Comment remarks
                HBox remarksBox = new HBox();
                remarksBox.setId("remarksBox");
                Label commentRemarks = new Label(c.getRemarks());
                remarksBox.getChildren().addAll(commentRemarks);

                // Add all to the each comment box
                VBox oneComment = new VBox(userBox, remarksBox);
                oneComment.setId("eachComment");
                commentDisplay.getChildren().addAll(oneComment);
                commentDisplay.setSpacing(10);
            }
        }
        commentSection.setMinWidth(USE_PREF_SIZE);
        commentSection.setSpacing(10);
        commentSection.getChildren().addAll(comments, newComment, commentBtnBox, commentDisplay);

    }

    /* Call after every successful comment added */
    private void loadComment(Comment com) {
        String cName = com.getUsername();
        HBox userBox = new HBox();
        userBox.setId("userCommentBox");
        Label commentUser = new Label(cName);
        commentUser.setId("userCommentLabel");
        Label commentRole = new Label(bugInfoControl.getUserRole(cName).name());
        commentRole.setId("commentRole");
        userBox.getChildren().addAll(commentUser, commentRole);
        userBox.setSpacing(10);

        HBox remarksBox = new HBox();
        remarksBox.setId("remarksBox");
        Label commentRemarks = new Label(com.getRemarks());
        remarksBox.getChildren().addAll(commentRemarks);
        VBox oneComment = new VBox(userBox, remarksBox);
        oneComment.setId("eachComment");
        commentDisplay.getChildren().addAll(oneComment);
    }

    private void basicDisplay(BugReport bugReport, User user) {
        gp = Main.mainGrid();

        displayBugInfo(bugReport);
//        displayTitleNavigation(user); // Scene title and navigation
        displayCategory(bugReport);
        displayPeople(bugReport);   // assignee, reporter, triager
        displayDetails(bugReport, user);
        displayComments(bugReport, user);

//        gp.setGridLinesVisible(true);
        gp.setAlignment(Pos.TOP_CENTER);
        gp.add(topBox, 0, 0);
        /* Custom Edit Button Inclusion */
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

    // --------------------- Public Methods ------------------
    /* Reporter */
    public ScrollPane ReporterBugInfo(BugReport bugReport, User user) {
        displayNormalNavi(user);
        displayNormalAttachment(bugReport, user);
        basicDisplay(bugReport, user);
        return scrollInfoView;
    }

    /* Triager */
    public ScrollPane TriagerBugInfo(BugReport bugReport, User user) {
        displayTriagerNavi(user);
        editButton(bugReport, user);
        displayNormalAttachment(bugReport, user);
        basicDisplay(bugReport, user);

        gp.add(editBtnBox, 0, 1);
        return scrollInfoView;
    }

    /* Developer */
    public ScrollPane DeveloperBugInfo(BugReport bugReport, User user) {
        displayNormalNavi(user);
        editButton(bugReport, user);
        displayDeveloperAttachment(bugReport, user);
        basicDisplay(bugReport, user);
        gp.add(editBtnBox, 0, 1);
        return scrollInfoView;
    }

    /*  Reviewer */
    public ScrollPane ReviewerBugInfo(BugReport bugReport, User user) {
        displayNormalNavi(user);
        editButton(bugReport, user);
        displayNormalAttachment(bugReport, user);
        basicDisplay(bugReport, user);
        gp.add(editBtnBox, 0, 1);

        //used when searching for bug reports
        return scrollInfoView;
    }
}
