package controllers;

import enums.BugStatus;
import enums.Category;
import enums.Classification;
import enums.Role;
import enums.Priority;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import views.*;
import models.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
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
        switch (user.getRole()) {
            case Reporter:
                BugInfoScene = new Scene(bugInfoView.ReporterBugInfo(bugReport, user), width, height);
                break;
            case Triager:
            case Reviewer:
            case Developer:
                BugInfoScene = new Scene(bugInfoView.BugInfo(bugReport, user), width, height);
                break;
        }

        BugInfoScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugInfoScene);
    }

    public int getDuration(String dStart) {
        long timeDiff = 0;
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        try {
            Date current = new Date(); // get current date
            Date start = formatter.parse(dStart);
            Date end = formatter.parse(formatter.format(current));
            timeDiff = end.getTime() - start.getTime();  // in milliseconds
        } catch (ParseException e) {
            e.printStackTrace();
        }

        long daysDiff = TimeUnit.MILLISECONDS.toDays(timeDiff) % 365;

        return (int) daysDiff;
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
