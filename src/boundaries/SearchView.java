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

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.*;
import javafx.util.Callback;


public class SearchView
{
    GridPane gp;
    HomeController homeControl = new HomeController();
    LoginController loginControl = new LoginController();
    BugInfoController bugInfoControl = new BugInfoController();
    SearchController searchControl = new SearchController();
    StatisticsController statsControl = new StatisticsController();
    private HBox linkBox = new HBox(); // contain hyperlinks
    private Hyperlink link[] = new Hyperlink[3]; // navigation links
    
    public GridPane displaySearchResult(User user, String input, String condition){
        
        gp = Main.mainGrid();
        link[0] = new Hyperlink("Home");
        link[1] = new Hyperlink("Statistics");
        link[2] = new Hyperlink("Logout");
        
        link[0].setOnAction(e -> homeControl.displayHome(user));
        link[1].setOnAction(e -> statsControl.displayReport(user));
        link[2].setOnAction(e -> loginControl.LogOut());
        
       if(user.getRole() == Role.Triager)
            link[1].setVisible(true);
        else
            link[1].setVisible(false);
        linkBox.getChildren().addAll(link);
        linkBox.setSpacing(20);
        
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
        ObservableList<BugReport> data = FXCollections.observableArrayList(searchControl.getSearchResult(input, condition));
        table.setItems(data);
        
        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.getChildren().addAll(linkBox, table);
        
        gp.add(vbox, 0 ,0);
        return gp;
    }
}
