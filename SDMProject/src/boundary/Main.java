package boundary;

import view.AdvancedSearchView;
import view.Dashboard;
import view.BugReportView;
import view.DocumentationView;
import view.LoginView;
import view.HomeView;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.geometry.*;


public class Main extends Application {
    private Image icon;
    static Stage window;
    static Scene home;
    static Scene login;
    static Scene dashboard;
    static Scene documentation;
    static Scene advSearch;
    static Scene bugReport1;
    static Scene bugReport2;
    
    int width = 1000;
    int height = 500;


    public static GridPane mainGrid() // set default grid properties
    {
        GridPane gp = new GridPane();
        gp.setPadding(new Insets(20)); // padding at the sides
        gp.setVgap(30); // vertical gap between each element
        gp.setHgap(20); // horizontal gap between each element

        return gp;

    }
    void loadUI()
    {
        // Home UI
        HomeView hv = new HomeView();
        home = new Scene(hv.Home(),width,height);

        // Login UI
        LoginView lv = new LoginView();
        login = new Scene(lv.Login(),width, height);

        // Dashboard UI
        Dashboard dash = new Dashboard();
        dashboard = new Scene(dash.reviewerDashboard(), width, height);

	//documentation UI
	DocumentationView doc = new DocumentationView();
	documentation = new Scene(doc.document(), width, height);
	
	//advanced search UI
	AdvancedSearchView advS = new AdvancedSearchView();
	advSearch = new Scene(advS.advSearch(), width, height);
	
	// Report UI
	BugReportView reportBug = new BugReportView();
	bugReport1 = new Scene(reportBug.bugReport(), width, height);
	
	bugReport2 = new Scene(reportBug.bugReport2(), width, height);
	
        // Bug Info UI
    }

    @Override
    public void start(Stage primaryStage)
    {
        window = primaryStage;
        String ic = "/icons/MilkyMoon.jpg";
        icon = new Image(ic); // App Icon

        loadUI(); // create UI objects

        displayLogin(); // default show home page
        window.getIcons().add(icon); // set app icon
        window.setTitle("1Sem4K Bug App"); // app title
        window.setMaximized(false);  // set full screen (true)
        window.show();

    }

    public static void displayHome(){
        home.getStylesheets().add("/CSS/MainCSS.css");
        window.setScene(home);

    }
    public static void displayLogin(){
        login.getStylesheets().add("/CSS/MainCSS.css");
        window.setScene(login);
    }

    public static void displayDashboard(){
        dashboard.getStylesheets().add("/CSS/MainCSS.css");
        window.setScene(dashboard);
    }
    
    public static void displayDocumentation(){
	documentation.getStylesheets().add("/CSS/MainCSS.css");
        window.setScene(documentation);
    }

    public static void displayAdvSearch()
    {
	advSearch.getStylesheets().add("/CSS/MainCSS.css");
	window.setScene(advSearch);
    }

    public static void displayBugReportPage1()
    {
	bugReport1.getStylesheets().add("/CSS/MainCSS.css");
	window.setScene(bugReport1);
    }
    public static void displayBugReportPage2()
    {
	bugReport2.getStylesheets().add("/CSS/MainCSS.css");
	window.setScene(bugReport2);
    }
    public static void main(String[] args) {
        launch(args);
    }

//trying to see if you can see the changes
}
