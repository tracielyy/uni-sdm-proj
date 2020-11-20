/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package boundaries;

import controllers.*;
import enums.BugStatus;
import enums.Role;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import static javafx.scene.layout.Region.USE_PREF_SIZE;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.util.Callback;
import main.Main;
import entities.BugReport;
import entities.User;

/**
 *
 * @author yanyi
 */
public class BugEditView
{

    private GridPane grid = Main.mainGrid();
    private ScrollPane scrollEditView = new ScrollPane();

    /* BugReport Objects */
    BugReport currentEditReport;
    /* Controller Objects */
    LoginController loginControl = new LoginController();
    HomeController homeControl = new HomeController();
    DashboardController dashboardControl = new DashboardController();
    BugInfoController bugInfoControl = new BugInfoController();
    BugEditController bugEditControl = new BugEditController();
    StatisticsController statsControl = new StatisticsController();
    /* Header */
    HBox headerBox = new HBox();

    /* Cancel and Save Button */
    HBox cancelSaveBtnBox = new HBox();
    Button cancelBtn;
    Button saveBtn;
    Button deleteBtn;
    /* Bug Info */
    VBox bugInfoSection = new VBox();

    /* Navigation */
    private Hyperlink link[];
    HBox linkBox = new HBox(4); // contain navi links
    HBox naviBox = new HBox(2);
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

    //  Delete Button
    private void deleteBtn(BugReport bugReport, User user)
    {
        deleteBtn = new Button("Delete");
        deleteBtn.setMinWidth(60);
        deleteBtn.setOnAction(e ->
        {
            //delete function
            if (bugEditControl.deleteBug(bugReport.getBugId()))
            {
                dashboardControl.displayDashboard(user);
                //go back to dashboard after delete
            }
        });
        cancelSaveBtnBox.getChildren().addAll(deleteBtn);
    }

    /* Display Cancel and Save Button */
    private void displayActionButton(BugReport bugReport, User user)
    {
        cancelBtn = new Button("Cancel");
        saveBtn = new Button("Save");
        cancelBtn.setMinWidth(60);
        saveBtn.setMinWidth(60);

        BugReport nonEditReport = bugEditControl.getCurrentReport(Integer.parseInt(bugReport.getBugId()));

        //  Button Action Event
        cancelBtn.setOnAction(e ->
        {
            System.out.println(nonEditReport.getProduct() + nonEditReport.getType() + nonEditReport.getPriority());
            bugInfoControl.displayBugInfo(nonEditReport, user);
        });
        saveBtn.setOnAction(e ->
        {
            System.out.println(bugReport.getProduct() + bugReport.getType() + bugReport.getPriority());
            if (bugReport.getStatus().equals(BugStatus.Closed.name()) && (bugReport.getDateClosed() == null || bugReport.getDateClosed().equals("")))
            {
                bugReport.setDateClosed(bugEditControl.getClosedDate()); // get the closed date
            }
            System.out.println("The closed date: " + bugReport.getDateClosed());
            bugEditControl.saveBugEdit(bugReport, user);
        });

        // Add buttons to container
        cancelSaveBtnBox.getChildren().addAll(cancelBtn, saveBtn);
        cancelSaveBtnBox.setSpacing(100);
        cancelSaveBtnBox.setAlignment(Pos.CENTER_LEFT);
    }

    //  Triager Button
    private void triagerButton(BugReport bugReport, User user)
    {
        /* Save and Cancel Button */
        displayActionButton(bugReport, user);
        deleteBtn(bugReport, user); // Only for Triager to delete duplicates
    }

    // Other Normal Users
    private void normalButton(BugReport bugReport, User user)
    {
        /* Save and Cancel Button */
        displayActionButton(bugReport, user);
    }

    /* Display UI Navigation */
    public void displayTriagerNavi(User user)
    {
        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        // Link to other controller for navigation
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashboardControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());

        // Add the link to the container
        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setMinWidth(USE_PREF_SIZE);

