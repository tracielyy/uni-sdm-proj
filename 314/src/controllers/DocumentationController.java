package controllers;

import javafx.scene.Scene;
import main.Main;
import views.*;

/**
 *
 * @author yanyi
 */
public class DocumentationController {
    DocumentationView documentView = new DocumentationView();
    Scene documentScene;
    
    // display documentation main page
    public void displayDocumentation(){
        documentScene = new Scene(documentView.document(),1000,500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
    
    // display about documentation
    
    // display user guide
    
    // display admin guide
    
}
