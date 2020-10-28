package view;

import boundary.Main;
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


// Home Page UI
public class HomeView{
    private Hyperlink link[];
    private ImageView grpLogo;
    private Button documentationBtn, advancedSearchBtn, submitNewBugBtn, searchBtn;
    private Label document, advsearch, submitBug;
    private TextField searchBar;
    private Image documentationIcon, advSearchIcon, submitIcon, searchIcon;
    private ImageView documentation, advancedSearch, submitNewBug, search;
    GridPane gp;

    //return Home Layout
    public GridPane Home()
    {
        gp = Main.mainGrid(); // create default grid

        // Icon and Logo
        String ic = "/icons/MilkyMoon.jpg";
        grpLogo = new ImageView(new Image(ic,
                100,100,false,false)); // place image in image view        

        HBox hb = new HBox(4);

        link = new Hyperlink[2];
        link[0]= new Hyperlink("Dashboard");
        link[1] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e-> Main.displayDashboard());
	link[1].setOnAction(e-> LoginView.LogOut());

        hb.getChildren().addAll(link);	
	
	//create icons for documentation, advanced search and submit new bug
	documentationIcon = new Image("/icons/Documentation.jpg");
	documentation = new ImageView(documentationIcon);
	documentation.setFitHeight(80);
	documentation.setPreserveRatio(true);
	documentationBtn = new Button();
	documentationBtn.setGraphic(documentation);
	document = new Label ("Documentation");
	document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
	
	EventHandler<ActionEvent> documentationEventHandler = new EventHandler<ActionEvent>() 
	{
	    @Override
	    public void handle(ActionEvent e)
	    {
		Main.displayDocumentation();
	    }
	};
	documentationBtn.addEventFilter(ActionEvent.ACTION, documentationEventHandler);
	
	advSearchIcon = new Image("/icons/AdvancedSearch.jpg");
	advancedSearch = new ImageView (advSearchIcon);
	advancedSearch.setFitHeight(80);
	advancedSearch.setPreserveRatio(true);
	advancedSearchBtn = new Button ();
	advancedSearchBtn.setGraphic(advancedSearch);
	advsearch = new Label("Advanced Search");
	advsearch.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
	
	EventHandler<ActionEvent> advSearchEventHandler = new EventHandler<ActionEvent>() 
	{
	    @Override
	    public void handle(ActionEvent e)
	    {
		Main.displayAdvSearch();
	    }
	};	
	advancedSearchBtn.addEventFilter(ActionEvent.ACTION, advSearchEventHandler);
	
	submitIcon = new Image ("/icons/Submit.jpg");
	submitNewBug = new ImageView (submitIcon);
	submitNewBug.setFitHeight(80);
	submitNewBug.setPreserveRatio(true);
	submitNewBugBtn = new Button ();
	submitNewBugBtn.setGraphic(submitNewBug);
	submitBug = new Label ("Submit New Bug");
	submitBug.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));
	
	EventHandler<ActionEvent> submitNewBugEventHandler = new EventHandler<ActionEvent>() 
	{
	    @Override
	    public void handle(ActionEvent e)
	    {
		Main.displayBugReportPage1();
	    }
	};
	
	submitNewBugBtn.addEventFilter(ActionEvent.ACTION, submitNewBugEventHandler);
	
	searchIcon = new Image("/icons/Search.jpg");
	search = new ImageView(searchIcon);
	search.setFitHeight(30);
	search.setPreserveRatio(true);
	searchBtn = new Button();
	searchBtn.setGraphic(search);
	searchBar = new TextField();
	searchBar.setPromptText("Search");	
	
	EventHandler<ActionEvent> searchBarEventHandler = new EventHandler<ActionEvent>() 
	{
	    @Override
	    public void handle(ActionEvent e)
	    {
		
	    }
	};	
	
	//add
        gp.add(grpLogo,0,0); // grp icon at top left hand corner
	gp.add(hb,4,0);
	gp.add(documentationBtn, 2, 2);
	gp.add(advancedSearchBtn, 3, 2);
	gp.add(submitNewBugBtn, 4, 2);
	gp.add(document, 2, 3);
	gp.add(advsearch, 3, 3);
	gp.add(submitBug, 4, 3);
	gp.add(searchBar, 2, 4, 2, 1);
	gp.add(searchBtn, 4, 4);
        
	return gp;
    }
}