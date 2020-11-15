package views;

// project library
import controllers.*;
import enums.Role;
import javafx.collections.FXCollections;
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
import static javafx.scene.layout.Region.USE_PREF_SIZE;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import models.User;

// Home Page UI
public class HomeView {

    private Hyperlink link[];
    private Image icon;
    private ImageView grpLogo;
    private Button documentationBtn, advancedSearchBtn, submitNewBugBtn;
    private Label document, advsearch, submitBug;
    private TextField searchBar;
    private Image documentationIcon, advSearchIcon, submitIcon;
    private ImageView documentation, advancedSearch, submitNewBug;
    private ComboBox searchOption = new ComboBox(FXCollections.observableArrayList("Bug ID", "Bug Title", "Priority", "Bug Status", "Assignee", "Date Reported",
            "Date Closed", "Product", "Type", "Reporter", "Triager", "Developer"));
    HBox row3 = new HBox();
    GridPane gp;

    //return Home Layout
    public ScrollPane ReporterHome(User user) {
        // controller objects
        LoginController loginControl = new LoginController();
        DashboardController dashboardControl = new DashboardController();
        BugReportController bugReportControl = new BugReportController();
        AdvancedSearchController advancedSearchControl = new AdvancedSearchController();
        DocumentationController documentControl = new DocumentationController();
        SearchController searchControl = new SearchController();
        gp = Main.mainGrid(); // create default grid

        // Icon and Logo
        String ic = "icons/BugAppLogo.PNG";
        icon = new Image(ic); // App Icon
        grpLogo = new ImageView(new Image(ic,
                150, 80, false, false)); // place image in image view        

        HBox linkBox = new HBox(4);

        link = new Hyperlink[2];
        link[0] = new Hyperlink("Dashboard");
        link[1] = new Hyperlink("Logout");

        link[0].setOnAction(e -> {
            dashboardControl.displayDashboard(user);
        });
        link[1].setOnAction(e -> {
            loginControl.LogOut();
        });
        linkBox.setMinWidth(USE_PREF_SIZE);
        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setPadding(new Insets(0, 10, 0, 0)); // TopRightBottomLeft

        String btnId = "btnId";
        //create icons for documentation, advanced search and submit new bug
        documentationIcon = new Image("icons/Documentation.jpg");
        documentation = new ImageView(documentationIcon);
        documentation.setFitHeight(80);
        documentation.setPreserveRatio(true);
        documentationBtn = new Button();
        documentationBtn.setGraphic(documentation);
        documentationBtn.getStyleClass().add("btnGraphicBlack");
        document = new Label("Documentation");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        EventHandler<ActionEvent> documentationEventHandler = (ActionEvent e) -> {
            documentControl.displayDocumentation(user);
        };
        documentationBtn.addEventFilter(ActionEvent.ACTION, documentationEventHandler);

        advSearchIcon = new Image("icons/AdvancedSearch.jpg");
        advancedSearch = new ImageView(advSearchIcon);
        advancedSearch.setFitHeight(80);
        advancedSearch.setPreserveRatio(true);
        advancedSearchBtn = new Button();

        advancedSearchBtn.setGraphic(advancedSearch);
        advancedSearchBtn.getStyleClass().add("btnGraphicWhite");
        advsearch = new Label("Advanced Search");
        advsearch.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call AdvanceSearchView
        EventHandler<ActionEvent> advSearchEventHandler = (ActionEvent e) -> {
            advancedSearchControl.displayAdvancedSearch(user);
        };
        advancedSearchBtn.addEventFilter(ActionEvent.ACTION, advSearchEventHandler);

        submitIcon = new Image("icons/Submit.jpg");
        submitNewBug = new ImageView(submitIcon);
        submitNewBug.setFitHeight(80);
        submitNewBug.setPreserveRatio(true);
        submitNewBugBtn = new Button();
        submitNewBugBtn.setGraphic(submitNewBug);
        submitNewBugBtn.getStyleClass().add("btnGraphicWhite");
        submitBug = new Label("Submit New Bug");
        submitBug.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call Bug Reporting Page 1
        EventHandler<ActionEvent> submitNewBugEventHandler = (ActionEvent e) -> {
            bugReportControl.displayBugReportPage1(user);
        };

        submitNewBugBtn.addEventFilter(ActionEvent.ACTION, submitNewBugEventHandler);

        searchBar = new TextField();
        searchBar.setPromptText("Search");
        searchBar.setMinWidth(300);
        searchBar.setMaxWidth(300);

//         call Search View
        EventHandler<KeyEvent> enterHandler = (KeyEvent k) -> {
            if (k.getCode().equals(KeyCode.ENTER)) {
                if (searchOption.getValue() != null && !searchOption.getValue().toString().isEmpty()) {
                    searchControl.displaySearch(user, searchBar.getText().toLowerCase(), searchOption.getValue().toString());
                } else {
                    Label note = new Label("Please select a search option");
                    note.setTextFill(Color.RED);
                    note.setVisible(true);

                    row3.getChildren().add(note);
                    row3.setAlignment(Pos.CENTER);
                }
            }
        };
        searchBar.addEventFilter(KeyEvent.KEY_RELEASED, enterHandler);

        HBox naviBox = new HBox(2); // logo and navi
        VBox documentBox = new VBox(2);
        VBox advancedSearchBox = new VBox(2);
        VBox submitBugBox = new VBox(2);

        HBox homeBox = new HBox(3);
        HBox searchBox = new HBox(); // used for alignment
        naviBox.getChildren().addAll(grpLogo, linkBox);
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
        searchBox.getChildren().addAll(searchOption, searchBar);
        searchBox.setAlignment(Pos.CENTER);

        gp.add(naviBox, 0, 0);
        gp.add(homeBox, 0, 1);
        gp.add(searchBox, 0, 3);
        gp.add(row3, 0, 4, 3, 1);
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
    public ScrollPane Home(User user) {
        // controller objects
        LoginController loginControl = new LoginController();
        DashboardController dashboardControl = new DashboardController();
        BugReportController bugReportControl = new BugReportController();
        AdvancedSearchController advancedSearchControl = new AdvancedSearchController();
        DocumentationController documentControl = new DocumentationController();
        SearchController searchControl = new SearchController();
        StatisticsController statsControl = new StatisticsController();
        gp = Main.mainGrid(); // create default grid

        // Icon and Logo
        String ic = "icons/BugAppLogo.PNG";
        icon = new Image(ic); // App Icon
        grpLogo = new ImageView(new Image(ic,
                150, 80, false, false)); // place image in image view        

        HBox linkBox = new HBox(4);

        link = new Hyperlink[3];
        link[0] = new Hyperlink("Dashboard");
        link[1] = new Hyperlink("Statistics");
        link[2] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> dashboardControl.displayDashboard(user)); // dashboard page
        link[1].setOnAction(e -> statsControl.displayReport(user));
        link[2].setOnAction(e -> loginControl.LogOut());

        if (user.getRole() == Role.Triager) {
            link[1].setVisible(true);

        } else {
            link[1].setVisible(false);
        }

        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setMinWidth(USE_PREF_SIZE);

        linkBox.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft

        //create icons for documentation, advanced search and submit new bug
        documentationIcon = new Image("icons/Documentation.jpg");
        documentation = new ImageView(documentationIcon);
        documentation.setFitHeight(80);
        documentation.setPreserveRatio(true);
        documentationBtn = new Button();
        documentationBtn.getStyleClass().add("btnGraphicBlack");
        documentationBtn.setGraphic(documentation);
        document = new Label("Documentation");
        document.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        EventHandler<ActionEvent> documentationEventHandler = (ActionEvent e) -> {
            documentControl.displayDocumentation(user);
        };
        documentationBtn.addEventFilter(ActionEvent.ACTION, documentationEventHandler);

        advSearchIcon = new Image("icons/AdvancedSearch.jpg");
        advancedSearch = new ImageView(advSearchIcon);
        advancedSearch.setFitHeight(80);
        advancedSearch.setPreserveRatio(true);
        advancedSearchBtn = new Button();

        advancedSearchBtn.setGraphic(advancedSearch);
        advancedSearchBtn.getStyleClass().add("btnGraphicWhite");
        advsearch = new Label("Advanced Search");
        advsearch.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call AdvanceSearchView
        EventHandler<ActionEvent> advSearchEventHandler = (ActionEvent e) -> {
            advancedSearchControl.displayAdvancedSearch(user);
        };
        advancedSearchBtn.addEventFilter(ActionEvent.ACTION, advSearchEventHandler);

        submitIcon = new Image("icons/Submit.jpg");
        submitNewBug = new ImageView(submitIcon);
        submitNewBug.setFitHeight(80);
        submitNewBug.setPreserveRatio(true);
        submitNewBugBtn = new Button();
        submitNewBugBtn.setGraphic(submitNewBug);
        submitNewBugBtn.getStyleClass().add("btnGraphicWhite");
        submitBug = new Label("Submit New Bug");
        submitBug.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 12));

        // call Bug Reporting Page 1
        EventHandler<ActionEvent> submitNewBugEventHandler = (ActionEvent e) -> {
            bugReportControl.displayBugReportPage1(user);
        };

        submitNewBugBtn.addEventFilter(ActionEvent.ACTION, submitNewBugEventHandler);

        searchBar = new TextField();
        searchBar.setPromptText("Search");
        searchBar.setMinWidth(300);
        searchBar.setMaxWidth(300);

