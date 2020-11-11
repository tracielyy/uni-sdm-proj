package views;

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
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import models.User;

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
        gp = Main.mainGrid(); // create default grid
        HBox hb = new HBox(4);

        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user)); // home page
        link[1].setOnAction(e -> dashControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> loginControl.LogOut());

        hb.getChildren().addAll(link);

        advSearchLabel = new Label("Advanced Search");
        advSearchLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 20));

        searchLabel1 = new Label("Classification");
        searchLabel1.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));

        searchLabel2 = new Label("Products");
        searchLabel2.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));

        searchLabel3 = new Label("Bug Status");
        searchLabel3.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 15));

        String[] classificationCategory = {"Client Software", "Developer Infrastructure", "Components", "Server Software", "Other"};
        String[] productsCategory = {"Internet", "Mozilla", "Chrome"};
        String[] bugStatusCategory = {"Opened", "Unassigned", "Solved", "Closed"};

        ComboBox classification = new ComboBox(FXCollections.observableArrayList(advSearchControl.getClassificationCategory()));
        ComboBox products = new ComboBox(FXCollections.observableArrayList(advSearchControl.getProductCategory()));
        ComboBox bugStatus = new ComboBox(FXCollections.observableArrayList(advSearchControl.getStatusCategory()));

        HBox row3 = new HBox();
        Button search = new Button("Search");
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
                            Label note = new Label("Please select Bug Status category");
                            note.setTextFill(Color.RED);
                            note.setVisible(true);

                            row3.getChildren().add(note);
                            row3.setAlignment(Pos.CENTER);
                        }
                    } else {
                        Label note = new Label("Please select Product category");
                        note.setTextFill(Color.RED);
                        note.setVisible(true);

                        row3.getChildren().add(note);
                        row3.setAlignment(Pos.CENTER);
                    }
                } else {
                    Label note = new Label("Please select Classification category");
                    note.setTextFill(Color.RED);
                    note.setVisible(true);

                    row3.getChildren().add(note);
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
