/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import javafx.scene.Scene;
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
    HomeView hv = new HomeView();
    
    public void displayHome(){
        Scene homeView = new Scene(hv.Home(), width, height);
        homeView.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(homeView); // get main stage and set homepage
    }


}
