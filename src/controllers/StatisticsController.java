/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import main.Main;
import entities.User;
import boundaries.StatisticsView;

public class StatisticsController
{
    public void displayReport(User user)
    {
        StatisticsView reportView = new StatisticsView();
        Scene reportScene = new Scene(reportView.displayReport(user));
        reportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(reportScene);
    }

    
}
