    /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import boundaries.HomeView;
import entities.User;
import enums.Role;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import main.Main;

/**
 *
 * @author yanyi
 */
public class HomeController {
    int width = 900;
    int height = 500;

    
    public void displayHome(User user){
        HomeView hv = new HomeView();
        Role userRole = user.getRole();
        System.out.println("Home role: " + userRole);
        ScrollPane pane = new ScrollPane();
//        pane = hv.ReporterHome(); // debug    
        switch(userRole){     
            case Reporter:
                pane = hv.ReporterHome(user); // reporter
                break;
            case Developer:
            case Reviewer:
                pane = hv.Home(user); // other user home
                break;
            case Triager:
                pane = hv.TriagerHome(user); //  triager home
                break;
        }
        
        Scene homeView = new Scene(pane, width, height);
        homeView.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(homeView); // get main stage and set homepage
    }
    
    


}