        linkBox.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft
        /* Header Title */
        Label infoTitle = new Label("Edit Bug Information");
        infoTitle.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        headerBox.getChildren().addAll(infoTitle, linkBox);
        headerBox.setSpacing(300);
        headerBox.setMinWidth(USE_PREF_SIZE);
        headerBox.setAlignment(Pos.CENTER);
    }

    //  Normal Navigation Excluding Triager
    public void displayNormalNavi(User user)
    {
        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashboardControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setMinWidth(USE_PREF_SIZE);

        linkBox.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft
        /* Header Title */
        Label infoTitle = new Label("Edit Bug Information");
        infoTitle.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        headerBox.getChildren().addAll(infoTitle, linkBox);
        headerBox.setSpacing(300);
        headerBox.setAlignment(Pos.CENTER);
    }

    /* Display Bug Info */
    public void displayBugInfo(BugReport bugReport)
    {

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

        //  Date Labels
        Label openDateLbl = new Label("Opened " + bugInfoControl.getDuration(bugReport.getDateReported()));
        if (!"".equals(bugReport.getDateClosed()))
        {
            Label closeDateLbl = new Label("Closed " + bugInfoControl.getDuration(bugReport.getDateClosed()));
            dateBox.getChildren().addAll(openDateLbl, closeDateLbl);
        } else
        {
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

    private void editableCategory(BugReport bugReport, User user)
    {
        /* Category Section (The editables)  */
        HBox productBox = new HBox(2);
        HBox typeBox = new HBox(2);
        HBox priorityBox = new HBox(2);
        categoryRow1.setSpacing(200);
        productBox.setSpacing(8);
        productBox.setAlignment(Pos.CENTER);
        typeBox.setSpacing(10);
        typeBox.setAlignment(Pos.CENTER);
        priorityBox.setSpacing(10);

        //  Category
        Label category = new Label("Category"); //Section label
        category.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        // Product
        Label productLbl = new Label("Product:");
        productLbl.setTextFill(Color.DIMGREY);
        ComboBox product = new ComboBox(FXCollections.observableArrayList(bugEditControl.categoryOpt()));
        product.getSelectionModel().select(bugReport.getProduct());
        product.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>()
        {
            @Override
            public void changed(ObservableValue<? extends String> ov, String oldVal, String newVal)
            {
                bugReport.setProduct(newVal);
                System.out.println("Change listener");
                System.out.println(bugReport.toString());
            }
        });
        productBox.getChildren().addAll(productLbl, product);

        // Type
        Label typeLbl = new Label("Type:");
        typeLbl.setTextFill(Color.DIMGREY);
        ComboBox type = new ComboBox(FXCollections.observableArrayList(bugEditControl.classificationOpt()));
        type.getSelectionModel().select(bugReport.getType());
        type.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>()
        {
            @Override
            public void changed(ObservableValue<? extends String> ov, String oldVal, String newVal)
            {
                bugReport.setType(newVal);
            }
        });
        typeBox.getChildren().addAll(typeLbl, type);

        Label priorityLbl = new Label("Priority:");
        priorityLbl.setTextFill(Color.DIMGREY);
        ComboBox priority = new ComboBox(FXCollections.observableArrayList(bugEditControl.priorityOpt()));
        priority.getSelectionModel().select(bugReport.getPriority());

        priority.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>()
        {
            @Override
            public void changed(ObservableValue<? extends String> ov, String oldVal, String newVal)
            {
                bugReport.setPriority(newVal);
            }
        });
        priorityBox.getChildren().addAll(priorityLbl, priority);

        // Add to Container
        categoryRow1.getChildren().addAll(productBox, typeBox);
        categorySection.setSpacing(10);
        categorySection.getChildren().addAll(category, categoryRow1, priorityBox);
    }

    /* Editable People Section */
    private void editablePeople(BugReport bugReport, User user)
    {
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

        ComboBox assignee = new ComboBox(FXCollections.observableArrayList(bugEditControl.getAssigneeList(bugReport)));
        assignee.getSelectionModel().select(bugReport.getAssignee());
        assignee.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>()
        {
            @Override
            public void changed(ObservableValue<? extends String> ov, String oldVal, String newVal)
            {
                bugReport.setAssignee(newVal.split("] ")[1]);
                if ((bugReport.getDeveloper() == null || bugReport.getDeveloper().equals(""))&& (bugEditControl.developerAssigned(bugReport.getAssignee())))
                {
                    bugReport.setDeveloper(newVal.split("] ")[1]);
                }
            }
        });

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
    private void editableDetails(BugReport bugReport, User user)
    {

        /* Fields */
        HBox bugStatusBox = new HBox(2);
        HBox descriptionBox = new HBox(2);
        bugStatusBox.setSpacing(10);
        descriptionBox.setSpacing(8);

        Label detail = new Label("Details"); // details section
        detail.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        Label bugStatusLbl = new Label("Bug Status:");
        bugStatusLbl.setTextFill(Color.DIMGREY);

        ComboBox bugStatus = new ComboBox(FXCollections.observableArrayList(bugEditControl.statusOpt(user)));
        bugStatus.getSelectionModel().select(bugReport.getStatus());
        bugStatus.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>()
        {
            @Override
            public void changed(ObservableValue<? extends String> ov, String oldVal, String newVal)
            {
                bugReport.setStatus(newVal);
            }
        });
        bugStatusBox.getChildren().addAll(bugStatusLbl, bugStatus);

        Label descriptionLbl = new Label("Description:");
        descriptionLbl.setTextFill(Color.DIMGREY);
        Label description = new Label(bugReport.getDescription());
        descriptionBox.getChildren().addAll(descriptionLbl, description);
        detailSection.setSpacing(10);
        detailSection.getChildren().addAll(detail, bugStatusBox, descriptionBox);
    }

    /* Display People Section */
    private void displayPeople(BugReport bugReport, User user)
    {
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

    /* Display Bug Category */
    private void displayCategory(BugReport bugReport)
    {
        /* Category Section (The editables)  */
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
        TextField product = new TextField(bugReport.getProduct());
        product.setEditable(false);
        product.setDisable(true);
        productBox.getChildren().addAll(productLbl, product);

        Label typeLbl = new Label("Type:");
        typeLbl.setTextFill(Color.DIMGREY);
        TextField type = new TextField(bugReport.getType());
        type.setEditable(false);
        type.setDisable(true);
        typeBox.getChildren().addAll(typeLbl, type);

        Label priorityLbl = new Label("Priority:");
        priorityLbl.setTextFill(Color.DIMGREY);
        TextField priority = new TextField(bugReport.getPriority());
        priority.setEditable(false);
        priority.setDisable(true);

        priorityBox.getChildren().addAll(priorityLbl, priority);

        categoryRow1.getChildren().addAll(productBox, typeBox);
        categorySection.setSpacing(10);
        categorySection.getChildren().addAll(category, categoryRow1, priorityBox);
    }


    /* Default View */
    private void basicBugEditView(BugReport bugReport, User user)
    {
        /* Navigation and Header  */
        if (user.getRole() == Role.Triager)
        {
            displayTriagerNavi(user);
        } else
        {
            displayNormalNavi(user);
        }

        /* Bug Info */
        displayBugInfo(bugReport);

        /* Bug Details */
        editableDetails(bugReport, user); // Details Section (Editable) -- bug Status

        /* Add to grid */
//        grid.setGridLinesVisible(true); // debug
        grid.setAlignment(Pos.TOP_CENTER);
        grid.add(headerBox, 0, 0);
        grid.add(cancelSaveBtnBox, 0, 1);
        grid.add(bugInfoSection, 0, 2);
        grid.add(categorySection, 0, 3);
        grid.add(peopleSection, 0, 4);
        grid.add(detailSection, 0, 5);

        /* Add GridPane to ScrollPane */
        scrollEditView.setFitToWidth(true);
        scrollEditView.setFitToHeight(true);
        scrollEditView.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollEditView.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollEditView.setContent(grid);

    }

    /* Reviewer Editable Bug Information UI */
    public ScrollPane ReviewerBugEditView(BugReport bugReport, User user)
    {
        /* --------------- Custom --------------- */
        normalButton(bugReport, user);
        displayCategory(bugReport);
        displayPeople(bugReport, user);
        /* --------------- Basic View --------------- */
        basicBugEditView(bugReport, user);

        return scrollEditView;

    }

    /* Developer Editable Bug Information UI */
    public ScrollPane DeveloperBugEditView(BugReport bugReport, User user)
    {
        /* --------------- Custom --------------- */
        normalButton(bugReport, user);
        displayCategory(bugReport);
        editablePeople(bugReport, user); // People Section (Editable)
        /* --------------- Basic View --------------- */
        basicBugEditView(bugReport, user);

        return scrollEditView;
    }

    /* Triager Editable Bug Information UI */
    public ScrollPane TriagerBugEditView(BugReport bugReport, User user)
    {
        /* --------------- Custom --------------- */
        triagerButton(bugReport, user); // delete button special to triager only
        editableCategory(bugReport, user);  // Category Section (Editable)
        editablePeople(bugReport, user); // People Section (Editable)
        /* --------------- Basic View --------------- */
        basicBugEditView(bugReport, user);

        return scrollEditView;
    }

}
