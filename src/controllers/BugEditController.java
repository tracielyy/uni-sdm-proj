package controllers;

import enums.BugStatus;
import enums.Category;
import enums.Classification;
import enums.Priority;
import enums.Role;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import javafx.scene.Scene;
import main.Main;
import entities.BugReport;
import entities.User;
import boundaries.BugEditView;

public class BugEditController
{

    int width = 950;
    int height = 500;

    Scene BugEditScene;
    HashSet bugStatusOpt;

    /* Display Edit View */
    public void displayEditView(BugReport bugReport, User user)
    {
        Role userRole = user.getRole();
        BugEditView editView = new BugEditView();

        switch (userRole)
        {
            case Developer:  // Change Status (Open --> Fixed)
                BugEditScene = new Scene(editView.DeveloperBugEditView(bugReport, user), width, height);
                break;
            case Reviewer: // Change Status (Fixed --> Verified)
                BugEditScene = new Scene(editView.ReviewerBugEditView(bugReport, user), width, height);
                break;
            case Triager: // Change Status (Verified --> Closed, Verified --> Open)
                BugEditScene = new Scene(editView.TriagerBugEditView(bugReport, user), width, height);
                break;
        }

        BugEditScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugEditScene);
    }

    /* Check if Developer is Assigned to the bug */
    public boolean developerAssigned(String assignee)
    {
        User user = new User();
        /* Get Assignee Role */
        Role userRole = user.retrieveRole(assignee);
        if (userRole == Role.Developer)
        {
            System.out.print(userRole);
            return true;
        }
        return false;
    }

    /* Update Bug Information */
    public void saveBugEdit(BugReport bugReport, User user)
    {
        BugReport report = new BugReport();
        BugInfoController bugInfoControl = new BugInfoController();
        /* Any Confirmation Message ? */
        report.updateBugReport(bugReport.getStatus(), bugReport.getAssignee(), bugReport.getProduct(),
                bugReport.getType(), bugReport.getPriority(), bugReport.getDeveloper(), bugReport.getDateClosed(), bugReport.getBugId()); // Call for update
        bugInfoControl.displayBugInfo(bugReport, user);  // Return to bug info

    }

    /* Logic for status option */
    public List<String> statusOpt(User user)
    {
        switch (user.getRole())
        {
            case Developer:
                return developerStatusOpt();
            case Triager:
                return triagerStatusOpt();
            case Reviewer:
                return reviewerStatusOpt();
        }
        return null;
    }

    /* Developer Bug Status Edit View */
    private List<String> developerStatusOpt()
    {
        List<String> statusSet = new ArrayList<>();
        statusSet.add(BugStatus.Open.name());
        statusSet.add(BugStatus.Fixed.name());
        return statusSet;
    }

    /* Triager Bug Status Edit View */
    private List<String> triagerStatusOpt()
    {
        List<String> statusSet = new ArrayList<>();
        statusSet.add(BugStatus.Open.name());
        statusSet.add(BugStatus.Fixed.name());
        statusSet.add(BugStatus.Verified.name());
        statusSet.add(BugStatus.Closed.name());
        return statusSet;
    }

    /* Reviewer Bug Status Edit View */
    private List<String> reviewerStatusOpt()
    {
        List<String> statusSet = new ArrayList<>();
        statusSet.add(BugStatus.Open.name());
        statusSet.add(BugStatus.Fixed.name());
        statusSet.add(BugStatus.Verified.name());
        return statusSet;
    }

    /* Priority ComboBox Option */
    public List<String> priorityOpt()
    {
        List<String> prioritySet = new ArrayList<>();
        for (Priority p : Priority.values())
        {
            prioritySet.add(p.name());
        }
        return prioritySet;
    }

    /* Classification Type ComboBox Option */
    public List<String> classificationOpt()
    {
        List<String> typeSet = new ArrayList<>();
        for (Classification c : Classification.values())
        {
            typeSet.add(c.name());
        }
        return typeSet;
    }

    /* Product Category ComboBox Option */
    public List<String> categoryOpt()
    {
        List<String> productSet = new ArrayList<>();
        for (Category c : Category.values())
        {
            productSet.add(c.name());
        }
        return productSet;
    }

    // List of users roles
    public List<String> userType()
    {
        List<String> userTypeSet = new ArrayList<>();
        for (Role r : Role.values())
        {
            userTypeSet.add(r.name());
        }
        return userTypeSet;
    }

    public BugReport getCurrentReport(int bugId)
    {
        BugReport br = new BugReport();
        return br.retrieveCurrentReport(bugId);
    }

    // Display the list of assignee
    public List<String> getAssigneeList(BugReport bugReport)
    {
        User user = new User();
        ArrayList<User> devList;
        List<String> assigneeList = new ArrayList<>();

        // Will only display whole list of developer if it was not prior assigned
        if (bugReport.getDeveloper() == null || bugReport.getDeveloper().equals(""))
        {
            devList = user.retrieveDeveloper(); // Will be retrieved if developer not found
            /* Add Developer List */
            devList.forEach(u ->
            {
                assigneeList.add("[" + Role.Developer.name() + "] " + u.getUsername());
            });
        } else
        {
            assigneeList.add("[" + Role.Developer.name() + "] " + bugReport.getDeveloper());
        }

        /* Add Reporter */
        assigneeList.add("[" + Role.Reporter.name() + "] " + bugReport.getReporter());

        return assigneeList;
    }

    // Will return current date
    public String getClosedDate()
    {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        Date date = new Date();
        System.out.println(formatter.format(date)); // debug
        return formatter.format(date);
    }

    public boolean deleteBug(String bugId)
    {
        boolean recordDeleted = false;
        BugReport bugReport = new BugReport();

        // call BugReport Entity
        if (bugReport.removeDuplicate(bugId))
        {
            recordDeleted = true;
        }

        return recordDeleted;
    }

}
