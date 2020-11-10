package controllers;

import enums.*;
import java.util.ArrayList;
import javafx.scene.Scene;
import main.Main;
import models.User;
import views.*;
import java.util.Random;
import javafx.scene.control.*;
import models.BugReport;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BugReportController {

    Scene bugReportScene;
    int width = 980;
    int height = 500;

    User user = new User();
    Random rand = new Random();
    BugReportView bugReportView = new BugReportView();

    /* Select Bug Category */
    public void displayBugReportPage1() {
        bugReportScene = new Scene(bugReportView.bugReport(), width, height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage
    }

    /* Bug Title and Description */
    public void displayBugReportPage2(Category product) {
        bugReportScene = new Scene(bugReportView.bugReport2(product), width, height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage
    }

    /* Validate Bug Information */
    public void submitBug(TextField title, TextArea descriptions, Category product, String radioBtn) {
        BugReport bugReport = new BugReport();
        DashboardController dashControl = new DashboardController();
        String reporter = user.getCurrentUser().getUsername();
        String triager = chooseTriager().getUsername(); // Assignee is also triager
        Classification type = getClassification(radioBtn);
        bugReport.insertBugReport(title.getText(), BugStatus.New.name(), triager, getDate(),
                reporter, triager, descriptions.getText(), product.name(), type);
        dashControl.displayDashboard();

    }

    public Classification getClassification(String radioBtn) {
        if (radioBtn.equals(Classification.Defect.name())) {
            return Classification.Defect;
        } else if (radioBtn.equals(Classification.Task.name())) {
            return Classification.Task;
        } else if (radioBtn.equals(Classification.Enhancement.name())) {
            return Classification.Enhancement;
        }
        return null;
    }

    /* Choose Triager */
    public User chooseTriager() {
        ArrayList<User> triList = user.retrieveTriager();
        int pick = rand.nextInt(triList.size()); // pick developer within the range

        return triList.get(pick);

    }

    /* Get Current Date */
    public String getDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        Date date = new Date();
        System.out.println(formatter.format(date));
        return formatter.format(date);
    }

}
