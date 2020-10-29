package views;

// project library
import controllers.*;
import main.Main;

// java library
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.layout.GridPane;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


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
    HomeController hc = new HomeController();
    LoginController lc = new LoginController();
    

    // return Login UI
    public GridPane Login() {
        LoginController loginControl = new LoginController(); // create controller object
        String checkUser, checkPassword;
        gp = Main.mainGrid(); // create default grid
        // Icon and Logo
        String ic = "icons/MilkyMoon.jpg"; // change to group logo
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
        note = new Label("Email/Password is left blank");
        note.setTextFill(Color.RED);
        note.setVisible(false);

        EventHandler<ActionEvent> signInHandler = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                String user = uNameField.getText().trim();
                String pw = passwordField.getText().trim();    
               
                /* debug input values */
                System.out.println(user);
                System.out.println(pw);
                
                if (!user.equals("")&& !pw.equals("")) { // check for empty fields
                    note.setVisible(false);
                    if (loginControl.checkCredentials(user, pw)) {
//		    move to home
                        System.out.println("Successfully logged in"); //debug txt
                        hc.displayHome();
//		    show bug reported by user list
//		    show bug assigned to user list 
                    } else {
                        System.out.println("Wrong credential. Fail to login"); // debug txt
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Error");
                        alert.setContentText("Error logging in system");
                        alert.show();
                        uNameField.setText("");
                        passwordField.setText("");
                    }
                } else {
                    System.out.println("Email/Password is left blank");
                    note.setVisible(true);
                    
                }

            }
        };
        SignIn.addEventFilter(ActionEvent.ACTION, signInHandler);


        gp.add(grpLogo, 0, 0); // grp icon at top left hand corner
        gp.add(login, 2, 1);
        gp.add(Username, 1, 2);
        gp.add(uNameField, 2, 2);
        gp.add(Password, 1, 3);
        gp.add(passwordField, 2, 3);
        gp.add(SignIn, 3, 3);
        gp.add(note,1,4);
        
        return gp;
    }

 

}
