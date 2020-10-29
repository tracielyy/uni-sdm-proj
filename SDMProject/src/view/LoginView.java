package view;

import boundary.Main;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.layout.GridPane;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import java.sql.*;

public class LoginView {

    private Button SignIn;
    private Label Username;
    private Label Password;
    private static TextField uNameField;
    private static PasswordField passwordField;
    private Image icon;
    private ImageView grpLogo;
    private Label note;
    private Label login;
    private ScrollBar scroll;
    private Hyperlink[] nav;
    GridPane gp;    
    
    // return Login UI
    public GridPane Login() {
	String checkUser, checkPassword;
        gp = Main.mainGrid(); // create default grid
        // Icon and Logo
        String ic = "/icons/MilkyMoon.jpg"; // change to group logo
        icon = new Image(ic); // App Icon
        grpLogo = new ImageView(new Image(ic,
                100, 100, false, false)); // place image in image view

        login = new Label("Login");
        login.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));

        Username = new Label("Email:");
        Username.setFont(Font.font("Comic Sans MS", 18));
        uNameField = new TextField();
        uNameField.setPromptText("you@example.com"); // set placeholders

        Password = new Label("Password:");
        Password.setFont(Font.font("Comic Sans MS", 18));
        passwordField = new PasswordField();
        passwordField.setPromptText("Enter password"); // set placeholders        

        SignIn = new Button("Sign-In");
	
	EventHandler<ActionEvent> eventHandler = new EventHandler<ActionEvent>() 
	{
	    @Override
	    public void handle(ActionEvent e)
	    {
		String user = uNameField.getText().toString();
		String pw = passwordField.getText().toString(); 		
		Main.displayHome();		
		/*if (checkCredentials(user, pw))
		{
		    //after verification, store user details as a user object
		    //move to home
		    Main.displayHome();
		    //show bug reported by user list
		    //show bug assigned to user list 
		}
		else
		{
		    Alert alert = new Alert(Alert.AlertType.INFORMATION);
		    alert.setTitle("Error");
		    alert.setContentText("Error in login system");
		    alert.show();
		    Main.displayLogin();
		    uNameField.setText("");
		    passwordField.setText("");
		}*/
	    }
	};
	SignIn.addEventFilter(ActionEvent.ACTION, eventHandler);

        gp.add(grpLogo, 0, 0); // grp icon at top left hand corner
        gp.add(login, 2, 1);
        gp.add(Username, 1, 2);
        gp.add(uNameField, 2, 2);
        gp.add(Password, 1, 3);
        gp.add(passwordField, 2, 3);
        gp.add(SignIn, 3, 3);

        return gp;
    }
    
    //this should be in controller
    private boolean checkCredentials (String username, String password)
    {
	String sqlUser = "root", sqlPw = "Shijie@1996";
	String dbURL = "jdbc:mysql://localhost:3306/SDMProject";
	Connection dbCon = null;
	PreparedStatement stm = null;
	ResultSet rs = null;
	String query = "SELECT * FROM user WHERE email = ? and password = ?";
	boolean verify = false;
	
	//try connecting to database
	try
	{
	    dbCon = DriverManager.getConnection(dbURL, sqlUser, sqlPw);
	    stm = dbCon.prepareStatement(query);
	    stm.setString(1, username);
	    stm.setString(2, password);
	    rs = stm.executeQuery();
	    verify = rs.next();
	}
	catch (SQLException ex)
	{
	   ex.printStackTrace();
	}
	finally
	{
	    try
	    {
		rs.close();
		stm.close();
		dbCon.close();
	    }
	    catch (SQLException ex)
	    {
	       ex.printStackTrace();
	    }
	}
	return verify;
    }
    
    public static void LogOut()
    {
	uNameField.setText("");
	passwordField.setText("");
	Main.displayLogin();
    }
}
