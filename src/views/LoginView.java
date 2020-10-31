package views;

// project library
import controllers.*;
import java.util.HashSet;
import main.Main;

// java library
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.layout.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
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
    

    // return Login UI
    public GridPane Login() {
        // create controller object
            HomeController hc = new HomeController();
        LoginController loginControl = new LoginController(); 
        
        String checkUser, checkPassword;
        gp = Main.mainGrid(); // create default grid

        

        // Icon and Logo
        String ic = "icons/BugAppLogo.PNG"; // change to group logo
        icon = new Image(ic); // App Icon
        grpLogo = new ImageView(new Image(ic,
                150, 80, false, false)); // place image in image view
        HBox hLogo = new HBox();
        hLogo.getChildren().add(grpLogo);
        hLogo.setAlignment(Pos.CENTER);


        login = new Label("Login");
        login.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 30));

        // Row 1: email
        Username = new Label("Email:");
        Username.setFont(Font.font("Comic Sans MS", 18));
        uNameField = new TextField();
        uNameField.setPromptText("you@example.com"); // set placeholders
        Username.setAlignment(Pos.CENTER_RIGHT);
        HBox row1 = new HBox(2);
        row1.getChildren().addAll(Username, uNameField);
        row1.setSpacing(15.0);
        row1.setAlignment(Pos.CENTER_RIGHT);

        // Row 2: password
        Password = new Label("Password:");
        Password.setFont(Font.font("Comic Sans MS", 18));
        passwordField = new PasswordField();
        passwordField.setPromptText("Enter password"); // set placeholders        
        HBox row2 = new HBox(2);
        row2.getChildren().addAll(Password, passwordField);
        row2.setAlignment(Pos.CENTER_RIGHT);
        row2.setSpacing(15.0);

        // Sign in Btn
        SignIn = new Button("Sign-In");
        
        // Note Label
        note = new Label("Email/Password is left blank");
        note.setTextFill(Color.RED);
        note.setVisible(false);
        HBox row3 = new HBox();
        row3.getChildren().add(note);
        row3.setAlignment(Pos.CENTER);

        EventHandler<ActionEvent> signInHandler = (ActionEvent e) -> {
            String user = uNameField.getText().trim();
            String pw = passwordField.getText().trim();

            /* debug input values */
            System.out.println(user);
            System.out.println(pw);

            if (!user.equals("") && !pw.equals("")) { // check for empty fields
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
        };
        SignIn.addEventFilter(ActionEvent.ACTION, signInHandler);
        

        gp.add(hLogo, 0, 0, 3, 1); // grp icon at top
        gp.add(row1, 0, 1, 2, 1);
        gp.add(row2, 0,2,2,1);
        gp.add(SignIn, 2, 2);
        gp.add(row3, 0, 3, 3, 1);
        gp.setAlignment(Pos.CENTER);
//        gp.setGridLinesVisible(true);

        return gp;
    }

 

}
