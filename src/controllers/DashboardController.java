
package controllers;


import javafx.scene.Scene;
import main.Main;
import views.DashboardView;

public class DashboardController {
    // view objects
   DashboardView dashboardView = new DashboardView();
   Scene dashboardScene;
    public void displayDashboard(){
         
        /* need to implement user role recognition */
        // Developer
        //dashboardView.developerDashboard();
        
        // Triager
      // dashboardView.triagerDashboard();
      
        // Reporter
         dashboardScene = new Scene(dashboardView.reporterDashboard());

        // Reviewer
        //dashboardView.reviewerDashboard();
        
        // set stylesheet 
        dashboardScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(dashboardScene);
        
    }
    
}
