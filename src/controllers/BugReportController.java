package controllers;

import boundaries.BugReportView;
import entities.User;
import entities.BugReport;
import enums.*;
import main.Main;
import javafx.scene.Scene;
import javafx.scene.control.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.ArrayList;

public class BugReportController {

    Scene bugReportScene;
    int width = 980;
    int height = 500;

    User bugUser = new User();
    Random rand = new Random();
    BugReportView bugReportView = new BugReportView();

    /* Select Bug Category */
    public void displayBugReportPage1(User user) {
        bugReportScene = new Scene(bugReportView.bugReport(user), width, height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage
    }

    /* Bug Title and Description */
    public void displayBugReportPage2(Category product, User user) {
        bugReportScene = new Scene(bugReportView.bugReport2(product, user), width, height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage
    }

    /* Validate Bug Information */
    public void submitBug(TextField title, TextArea descriptions, Category product, String radioBtn, User user) {
        BugReport bugReport = new BugReport();
        DashboardController dashControl = new DashboardController();
        String reporter = user.getUsername();
        String triager = chooseTriager().getUsername(); // Assignee is also triager
        Classification type = getClassification(radioBtn);
        bugReport.insertBugReport(title.getText(), BugStatus.New.name(), triager, getDate(),
                reporter, triager, descriptions.getText(), product.name(), type);
        dashControl.displayDashboard(user);

    }

    /* Compare and return enum classification */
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
        ArrayList<User> triList = bugUser.retrieveTriager();
        if (!triList.isEmpty()) {
            int pick = rand.nextInt(triList.size()); // pick developer within the range
            return triList.get(pick);
        }
        return null;
    }

    /* Get Current Date */
    public String getDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        Date date = new Date();
        System.out.println(formatter.format(date)); // debug
        return formatter.format(date);
    }

}
