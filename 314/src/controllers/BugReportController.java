package controllers;

import javafx.scene.Scene;
import main.Main;
import views.*;

/**
 *
 * @author yanyi
 */
public class BugReportController {
    Scene bugReportScene;

    BugReportView bugReportView = new BugReportView();

    public void displayBugReportPage1() {
        bugReportScene = new Scene(bugReportView.bugReport());
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage

    }
        public void displayBugReportPage2() {
        bugReportScene = new Scene(bugReportView.bugReport2());
        bugReportScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(bugReportScene); // get main stage and set homepage

    }

}
