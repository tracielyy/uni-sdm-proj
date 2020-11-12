package controllers;

import enums.BugStatus;
import enums.Role;
import views.*;
import models.*;
import java.util.ArrayList;
import java.util.HashSet;
import javafx.scene.Scene;
import main.Main;

public class BugInfoController {

    int width = 900;
    int height = 500;
    Scene BugInfoScene;
    Scene BugEditScene;
    HashSet bugStatusOpt;

    private ArrayList<String> allComments = new ArrayList<>();

    /* Display Non Editable Information */
    public void displayBugInfo(BugReport bugReport, User user) {
        BugInfoView bugInfoView = new BugInfoView();
        BugInfoScene = new Scene(bugInfoView.BugInfo(bugReport, user), width, height);
        BugInfoScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugInfoScene);
    }

    /* Display Edit View */
    public void displayEditView(BugReport bugReport, User user) {
        Role userRole = user.getRole();
        BugInfoView infoView = new BugInfoView();

        switch (userRole) {
            case Developer:  // Change Status (Open --> Fixed)
                bugStatusOpt = developerStatusOpt();
                break;
            case Reviewer: // Change Status (Fixed --> Verified)
                bugStatusOpt = reviewerStatusOpt();
                break;
            case Triager: // Change Status (Verified --> Closed, Verified --> Open)
                bugStatusOpt = triagerStatusOpt();
                break;
        }
        BugEditScene = new Scene(infoView.BugEditView(bugReport, user, bugStatusOpt), width, height);
        BugEditScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugEditScene);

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
    /* Non Edit Status */
    public HashSet statusOption() {
        HashSet<String> statusSet = new HashSet();
        for (BugStatus b : BugStatus.values()) {
            statusSet.add(b.name());
        }
        return statusSet;
    }

    /* Developer Bug Status Edit View */
    public HashSet developerStatusOpt() {
        HashSet<String> statusSet = new HashSet();
        statusSet.add(BugStatus.Open.name());
        statusSet.add(BugStatus.Fixed.name());
        return statusSet;
    }

    /* Triager Bug Status Edit View */
    public HashSet triagerStatusOpt() {
        HashSet<String> statusSet = new HashSet();
        statusSet.add(BugStatus.Open.name());
        statusSet.add(BugStatus.Fixed.name());
        statusSet.add(BugStatus.Verified.name());
        statusSet.add(BugStatus.Closed.name());
        return statusSet;
    }

    /* Reviewer Bug Status Edit View */
    public HashSet reviewerStatusOpt() {
        HashSet<String> statusSet = new HashSet();
        statusSet.add(BugStatus.Open.name());
        statusSet.add(BugStatus.Fixed.name());
        statusSet.add(BugStatus.Verified.name());
        return statusSet;
    }
}
