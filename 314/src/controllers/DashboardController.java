
package controllers;


import javafx.scene.Scene;
import main.Main;
import views.DashboardView;
import models.Role;

public class DashboardController {
    // view objects
   DashboardView dashboardView = new DashboardView();
   Scene dashboardScene;
    
   
   public void displayDashboard(){
       
        //user role recognition to display dashboard
       /*if (user.getRole() == (Role.RERPORTER))
           dashboardScene = new Scene(dashboardView.reporterDashboard());
       else if (user.getRole().equals("Developer"))
           dashboardView.developerDashboard();
       else if (user.getRole().equals("Triager"))
           dashboardView.triagerDashboard();
       else if (user.getRole().equals("Reviewer"))*/
        dashboardScene = new Scene(dashboardView.reviewerDashboard());        
        Main.getStage().setScene(dashboardScene);        
    }    
}