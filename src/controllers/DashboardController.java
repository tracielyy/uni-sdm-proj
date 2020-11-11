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
    BugReport bugReport = new BugReport();


    Scene dashboardScene;

    /* Route to correct user's display */
    public void displayDashboard(User user) {
        Role userRole = user.getRole();
        DashboardView dashboardView = new DashboardView();
        switch (userRole) {
            case Reporter:
                dashboardScene = new Scene(dashboardView.reporterDashboard(user));
                break;
            case Developer:
                dashboardScene = new Scene(dashboardView.developerDashboard(user));
                break;
            case Triager:
                dashboardScene = new Scene(dashboardView.triagerDashboard(user));
                break;
            case Reviewer:
                dashboardScene = new Scene(dashboardView.reviewerDashboard(user));
                break;
        }
        // set stylesheet 
        dashboardScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(dashboardScene);
    }

    //get all information from database and display according to user name and role
    public ArrayList<BugReport> retrieveUserBugReports(User user) {
        ArrayList<BugReport> bugReports = bugReport.retrieveBugReport();
        ArrayList<BugReport> userBugReports = new ArrayList<BugReport>();
        Role userRole = user.getRole();
        String username = user.getUsername();
        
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
