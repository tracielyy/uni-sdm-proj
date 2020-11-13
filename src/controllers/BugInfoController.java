package controllers;

import enums.BugStatus;
import enums.Category;
import enums.Classification;
import enums.Role;
import enums.Priority;
import views.*;
import models.*;
import java.util.ArrayList;
import java.util.HashSet;
import javafx.scene.Scene;
import main.Main;

public class BugInfoController {

    private int width = 900;
    private int height = 500;
    private Scene BugInfoScene;
 

    private ArrayList<String> allComments = new ArrayList<>();

    /* Display Non Editable Information */
    public void displayBugInfo(BugReport bugReport, User user) {
        BugInfoView bugInfoView = new BugInfoView();
        BugInfoScene = new Scene(bugInfoView.BugInfo(bugReport, user), width, height);
        BugInfoScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugInfoScene);
    }



    //not sure how the database will store multiple values for a single column
    //online says is better to have another table for comments and linked to bug report table
    /* not working at the moment */
//    private void getComments(String comments)
//    {
//        String[] split = comments.split(",");
//        for (int i = 0; i < split.length; i++)
//            allComments.add(split[i]);
//    }
//    public void storeNewComment(String s)
//    {
//        allComments.add(s);
//    }    
//    public String displayComments(String comments)
//    {
//        getComments(comments);
//        StringBuilder sb = new StringBuilder();
//        for (int i = 0; i < allComments.size(); i++)
//        {
//            sb.append(allComments.get(i));
//            sb.append("\n");
//        }
//        return sb.toString();
//    }
   
}
