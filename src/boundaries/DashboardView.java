package boundaries;

import entities.User;
import entities.BugReport;
import controllers.*;
import enums.Role;
import main.Main;

import javafx.event.EventHandler;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import static javafx.scene.layout.Region.USE_PREF_SIZE;
import javafx.util.Callback;

public class DashboardView {

    GridPane gp;
    /* Controller Objects */
    BugInfoController bugInfoControl = new BugInfoController();
    HomeController homeControl = new HomeController();
    LoginController loginControl = new LoginController();
    DashboardController dashboardControl = new DashboardController();
    StatisticsController statsControl = new StatisticsController();

    private HBox linkBox = new HBox(); // contain hyperlinks
    private Hyperlink link[];
    private HBox topBox = new HBox(); // contain linkBox and the label
    private Label dashboardLabel;

    /* Table Display */
    private TableView<BugReport> table = new TableView<>();
    TableColumn bugIdCol = new TableColumn("Bug ID");
    TableColumn titleCol = new TableColumn("Title");
    TableColumn priorityCol = new TableColumn("Priority");
    TableColumn statusCol = new TableColumn("Status");
    TableColumn assignedToCol;
    TableColumn dateReportedCol = new TableColumn("Date Reported");
    TableColumn developerCol = new TableColumn("Developer");

    public void displayTriagerNavi(User user) {
        /* Navigation and Label */
        link = new Hyperlink[3]; // navigation links

        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Statistics");
        link[2] = new Hyperlink("Logout");

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> statsControl.displayReport(user));
        link[2].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setMinWidth(USE_PREF_SIZE);
        linkBox.setAlignment(Pos.BOTTOM_CENTER);
        topBox.getChildren().addAll(dashboardLabel, linkBox);
        topBox.setSpacing(450);

    }

    /* Without the statistic report navigation link */
    public void displayNormalNavi(User user) {
        /* Navigation and Label */
        link = new Hyperlink[2]; // navigation links

        dashboardLabel.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Logout");

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setMinWidth(USE_PREF_SIZE);
        linkBox.setAlignment(Pos.BOTTOM_CENTER);
        topBox.getChildren().addAll(dashboardLabel, linkBox);
        topBox.setSpacing(450);
    }

    public void displayDefault(User user) {
        table.setPrefWidth(800);
        gp = Main.mainGrid();  // default main gridpane
        linkBox.setSpacing(20); // set link container gap

        /* Table Fields */
        bugIdCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("bugId"));
        priorityCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("priority"));
        statusCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("status"));
        assignedToCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("assignee"));
        dateReportedCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("dateReported"));
        developerCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("developer"));
        /* Make the title as hyperlink */
        Callback<TableColumn<BugReport, Hyperlink>, TableCell<BugReport, Hyperlink>> hlinkFactory
                = new Callback<TableColumn<BugReport, Hyperlink>, TableCell<BugReport, Hyperlink>>() {
            @Override
            public TableCell call(final TableColumn<BugReport, Hyperlink> param) {
                final TableCell<BugReport, Hyperlink> cell = new TableCell<BugReport, Hyperlink>() {
                    @Override
                    public void updateItem(Hyperlink link, boolean empty) {
                        super.updateItem(link, empty);
                        if (empty) {
                            setGraphic(null);
                            setText(null);
                        } else {
                            link.setId("tableLink");
                            link.setOnAction(event -> {
                                BugReport bugReport = getTableView().getItems().get(getIndex());
                                bugInfoControl.displayBugInfo(bugReport, user);
                            });
                            setGraphic(link);
                            setText(null);
                        }
                    }
                };
                return cell;
            }
        };
        titleCol.setCellValueFactory(new PropertyValueFactory<BugReport, Hyperlink>("title"));
        titleCol.setCellFactory(hlinkFactory);
        ObservableList<BugReport> data = FXCollections.observableArrayList(dashboardControl.retrieveUserBugReports(user));
        table.setItems(data);

    }

    /* Reporter's Dashboard */
    public GridPane reporterDashboard(User user) {
        BugReportController bugReportControl = new BugReportController();
        /* Title */
        dashboardLabel = new Label("Bugs reported by you");

        /* Navigation*/
        displayNormalNavi(user);

        /* Table initialise */
        assignedToCol = new TableColumn("Assigned To");
        displayDefault(user);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, developerCol, statusCol, assignedToCol, dateReportedCol);

        /* Report Bug Button */
        Button reportBug = new Button("Report bug");
        reportBug.setOnAction(e -> bugReportControl.displayBugReportPage1(user));
        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.getChildren().addAll(reportBug, table);

        /* Add to gridpane */
        gp.add(topBox, 0, 0);
        gp.add(vbox, 0, 1);
        return gp;
    }

    /* Developer's Dashboard */
    public GridPane developerDashboard(User user) {
        /* Title */
        dashboardLabel = new Label("Bugs assigned to you");

        /* Navigation */
        displayNormalNavi(user);

        /* Table initialise */
        assignedToCol = new TableColumn("Assigned To");
        displayDefault(user);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, developerCol, statusCol, assignedToCol, dateReportedCol);

        /* Add to gridpane */
        gp.add(topBox, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }

    /* Triager's Dashboard */
    public GridPane triagerDashboard(User user) {
        /* Title */
        dashboardLabel = new Label("Bugs reported");

        /* Navigation */
        displayTriagerNavi(user);

        /* Table initialise */
        assignedToCol = new TableColumn("Assigned To");
        assignedToCol.setOnEditCommit(new EventHandler<CellEditEvent<BugReport, String>>() {
            @Override
            public void handle(CellEditEvent<BugReport, String> t) {
                ((BugReport) t.getTableView().getItems().get(t.getTablePosition().getRow())).setAssignee(t.getNewValue());
            }
        }
        );
        displayDefault(user);
        table.setEditable(true);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, developerCol, statusCol, assignedToCol, dateReportedCol);

        /* Add to gridpane */
        gp.add(topBox, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }

    /* Reviewer's Dashboard */
    public GridPane reviewerDashboard(User user) {
        /* Title */
        dashboardLabel = new Label("Bugs reported");

        /* Navigation and Title */
        displayNormalNavi(user);

        /* Table initialise */
        assignedToCol = new TableColumn("Assigned To");
        displayDefault(user);
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, developerCol, statusCol, assignedToCol, dateReportedCol);

        /* Add to gridpane */
        gp.add(topBox, 0, 0);
        gp.add(table, 0, 1);
        return gp;
    }
}
