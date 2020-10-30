
package controllers;

import javafx.scene.Scene;
import main.Main;
import views.*;

public class BugInfoController {
    int width = 850;
    int height = 500;
    Scene BugInfoScene;
    BugInfoView bugInfoView = new BugInfoView();
    
    public void displayBugInfo(){
        BugInfoScene = new Scene(bugInfoView.BugInfo(),width, height);
        BugInfoScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugInfoScene);
    }
    
}
