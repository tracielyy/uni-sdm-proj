package controllers;

import javafx.scene.Scene;
import main.Main;
import models.User;
import models.BugReport;
import views.DashboardView;
import enums.Role;
import java.util.ArrayList;

public class DashboardController {

    /* Controller Objects */
    LoginController loginControl = new LoginController();
    User user = new User();
    BugReport bugReport = new BugReport();

    Role userRole = user.getCurrentUser().getRole();
    Scene dashboardScene;

    /* Route to correct user's display */
    public void displayDashboard() {
        String username = user.getCurrentUser().getUsername();
        DashboardView dashboardView = new DashboardView();
        switch (userRole) {
            case Reporter:
                dashboardScene = new Scene(dashboardView.reporterDashboard(username));
                break;
            case Developer:
                dashboardScene = new Scene(dashboardView.developerDashboard(username));
                break;
            case Triager:
                dashboardScene = new Scene(dashboardView.triagerDashboard(username));
                break;
            case Reviewer:
                dashboardScene = new Scene(dashboardView.reviewerDashboard(username));
                break;
        }
        // set stylesheet 
        dashboardScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(dashboardScene);
    }

    //get all information from database and display according to user name and role
    public ArrayList<BugReport> retrieveUserBugReports(String username) {
        ArrayList<BugReport> bugReports = bugReport.retrieveBugReport();
        ArrayList<BugReport> userBugReports = new ArrayList<BugReport>();

        if (userRole == Role.Reporter) {
            for (int i = 0; i < bugReports.size(); i++) {
                if (username.equals(bugReports.get(i).getReporter())) {
                    userBugReports.add(bugReports.get(i));
                }
            }
        } else if (userRole == Role.Developer) {
            for (int i = 0; i < bugReports.size(); i++) {
                if (username.equals(bugReports.get(i).getAssignee())) {
                    userBugReports.add(bugReports.get(i));
                }
            }
        } else {
            userBugReports = bugReports;
        }
        return userBugReports;
    }
}
