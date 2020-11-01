package controllers;

import javafx.scene.Scene;
import main.Main;
import models.User;
import views.DashboardView;
import models.User.Role;
public class DashboardController
{

    // view objects
    DashboardView dashboardView = new DashboardView();
    LoginController loginControl = new LoginController();
    User user = new User();
    Scene dashboardScene;

    public void displayDashboard()
    {
        Role userRole = loginControl.getRoleName();
        /* need to implement user role recognition */
        
        if (userRole == Role.Reporter)// Reporter
        {
            dashboardScene = new Scene(dashboardView.reporterDashboard());
        }
        else if (userRole == Role.Developer)// Developer
        {
            dashboardScene = new Scene(dashboardView.developerDashboard());
        }
        else if (userRole == Role.Triager)// Triager
        {
            dashboardScene = new Scene(dashboardView.triagerDashboard());
        }
        else // Reviewer
        {
            dashboardScene = new Scene(dashboardView.reviewerDashboard());
        }    

        // set stylesheet 
        dashboardScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(dashboardScene);

    }

}
