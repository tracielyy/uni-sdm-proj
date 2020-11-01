package controllers;

import javafx.scene.Scene;
import main.Main;
import models.User;
import views.DashboardView;
import enums.Role;
public class DashboardController
{

    // view objects
    DashboardView dashboardView = new DashboardView();
    LoginController loginControl = new LoginController();
    User user = new User();
    Scene dashboardScene;

    public void displayDashboard()
    {
        String role;
        Role userRole = user.getCurrentUser().getRole();

        
        /* need to implement user role recognition */
        
        if (userRole == Role.Reporter)// Reporter
        {
            dashboardScene = new Scene(dashboardView.reporterDashboard());
            role = "Reporter";
            
        }
        else if (userRole == Role.Developer)// Developer
        {
            dashboardScene = new Scene(dashboardView.developerDashboard());
            role = "Developer";
        }
        else if (userRole == Role.Triager)// Triager
        {
            dashboardScene = new Scene(dashboardView.triagerDashboard());
            role = "Triager";
        }
        else // Reviewer
        {
            dashboardScene = new Scene(dashboardView.reviewerDashboard());
            role = "Reviewer";
        }    
        System.out.println("Display role: " + role + ", Actual Role: " + userRole); // debug
        // set stylesheet 
        dashboardScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(dashboardScene);

    }

}
