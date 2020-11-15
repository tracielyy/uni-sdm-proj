/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import javafx.scene.Scene;
import main.Main;
import models.User;
import views.StatisticsView;

public class StatisticsController
{
    public void displayReport(User user)
    {
        StatisticsView reportView = new StatisticsView();
        Scene reportScene = new Scene(reportView.displayReport(user));
        reportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(reportScene);
    }

    public void displayTable(String tableType)
    {
        StatisticsView reportView = new StatisticsView();
        switch(tableType)
        {
            case "Bugs reported in a month":
                reportView.monthlyBugReportStat();
                System.out.println("A");
                break;
            case "Bugs resolved in a week":
                reportView.weeklyBugFixedStat();
                System.out.println("B");
                break;
            case "Best performed reporters":
                reportView.bestReporter();
                System.out.println("C");
                break;
            case "Best performed Developers":
                reportView.bestDeveloper();
                System.out.println("D");
                break;
        }
    }
}
