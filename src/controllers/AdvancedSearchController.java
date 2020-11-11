/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;


import enums.Role;
import views.*;
import main.Main;
import models.BugReport;
import javafx.scene.Scene;
import java.util.ArrayList;
import java.util.HashSet;
import models.User;

/**
 *
 * @author yanyi
 */
public class AdvancedSearchController {

    Scene advancedSearchScene;
    AdvancedSearchView advancedSearchView = new AdvancedSearchView();
    private final BugReport bugReport = new BugReport();
    private ArrayList<BugReport> reports = bugReport.retrieveBugReport();
    
    public void displayAdvancedSearch() {
        User user = new User();
        advancedSearchScene = new Scene(advancedSearchView.advSearch(user.getCurrentUser()), 1000, 500);
        advancedSearchScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(advancedSearchScene);
    }

    //have a method that searches the database using what was selected
    public BugReport searchResult(String classification, String status, String products)
    {
        int i = 0;
        String bugId="", title="", priority="", state="", assignee=""; 
        String dateReported="", dateClosed="", product="", type=""; 
        String reporter="", triager="", description="";
        while (i < reports.size())
        {
            if (reports.get(i).getType().equals(classification) && reports.get(i).getStatus().equals(status) && reports.get(i).getProduct().equals(products))
            {
                bugId = reports.get(i).getBugId(); 
                title = reports.get(i).getTitle().getText();
                priority = reports.get(i).getPriority(); 
                state = reports.get(i).getStatus(); 
                assignee = reports.get(i).getAssignee(); 
                dateReported = reports.get(i).getDateReported();
                dateClosed = reports.get(i).getDateClosed(); 
                product = reports.get(i).getProduct(); 
                type = reports.get(i).getType(); 
                reporter = reports.get(i).getReporter(); 
                triager = reports.get(i).getTriager(); 
                description = reports.get(i).getDescription();
                break;
            }
            else
                i++;
        }
        return new BugReport(bugId, title, priority, state, assignee, dateReported, dateClosed, product, type, reporter, triager, description);
    }
    
    //get catagories of bugs from database
    public HashSet getClassificationCategory()
    {
        HashSet<String> classificationSet = new HashSet();
        
        for (int i=1; i < reports.size(); i++)
        {
            classificationSet.add(reports.get(i).getType());
        }        
        return classificationSet;
    }
    public HashSet getStatusCategory()
    {
        HashSet<String> statusSet = new HashSet();
        for (int i=0; i < reports.size(); i++)
        {
            statusSet.add(reports.get(i).getStatus());
        }        
        return statusSet;
    }
    public HashSet getProductCategory()
    {
        HashSet<String> productSet = new HashSet();
        for (int i=0; i < reports.size(); i++)
        {
            productSet.add(reports.get(i).getProduct());
        }        
        return productSet;
    }
}
