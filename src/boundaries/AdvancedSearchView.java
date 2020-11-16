package boundaries;

// project library
import main.Main;
import controllers.*;
import enums.Role;
// java library
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import entities.User;

public class AdvancedSearchView {

    GridPane gp;
    private Hyperlink link[];
    private Label advSearchLabel, searchLabel1, searchLabel2, searchLabel3;

    public GridPane advSearch(User user) {
        HomeController homeControl = new HomeController();
        DashboardController dashControl = new DashboardController();
        LoginController loginControl = new LoginController();
        BugInfoController bugInfoControl = new BugInfoController();
        AdvancedSearchController advSearchControl = new AdvancedSearchController();
        StatisticsController statsControl = new StatisticsController();
        
        gp = Main.mainGrid(); // create default grid
        HBox hb = new HBox(4);

        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in
        
        link[0].setOnAction(e -> homeControl.displayHome(user)); // home page
        link[1].setOnAction(e -> dashControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());
        if(user.getRole() == Role.Triager)
            link[2].setVisible(true);
        else
            link[2].setVisible(false);
        
        hb.getChildren().addAll(link);
        hb.setAlignment(Pos.CENTER);
        hb.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft

        advSearchLabel = new Label("Advanced Search");
        advSearchLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        searchLabel1 = new Label("Classification");
        searchLabel1.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));

        searchLabel2 = new Label("Products");
        searchLabel2.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));

        searchLabel3 = new Label("Bug Status");
        searchLabel3.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));

        ComboBox classification = new ComboBox(FXCollections.observableArrayList(advSearchControl.getClassificationCategory()));
        ComboBox products = new ComboBox(FXCollections.observableArrayList(advSearchControl.getProductCategory()));
        ComboBox bugStatus = new ComboBox(FXCollections.observableArrayList(advSearchControl.getStatusCategory()));

        HBox row3 = new HBox();
        Button search = new Button("Search");
        Label note1 = new Label("Please select Bug Status category");
        Label note2 = new Label("Please select Product category");
        Label note3 = new Label("Please select Classification category");
        EventHandler<ActionEvent> eventHandler = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                if (classification.getValue() != null && !classification.getValue().toString().isEmpty()) {
                    if (products.getValue() != null && !products.getValue().toString().isEmpty()) {
                        if (bugStatus.getValue() != null && !bugStatus.getValue().toString().isEmpty()) {
                            String type = classification.getValue().toString();
                            String status = bugStatus.getValue().toString();
                            String bugProduct = products.getValue().toString();
                            bugInfoControl.displayBugInfo(advSearchControl.searchResult(type, status, bugProduct), user);
                        } else {
                            note1.setTextFill(Color.RED);
                            note1.setVisible(true);

                            row3.getChildren().add(note1);
                            row3.setAlignment(Pos.CENTER);
                        }
                    } else {
                        note2.setTextFill(Color.RED);
                        note2.setVisible(true);

                        row3.getChildren().add(note2);
                        row3.setAlignment(Pos.CENTER);
                    }
                } else {
                    note3.setTextFill(Color.RED);
                    note3.setVisible(true);

                    row3.getChildren().add(note3);
                    row3.setAlignment(Pos.CENTER);
                }
            }
        };
        search.addEventFilter(ActionEvent.ACTION, eventHandler);
        // add to grid
        gp.add(advSearchLabel, 0, 0);
        gp.add(hb, 4, 0);
        gp.add(searchLabel1, 2, 1);
        gp.add(searchLabel2, 3, 1);
        gp.add(searchLabel3, 4, 1);
        gp.add(classification, 2, 2);
        gp.add(products, 3, 2);
        gp.add(bugStatus, 4, 2);
        gp.add(search, 3, 3);
        gp.add(row3, 0, 4, 3, 1);
        return gp;
    }
}
