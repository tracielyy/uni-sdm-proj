package views;

// project library
import controllers.*;
import main.Main;

// java library
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

// Home Page UI
public class HomeView {

    private Hyperlink link[];
    private Image icon;
    private ImageView grpLogo;
    private Button documentationBtn, advancedSearchBtn, submitNewBugBtn, searchBtn;
    private Label document, advsearch, submitBug;
    private TextField searchBar;
    private Image documentationIcon, advSearchIcon, submitIcon, searchIcon;
    private ImageView documentation, advancedSearch, submitNewBug, search;
    GridPane gp;

    

    //return Home Layout
    public ScrollPane ReporterHome() {
        // controller objects
        LoginController loginControl = new LoginController();
        DashboardController dashboardControl = new DashboardController();
        BugReportController bugReportControl = new BugReportController();
        AdvancedSearchController advancedSearchControl = new AdvancedSearchController();
        DocumentationController documentControl = new DocumentationController();

        gp = Main.mainGrid(); // create default grid

        // Icon and Logo
        String ic = "icons/BugAppLogo.PNG";
        icon = new Image(ic); // App Icon
        grpLogo = new ImageView(new Image(ic,
                150, 80, false, false)); // place image in image view        

        HBox hb = new HBox(4);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Dashboard");
        link[1] = new Hyperlink("Logout");

        link[0].setOnAction(e -> {
            dashboardControl.displayDashboard();
        });
        link[1].setOnAction(e -> {
            loginControl.LogOut();
        });

        hb.getChildren().addAll(link);
        hb.setAlignment(Pos.CENTER);
        hb.setPadding(new Insets(0,20,0,0)); // TopRightBottomLeft

        //create icons for documentation, advanced search and submit new bug
        documentationIcon = new Image("icons/Documentation.jpg");
        documentation = new ImageView(documentationIcon);
        documentation.setFitHeight(80);
        documentation.setPreserveRatio(true);
        documentationBtn = new Button();
        documentationBtn.setGraphic(documentation);
        document = new Label("Documentation");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        EventHandler<ActionEvent> documentationEventHandler = (ActionEvent e) -> {
            documentControl.displayDocumentation();
        };
        documentationBtn.addEventFilter(ActionEvent.ACTION, documentationEventHandler);

        advSearchIcon = new Image("icons/AdvancedSearch.jpg");
        advancedSearch = new ImageView(advSearchIcon);
        advancedSearch.setFitHeight(80);
        advancedSearch.setPreserveRatio(true);
        advancedSearchBtn = new Button();
        advancedSearchBtn.setGraphic(advancedSearch);
        advsearch = new Label("Advanced Search");
        advsearch.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call AdvanceSearchView
        EventHandler<ActionEvent> advSearchEventHandler = (ActionEvent e) -> {
            advancedSearchControl.displayAdvancedSearch();
        };
        advancedSearchBtn.addEventFilter(ActionEvent.ACTION, advSearchEventHandler);

        submitIcon = new Image("icons/Submit.jpg");
        submitNewBug = new ImageView(submitIcon);
        submitNewBug.setFitHeight(80);
        submitNewBug.setPreserveRatio(true);
        submitNewBugBtn = new Button();
        submitNewBugBtn.setGraphic(submitNewBug);
        submitBug = new Label("Submit New Bug");
        submitBug.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call Bug Reporting Page 1
        EventHandler<ActionEvent> submitNewBugEventHandler = (ActionEvent e) -> {
            bugReportControl.displayBugReportPage1();
        };

        submitNewBugBtn.addEventFilter(ActionEvent.ACTION, submitNewBugEventHandler);

//        searchIcon = new Image("icons/Search.jpg");
//        search = new ImageView(searchIcon);
//        search.setFitHeight(30);
//        search.setPreserveRatio(true);
//        searchBtn = new Button();
//        searchBtn.setGraphic(search);
        searchBar = new TextField();
        searchBar.setPromptText("Search");
        searchBar.setMinWidth(300);
        searchBar.setMaxWidth(300);

//         call Search View
        EventHandler<ActionEvent> searchBarEventHandler = (ActionEvent e) -> {
        };

        
        
        EventHandler<KeyEvent> enterHandler = (KeyEvent k) -> {
            if (k.getCode().equals(KeyCode.ENTER)) {

            }
        };
        
        HBox naviBox = new HBox(2);
        VBox documentBox = new VBox(2);
        VBox advancedSearchBox = new VBox(2);
        VBox submitBugBox = new VBox(2);
        
        HBox homeBox = new HBox(3);
        HBox searchBox = new HBox();
        naviBox.getChildren().addAll(grpLogo, hb);
        naviBox.setSpacing(500.0);
        naviBox.setAlignment(Pos.CENTER);
        documentBox.getChildren().addAll(documentationBtn, document);
        documentBox.setSpacing(10.0);
        advancedSearchBox.getChildren().addAll(advancedSearchBtn, advsearch);
        advancedSearchBox.setSpacing(10.0);
        submitBugBox.getChildren().addAll(submitNewBugBtn, submitBug);
        submitBugBox.setSpacing(10.0);
        
        homeBox.getChildren().addAll(documentBox, advancedSearchBox, submitBugBox);
        homeBox.setSpacing(50.0);
        homeBox.setAlignment(Pos.CENTER);
        searchBox.getChildren().addAll(searchBar);
        searchBox.setAlignment(Pos.CENTER);
        
        gp.add(naviBox, 0, 0);
        gp.add(homeBox, 0, 1);
        
        
        //add
//        gp.add(grpLogo, 0, 0); // grp icon at top left hand corner
//        gp.add(hb, 4, 0);
//        gp.add(documentationBtn, 2, 2);
//        gp.add(advancedSearchBtn, 3, 2);
//        gp.add(submitNewBugBtn, 4, 2);
//        gp.add(document, 2, 3);
//        gp.add(advsearch, 3, 3);
//        gp.add(submitBug, 4, 3);
        gp.add(searchBox, 0, 3);
        
        gp.setAlignment(Pos.TOP_CENTER);
//        gp.setGridLinesVisible(true);

        ScrollPane scroll = new ScrollPane();
        scroll.setContent(gp);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scroll;
    }


