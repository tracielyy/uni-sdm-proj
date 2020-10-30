/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
