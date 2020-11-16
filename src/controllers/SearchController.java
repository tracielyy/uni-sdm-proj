/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import java.util.ArrayList;
import entities.BugReport;
import entities.User;
import boundaries.SearchView;
import javafx.scene.Scene;
import main.Main;
import javafx.scene.control.Hyperlink;

public class SearchController
{
    private ArrayList<BugReport> searchResults;
    BugReport bugReport = new BugReport();
    
    
    public void displaySearch(User user, String input, String condition){
        SearchView searchView = new SearchView();
        Scene searchScene = new Scene(searchView.displaySearchResult(user, input ,condition));
        searchScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(searchScene);        
    }
    
    public ArrayList<BugReport> getSearchResult(String input, String condition){
        ArrayList<BugReport> bugReports = bugReport.retrieveBugReport();
        searchResults = new ArrayList<>();
        switch(condition)
        {
            case "Bug ID":
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getBugId().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Bug Title":
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getTitle().toString().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Priority": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getPriority().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Bug Status":
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getStatus().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Assignee": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getAssignee().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Date Reported": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getDateReported().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Date Closed": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getDateClosed().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Product": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getProduct().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Type": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getType().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Reporter": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getReporter().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Triager": 
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getTriager().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
            case "Developer":
                for (int i=0; i<bugReports.size(); i++)
                {
                    if (input.equals(bugReports.get(i).getDeveloper().toLowerCase())){
                        searchResults.add(bugReports.get(i));
                        System.out.println (searchResults.size());
                    }
                }
                break;
        }
        return searchResults;
    }
}
