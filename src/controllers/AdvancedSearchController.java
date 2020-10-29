/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import views.*;

import javafx.scene.Scene;
import main.Main;

/**
 *
 * @author yanyi
 */
public class AdvancedSearchController {

    Scene advancedSearchScene;
    AdvancedSearchView advancedSearchView = new AdvancedSearchView();

    public void displayAdvancedSearch() {
        advancedSearchScene = new Scene(advancedSearchView.advSearch(), 1000, 500);
        advancedSearchScene.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(advancedSearchScene);
    }

}
