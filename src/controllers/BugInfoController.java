package controllers;

import boundaries.BugInfoView;
import entities.Attachment;
import entities.User;
import entities.BugReport;
import entities.Comment;
import enums.BugStatus;
import enums.Category;
import enums.Classification;
import enums.Role;
import enums.Priority;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import javafx.scene.Scene;
import main.Main;

public class BugInfoController {

    private int width = 900;
    private int height = 500;
    private Scene BugInfoScene;

    /* Display Non Editable Information */
    public void displayBugInfo(BugReport bugReport, User user) {
        BugInfoView bugInfoView = new BugInfoView();
        switch (user.getRole()) {
            case Reporter:
                BugInfoScene = new Scene(bugInfoView.ReporterBugInfo(bugReport, user), width, height);
                break;
            case Triager:
                BugInfoScene = new Scene(bugInfoView.TriagerBugInfo(bugReport, user), width, height);
                break;
            case Reviewer:
                BugInfoScene = new Scene(bugInfoView.ReviewerBugInfo(bugReport, user), width, height);
                break;
            case Developer:
                BugInfoScene = new Scene(bugInfoView.DeveloperBugInfo(bugReport, user), width, height);
                break;
        }

        BugInfoScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugInfoScene);
    }

    public String getDuration(String dStart) {
        String output;

        long timeDiff = 0;
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date current = new Date(); // get current date
            Date start = formatter.parse(dStart);
            Date end = formatter.parse(formatter.format(current));
            timeDiff = end.getTime() - start.getTime();  // in milliseconds
            /* Days working but not hours and mins due to the way it is stored */
            int duration;
            long yearsDiff = TimeUnit.MILLISECONDS.toDays(timeDiff) / 365l;
            long daysDiff = TimeUnit.MILLISECONDS.toDays(timeDiff) % 365;
            long hoursDiff = TimeUnit.MILLISECONDS.toHours(timeDiff) % 24;
            long minsDiff = TimeUnit.MILLISECONDS.toMinutes(timeDiff) % 60;

            if (yearsDiff >= 1) {
                duration = (int) yearsDiff;
                output = duration + " year(s) ago";
            } else if (daysDiff >= 1) {
                duration = (int) daysDiff;
                output = duration + " day(s) ago";
            } else if (hoursDiff >= 1) {
//            duration = (int) hoursDiff;
//            output = duration + " hour(s)";
                output = "today";
            } else {
//            duration = (int) minsDiff;
//            output = duration + " min(s)";
                output = "today";
            }

        } catch (ParseException e) {
            output ="";
        }

        return output;
    }

    public void uploadFile(Attachment a) {
        a.insertAttachment(a);
    }

    public ArrayList<Attachment> getAttachmentList(BugReport bugReport) {
        Attachment a = new Attachment();
        ArrayList<Attachment> attachList = a.getBugAttachment(Integer.valueOf(bugReport.getBugId()));
        return attachList;
    }

    /* Get Comments related to the bug report */
    public ArrayList<Comment> getComments(BugReport bugReport) {
        Comment comment = new Comment();
        ArrayList<Comment> commentList = comment.retrieveComment(Integer.parseInt(bugReport.getBugId()));
        return commentList;
    }

    /* Add Comments */
    public boolean addComments(Comment bugComment) {
        boolean action = bugComment.insertComments(bugComment);
        return action;
    }

    /* Get Role of the user */
    public Role getUserRole(String username) {
        User user = new User();
        return user.retrieveRole(username);
    }

}
