
package controllers;

import java.util.ArrayList;
import javafx.scene.Scene;
import main.Main;
import views.*;

public class BugInfoController {
    int width = 850;
    int height = 500;
    Scene BugInfoScene;
    BugInfoView bugInfoView = new BugInfoView();
    private ArrayList<String> allComments;
    
    public void displayBugInfo(){
        BugInfoScene = new Scene(bugInfoView.BugInfo(),width, height);
        BugInfoScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(BugInfoScene);
    }
    private void getComments()
    {
        allComments = new ArrayList<>();
        allComments.add("Hi");
        allComments.add("Hello");
    }
    public void storeNewComment(String s)
    {
        allComments.add(s);
    }    
    public String displayComments()
    {
        getComments();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < allComments.size(); i++)
        {
            sb.append(allComments.get(i));
            sb.append("\n");
        }
        return sb.toString();
    }
}
