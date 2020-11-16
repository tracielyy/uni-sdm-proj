/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import boundaries.DocumentationView;
import javafx.scene.Scene;
import main.Main;
import entities.User;

/**
 *
 * @author yanyi
 */
public class DocumentationController {
    DocumentationView documentView = new DocumentationView();
    Scene documentScene;
    
    // display documentation main page
    public void displayDocumentation(User user){
        documentScene = new Scene(documentView.document(user),1000,500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
    
    // display about documentation
    public void displayDocumentGuide(User user)
    {
        documentScene = new Scene(documentView.documentation(user),1000,500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
    // display user guide
    public void displayUserGuide(User user)
    {
        documentScene = new Scene(documentView.userGuide(user), 1000, 500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
    // display admin guide
    public void displayAdminGuide(User user)
    {
        documentScene = new Scene(documentView.adminGuide(user), 1000, 500);
        documentScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(documentScene);
    }
}
