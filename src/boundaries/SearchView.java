/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package boundaries;

import controllers.*;
import enums.Role;
import main.Main;
import entities.User;
import entities.BugReport;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.*;
import static javafx.scene.layout.Region.USE_PREF_SIZE;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.util.Callback;


public class SearchView
{
    GridPane gp;
    HomeController homeControl = new HomeController();
    LoginController loginControl = new LoginController();
    BugInfoController bugInfoControl = new BugInfoController();
    SearchController searchControl = new SearchController();
    StatisticsController statsControl = new StatisticsController();
    DashboardController dashControl = new DashboardController();
    
    private Hyperlink link[]; // navigation links
    
    HBox linkBox = new HBox(4);
    HBox naviBox = new HBox(2);

    private Label searchLbl = new Label();
    
    public void displayTriagerNavi(User user) {
              
        link = new Hyperlink[4];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Statistics");
        link[3] = new Hyperlink("Logout"); // if user is logged in

        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> statsControl.displayReport(user));
        link[3].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setMinWidth(USE_PREF_SIZE);

        linkBox.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft
        naviBox.getChildren().addAll(searchLbl, linkBox);
        naviBox.setSpacing(300.0);
        naviBox.setAlignment(Pos.CENTER);
    }

    public void displayNormalNavi(User user) {
               
        link = new Hyperlink[3];
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Dashboard");
        link[2] = new Hyperlink("Logout"); // if user is logged in
        
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> dashControl.displayDashboard(user)); // dashboard page
        link[2].setOnAction(e -> loginControl.LogOut());

        linkBox.getChildren().addAll(link);
        linkBox.setAlignment(Pos.CENTER);
        linkBox.setMinWidth(USE_PREF_SIZE);

        linkBox.setPadding(new Insets(0, 20, 0, 0)); // TopRightBottomLeft
        naviBox.getChildren().addAll(searchLbl, linkBox);
        naviBox.setSpacing(300.0);
        naviBox.setAlignment(Pos.CENTER);
    }
    
    public GridPane displaySearchResult(User user, String input, String condition){
        
        gp = Main.mainGrid();
       
        searchLbl.setText("Search Results");
        searchLbl.setFont(Font.font("Comic Sans MS", FontPosture.REGULAR, 30));
       if(user.getRole() == Role.Triager)
            displayTriagerNavi(user);
        else
            displayNormalNavi(user);       
        
        TableView<BugReport> table = new TableView<>();
        TableColumn bugIdCol = new TableColumn("Bug ID");
        TableColumn titleCol = new TableColumn("Title");
        TableColumn priorityCol = new TableColumn("Priority");
        TableColumn statusCol = new TableColumn("Status");
        TableColumn assignedToCol = new TableColumn("Assigned To");
        TableColumn dateReportedCol = new TableColumn("Date Reported");
        TableColumn developerCol = new TableColumn("Developer");
        
        bugIdCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("bugId"));
        priorityCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("priority"));
        statusCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("status"));
        assignedToCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("assignee"));
        dateReportedCol.setCellValueFactory(new PropertyValueFactory<BugReport, String>("dateReported"));
        developerCol.setCellValueFactory(new PropertyValueFactory<BugReport,String>("developer"));
        table.getColumns().addAll(bugIdCol, titleCol, priorityCol, developerCol,  statusCol, assignedToCol, dateReportedCol);
        table.setPrefWidth(650);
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
                            link.setId("tableLink");    // CSS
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
        VBox vbox = new VBox();
        vbox.setSpacing(10);
        ArrayList<BugReport> searchResult = searchControl.getSearchResult(input, condition);
        if (!searchResult.isEmpty()) {
            ObservableList<BugReport> data = FXCollections.observableArrayList(searchResult);
            table.setItems(data);
            
            vbox.getChildren().addAll(naviBox, table);
        }       
        else {
            Label lbl = new Label("Cannot Find search Results");
            lbl.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));
            lbl.setTextFill(Color.RED);
            vbox.getChildren().addAll(naviBox, lbl);
        }   

        gp.add(vbox, 0 ,0);
        return gp;
    }
}
