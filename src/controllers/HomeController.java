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

/**
 *
 * @author yanyi
 */
public class HomeController {
    int width = 850;
    int height = 500;
    
    
    public void displayHome(){
        HomeView hv = new HomeView();
//        ScrollPane pane = hv.ReporterHome(); // reporter
        ScrollPane pane = hv.Home(); // other user home
        Scene homeView = new Scene(pane, width, height);
        homeView.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(homeView); // get main stage and set homepage
    }
    
    


}
