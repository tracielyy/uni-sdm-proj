/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import javafx.scene.Scene;
import main.Main;
import entities.User;
import boundaries.StatisticsView;
import java.util.ArrayList;
import entities.BugReport;

public class StatisticsController
{
    public void displayReport(User user)
    {
        StatisticsView reportView = new StatisticsView();
        Scene reportScene = new Scene(reportView.displayReport(user));
        reportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(reportScene);
    }

    public ArrayList getStats(String query){
        BugReport bugReport = new BugReport();
        return bugReport.getStats(query);
    }
}
