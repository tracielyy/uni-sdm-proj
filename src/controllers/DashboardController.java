package controllers;

import javafx.scene.Scene;
import main.Main;
import models.User;
import models.BugReport;
import views.DashboardView;
import enums.Role;
import java.util.ArrayList;
public class DashboardController
{
    // view objects    
    LoginController loginControl = new LoginController();
    User user = new User();
    BugReport bugReport = new BugReport();
    Role userRole = user.getCurrentUser().getRole();
    Scene dashboardScene;
    
    public void displayDashboard()
    {
        String role;
        
        String username = user.getCurrentUser().getUsername();
        DashboardView dashboardView = new DashboardView();
        /* need to implement user role recognition */
        
        if (userRole == Role.Reporter)// Reporter
        {
            dashboardScene = new Scene(dashboardView.reporterDashboard(username));
            role = "Reporter";
            
        }
        else if (userRole == Role.Developer)// Developer
        {
            dashboardScene = new Scene(dashboardView.developerDashboard(username));
            role = "Developer";
        }
        else if (userRole == Role.Triager)// Triager
        {
            dashboardScene = new Scene(dashboardView.triagerDashboard(username));
            role = "Triager";
        }
        else // Reviewer
        {
            dashboardScene = new Scene(dashboardView.reviewerDashboard(username));
            role = "Reviewer";
        }    
        System.out.println("Display role: " + role + ", Actual Role: " + userRole); // debug
        // set stylesheet 
        dashboardScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(dashboardScene);
    }
    
	//get all information from database and display according to user name and role
    public ArrayList<BugReport> retrieveUserBugReports(String username)
    {
        ArrayList<BugReport> bugReports = bugReport.retrieveBugReport();
        ArrayList<BugReport> userBugReports = new ArrayList<BugReport>();        
        
        if (userRole == Role.Reporter)
        {
            for (int i = 0; i < bugReports.size(); i++)
            {
                if (username.equals(bugReports.get(i).getReporter()))
                {
                    userBugReports.add(bugReports.get(i));
                }
            }        
        }
        else if (userRole == Role.Developer)
        {
            for (int i = 0; i < bugReports.size(); i++)
            {
                if (username.equals(bugReports.get(i).getAssignee()))
                {
                    userBugReports.add(bugReports.get(i));
                }
            }
        }
        else
            userBugReports = bugReports;
        return userBugReports;
    }    
}
