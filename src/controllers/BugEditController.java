/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import enums.BugStatus;
import enums.Category;
import enums.Classification;
import enums.Priority;
import enums.Role;
import java.util.HashSet;
import javafx.scene.Scene;
import main.Main;
import models.BugReport;
import models.User;
import views.BugEditView;

/**
 *
 * @author yanyi
 */
public class BugEditController {

    int width = 900;
    int height = 500;

    Scene BugEditScene;
    HashSet bugStatusOpt;

    /* Display Edit View */
    public void displayEditView(BugReport bugReport, User user) {
        Role userRole = user.getRole();
        BugEditView editView = new BugEditView();

        switch (userRole) {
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

    /* Priority ComboBox Option */
    public HashSet priorityOpt() {
        HashSet<String> prioritySet = new HashSet();
        for (Priority p : Priority.values()) {
            prioritySet.add(p.name());
        }
        return prioritySet;
    }

    /* Classification Type ComboBox Option */
    public HashSet classificationOpt() {
        HashSet<String> typeSet = new HashSet();
        for (Classification c : Classification.values()) {
            typeSet.add(c.name());
        }
        return typeSet;
    }

    /* Product Category ComboBox Option */
    public HashSet categoryOpt() {
        HashSet<String> productSet = new HashSet();
        for (Category c : Category.values()) {
            productSet.add(c.name());
        }
        return productSet;
    }

}