    //return Home Layout
    public ScrollPane Home() {
        // controller objects
        LoginController loginControl = new LoginController();
        DashboardController dashboardControl = new DashboardController();
        BugReportController bugReportControl = new BugReportController();
        AdvancedSearchController advancedSearchControl = new AdvancedSearchController();
        DocumentationController documentControl = new DocumentationController();

        gp = Main.mainGrid(); // create default grid

        // Icon and Logo
        String ic = "icons/BugAppLogo.PNG";
        icon = new Image(ic); // App Icon
        grpLogo = new ImageView(new Image(ic,
                150, 80, false, false)); // place image in image view        

        HBox hb = new HBox(4);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Dashboard");
        link[1] = new Hyperlink("Logout");

        link[0].setOnAction(e -> {
            dashboardControl.displayDashboard();
        });
        link[1].setOnAction(e -> {
            loginControl.LogOut();
        });

        hb.getChildren().addAll(link);
        hb.setAlignment(Pos.CENTER);

        //create icons for documentation, advanced search and submit new bug
        documentationIcon = new Image("icons/Documentation.jpg");
        documentation = new ImageView(documentationIcon);
        documentation.setFitHeight(80);
        documentation.setPreserveRatio(true);
        documentationBtn = new Button();
        documentationBtn.setGraphic(documentation);
        document = new Label("Documentation");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        EventHandler<ActionEvent> documentationEventHandler = (ActionEvent e) -> {
            documentControl.displayDocumentation();
        };
        documentationBtn.addEventFilter(ActionEvent.ACTION, documentationEventHandler);

        advSearchIcon = new Image("icons/AdvancedSearch.jpg");
        advancedSearch = new ImageView(advSearchIcon);
        advancedSearch.setFitHeight(80);
        advancedSearch.setPreserveRatio(true);
        advancedSearchBtn = new Button();
        advancedSearchBtn.setGraphic(advancedSearch);
        advsearch = new Label("Advanced Search");
        advsearch.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call AdvanceSearchView
        EventHandler<ActionEvent> advSearchEventHandler = (ActionEvent e) -> {
            advancedSearchControl.displayAdvancedSearch();
        };
        advancedSearchBtn.addEventFilter(ActionEvent.ACTION, advSearchEventHandler);

        submitIcon = new Image("icons/Submit.jpg");
        submitNewBug = new ImageView(submitIcon);
        submitNewBug.setFitHeight(80);
        submitNewBug.setPreserveRatio(true);
        submitNewBugBtn = new Button();
        submitNewBugBtn.setGraphic(submitNewBug);
        submitBug = new Label("Submit New Bug");
        submitBug.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call Bug Reporting Page 1
        EventHandler<ActionEvent> submitNewBugEventHandler = (ActionEvent e) -> {
            bugReportControl.displayBugReportPage1();
        };

        submitNewBugBtn.addEventFilter(ActionEvent.ACTION, submitNewBugEventHandler);

//        searchIcon = new Image("icons/Search.jpg");
//        search = new ImageView(searchIcon);
//        search.setFitHeight(30);
//        search.setPreserveRatio(true);
//        searchBtn = new Button();
//        searchBtn.setGraphic(search);
        searchBar = new TextField();
        searchBar.setPromptText("Search");

//         call Search View
        EventHandler<ActionEvent> searchBarEventHandler = (ActionEvent e) -> {
        };

        
        
        EventHandler<KeyEvent> enterHandler = (KeyEvent k) -> {
            if (k.getCode().equals(KeyCode.ENTER)) {

            }
        };
        
        VBox documentBox = new VBox();
        VBox advancedSearchBox = new VBox();
        
        
        
        //add
        gp.add(grpLogo, 0, 0); // grp icon at top left hand corner
        gp.add(hb, 4, 0);
        gp.add(documentationBtn, 2, 2);
        gp.add(advancedSearchBtn, 3, 2);
        gp.add(submitNewBugBtn, 4, 2);
        gp.add(document, 2, 3);
        gp.add(advsearch, 3, 3);
        gp.add(submitBug, 4, 3);
        gp.add(searchBar, 2, 4, 2, 1);
        
        gp.setAlignment(Pos.CENTER);
        gp.setGridLinesVisible(true);

        ScrollPane scroll = new ScrollPane();
        scroll.setContent(gp);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scroll;
    }
}

