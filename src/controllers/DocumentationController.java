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
    public void displayDocumentGuide()
    {
        documentScene = new Scene(documentView.documentation(),1000,500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
    // display user guide
    public void displayUserGuide()
    {
        documentScene = new Scene(documentView.userGuide(), 1000, 500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
    // display admin guide
    public void displayAdminGuide()
    {
        documentScene = new Scene(documentView.adminGuide(), 1000, 500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
}
