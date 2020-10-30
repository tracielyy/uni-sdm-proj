package views;

import main.Main;
import controllers.LoginController;
import controllers.HomeController;
import controllers.DashboardController;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class BugInfoView {
    GridPane gp;
    private Label titleLbl; 
    private Hyperlink link[];
    
    public GridPane BugInfo()
    {
        gp = Main.mainGrid();
        LoginController loginControl = new LoginController();
        HomeController homeControl = new HomeController();
        DashboardController dashboardControl = new DashboardController();
        HBox hb = new HBox(4);
	
        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
	link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome());
	link[1].setOnAction(e -> dashboardControl.displayDashboard());
	link[2].setOnAction(e-> loginControl.LogOut());

        hb.getChildren().addAll(link);
        
        //HBox for the buttons to be on the same level
        HBox hb1 = new HBox(2);
        hb1.setSpacing(100);
        
        titleLbl = new Label("Bug Information");
        titleLbl.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));           
        
        Button editBtn = new Button("Edit Bug");        
        
        Button comment = new Button("Add Comment");
        hb1.getChildren().addAll(editBtn, comment);
        
        //VBox to hold the open date, close date, bug id and bug title in one section
        VBox vb1 = new VBox();
        HBox hb2 = new HBox (3);  //hold the id hbox and title hbox together       
        HBox idBox = new HBox (2);//hold the id box and the text field together
        HBox titleBox = new HBox(2);//hold the title box and the text field together
        
        hb2.setSpacing(100);
        idBox.setSpacing(40);
        idBox.setAlignment(Pos.CENTER);
        titleBox.setSpacing(10);
        
        Label openDateLbl = new Label ("Opened " +  " day(s) ago");
        Label closeDateLbl = new Label ("Closed " + " day(s) ago");
        
        Label idLbl = new Label ("Bug ID:");
        TextField id = new TextField();
        id.setEditable(false);//the id should be taken from the database
        idBox.getChildren().addAll(idLbl, id);
        hb2.getChildren().addAll(openDateLbl, closeDateLbl, idBox);
        
        Label bugTitleLbl = new Label("Bug Title:");
        TextField bugTitle = new TextField();
        bugTitle.setEditable(false);
        titleBox.getChildren().addAll(bugTitleLbl, bugTitle);
        
        vb1.getChildren().addAll (hb2, titleBox);
        
        VBox vb2 = new VBox();
        HBox hb3 = new HBox(2);        
        HBox productBox = new HBox(2);        
        HBox typeBox = new HBox(2);        
        HBox priorityBox = new HBox(2);
        
        hb3.setSpacing(200);
        productBox.setSpacing(8);
        productBox.setAlignment(Pos.CENTER);
        typeBox.setSpacing(50);
        typeBox.setAlignment(Pos.CENTER);
        priorityBox.setSpacing(10);
        
        Label category = new Label("Category");
        category.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        
        Label productLbl = new Label ("Product:");        
        TextField product = new TextField();
        product.setEditable(false);
        productBox.getChildren().addAll(productLbl, product);
        
        Label typeLbl = new Label ("Type:");
        TextField type = new TextField();
        type.setEditable(false);
        typeBox.getChildren().addAll(typeLbl, type);
        
        Label priorityLbl = new Label ("Priority:");
        TextField priority = new TextField ();
        priority.setEditable(false);
        priorityBox.getChildren().addAll(priorityLbl, priority);
        
        hb3.getChildren().addAll (productBox, typeBox);        
        vb2.getChildren().addAll(category, hb3, priorityBox);
        
        VBox vb3 = new VBox();
        HBox hb4 = new HBox(2);
       
        HBox assigneeBox = new HBox(2);        
        HBox triagerBox = new HBox(2);        
        HBox reporterBox = new HBox(2);
        
        hb4.setSpacing(200);
        assigneeBox.setSpacing(10);
        assigneeBox.setAlignment(Pos.CENTER);
        triagerBox.setSpacing(10);
        triagerBox.setAlignment(Pos.CENTER);
        reporterBox.setSpacing(10);
        
        Label people = new Label("People");        
        people.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        
        Label assigneeLbl = new Label ("Assignee:");
        TextField assignee = new TextField();
        assignee.setEditable(false);
        assigneeBox.getChildren().addAll(assigneeLbl, assignee);
        
        Label triagerLbl = new Label ("Triage Owner:");
        TextField triager = new TextField();
        triager.setEditable(false);
        triagerBox.getChildren().addAll(triagerLbl, triager);
        
        Label reporterLbl = new Label ("Reporter:");
        TextField reporter = new TextField();
        reporter.setEditable(false);
        reporterBox.getChildren().addAll(reporterLbl, reporter);
        
        hb4.getChildren().addAll (assigneeBox, triagerBox);
        vb3.getChildren().addAll(people, hb4, reporterBox);        
        
        VBox vb4 = new VBox();
        HBox bugStatusBox = new HBox(2);       
        HBox descriptionBox = new HBox(2);
        
        bugStatusBox.setSpacing(10);
        descriptionBox.setSpacing(8);
        
        Label detail = new Label("Details");
        detail.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        
        Label bugStatusLbl = new Label ("Bug Status:");
        TextField bugStatus = new TextField();
        bugStatus.setEditable(false);
        bugStatusBox.getChildren().addAll(bugStatusLbl, bugStatus);
        
        Label descriptionLbl = new Label ("Description:");
        TextField description = new TextField();
        description.setEditable(false);
        descriptionBox.getChildren().addAll(descriptionLbl, description);
        vb4.getChildren().addAll(detail, bugStatusBox, descriptionBox);
        
        VBox vb5 = new VBox();
        Label attachment = new Label("Attachments");
        attachment.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));
        Button attachFile = new Button ("Add New File");
        vb5.getChildren().addAll(attachment, attachFile);        
        
        gp.add(titleLbl, 0, 0);
        gp.add(hb1 ,0, 1);
        gp.add(hb, 2, 0);
        gp.add(vb1,0, 2);
        gp.add(vb2, 0, 3);
        gp.add(vb3, 0, 4);
        gp.add(vb4, 0, 5);
        gp.add(vb5, 0, 6);
	//used when searching for bug reports
        return gp;
    }
}
