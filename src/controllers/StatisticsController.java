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
import java.io.BufferedWriter;
import java.io.FileWriter;



public class StatisticsController
{
    public void displayReport(User user)
    {
        StatisticsView reportView = new StatisticsView();
        Scene reportScene = new Scene(reportView.displayReport(user), 900, 500);
        reportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(reportScene);
    }

    public ArrayList getStats(String query){
        BugReport bugReport = new BugReport();
        return bugReport.getStats(query);
    }
    
    public String setStr(String s){
        StringBuilder sb = new StringBuilder();
        
        sb.append(s);
        sb.append(",");
        
        return sb.toString();
    }
    
    public boolean storeData(String str){
        boolean isError = false;
        try {
            FileWriter fstream = new FileWriter("Reports.csv", true);
            BufferedWriter out = new BufferedWriter(fstream);
            out.write(str);            
            out.flush();
            out.close();
            System.out.println("Reports.csv written to disk");
        } catch (Exception ex) {            
            System.out.println("Error in writing file to disk");
            isError = true;
        }
        return !isError;
    }
}
