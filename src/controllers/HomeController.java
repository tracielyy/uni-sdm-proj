/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import enums.Role;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import main.Main;
import views.*;
import models.*;

/**
 *
 * @author yanyi
 */
public class HomeController {
    int width = 850;
    int height = 500;
    User user = new User();
    Role userRole;
    
    public void displayHome(){
        HomeView hv = new HomeView();
        if (userRole == null){
            userRole =user.getCurrentUser().getRole();
        }
        ScrollPane pane = new ScrollPane();
//        pane = hv.ReporterHome(); // debug    
        switch(userRole){     
            case Reporter:
                pane = hv.ReporterHome(); // reporter
                break;
            case Developer:
            case Reviewer:
            case Triager:
                pane = hv.Home(); // other user home
                break;
        }
        
        Scene homeView = new Scene(pane, width, height);
        homeView.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(homeView); // get main stage and set homepage
    }
    
    


}