//         call Search View
        Label note = new Label();
        EventHandler<KeyEvent> enterHandler = (KeyEvent k) -> {
            if (k.getCode().equals(KeyCode.ENTER)) {
                if (k.getCode().equals(KeyCode.ENTER)) {
                    if (searchOption.getValue() != null && !searchOption.getValue().toString().isEmpty()) {
                        searchControl.displaySearch(user, searchBar.getText(), searchOption.getValue().toString());
                    } else {
                        note.setTextFill(Color.RED);
                        note.setText("Please Select a Search option");
                        note.setVisible(true);
                        row3.getChildren().add(note);
                        row3.setAlignment(Pos.CENTER);
                    }

                }
            }

        };
        searchBar.addEventFilter(KeyEvent.KEY_RELEASED, enterHandler);

        HBox naviBox = new HBox(2); // logo and navi
        VBox documentBox = new VBox(2);
        VBox advancedSearchBox = new VBox(2);

        HBox homeBox = new HBox(2);
        HBox searchBox = new HBox(); // used for alignment

        naviBox.getChildren().addAll(grpLogo, linkBox);
        naviBox.setSpacing(500.0);
        naviBox.setAlignment(Pos.CENTER);
        documentBox.getChildren().addAll(documentationBtn, document);
        documentBox.setSpacing(10.0);
        advancedSearchBox.getChildren().addAll(advancedSearchBtn, advsearch);
        advancedSearchBox.setSpacing(10.0);

        homeBox.getChildren().addAll(documentBox, advancedSearchBox);
        homeBox.setSpacing(50.0);
        homeBox.setAlignment(Pos.CENTER);
        searchBox.getChildren().addAll(searchOption, searchBar);
        searchBox.setAlignment(Pos.CENTER);

        gp.add(naviBox, 0, 0);
        gp.add(homeBox, 0, 1);
        gp.add(searchBox, 0, 3);
        gp.add(row3, 0, 4, 3, 1);
        gp.setAlignment(Pos.TOP_CENTER);

//        gp.setGridLinesVisible(true); // for debugging
        ScrollPane scroll = new ScrollPane();
        scroll.setContent(gp);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scroll;
    }
}
