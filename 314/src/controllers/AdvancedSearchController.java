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
