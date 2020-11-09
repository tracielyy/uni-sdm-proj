package controllers;

import javafx.scene.Scene;
import main.Main;
import views.*;

public class BugReportController {

    Scene bugReportScene;
    int width = 980;
    int height = 500;

    BugReportView bugReportView = new BugReportView();

    /* Select Bug Category */
    public void displayBugReportPage1() {
        bugReportScene = new Scene(bugReportView.bugReport(), width, height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage
    }

    /* Bug Title and Description */
    public void displayBugReportPage2() {
        bugReportScene = new Scene(bugReportView.bugReport2(), width, height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage
    }
    
    /* Validate Bug Information */
    public void submitBug(){
        
    }

}
