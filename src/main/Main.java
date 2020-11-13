package main;

import controllers.LoginController;
import views.*;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.geometry.*;

public class Main extends Application {

    private Image icon;
    private static Stage window;
    static Scene home;
    static Scene login;
    static Scene dashboard;
    static Scene documentation;
    static Scene advSearch;
    static Scene bugReport1;
    static Scene bugReport2;

    private static int width = 1000;
    private static int height = 500;

    /* might change to anchorpane */
    public static GridPane mainGrid() // set default grid properties
    {
        GridPane gp = new GridPane();
        gp.setId("pane"); // background color in css
        gp.setPadding(new Insets(20)); // padding at the sides
        gp.setVgap(30); // vertical gap between each element
        gp.setHgap(20); // horizontal gap between each element

        return gp;

    }
    //accessors
    public static Stage getStage(){
        return window;
    }
    public static int getWidth(){
        return width;
    }
    public static int getHeight(){
        return height;
    }

    @Override
    public void start(Stage primaryStage) {
        window = primaryStage;
        String ic = "icons/BugAppFavicon.png";
        icon = new Image(ic); // App Icon

        LoginController lc = new LoginController();
        lc.displayLogin();

        
        window.getIcons().add(icon); // set app icon
        window.setTitle("1Sem4K Bug App"); // app title
        window.setMaximized(false);  // set full screen (true)
        window.show();

    }

    public static void main(String[] args) {
        launch(args);
    }

}
