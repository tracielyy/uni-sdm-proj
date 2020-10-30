
package controllers;

import javafx.scene.Scene;
import main.Main;
import views.*;

public class BugReportController {
    Scene bugReportScene;
    int width = 850;
    int height = 500;

    BugReportView bugReportView = new BugReportView();

    public void displayBugReportPage1() {
        bugReportScene = new Scene(bugReportView.bugReport(),width,height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage

    }
        public void displayBugReportPage2() {
        bugReportScene = new Scene(bugReportView.bugReport2(), width, height);
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage

    }

}
