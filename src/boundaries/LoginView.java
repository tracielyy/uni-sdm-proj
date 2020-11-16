package boundaries;

// project library
import controllers.*;
import java.util.HashSet;
import java.util.Set;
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
import javafx.scene.input.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class LoginView {

    private Button SignIn;
    private Label Username;
    private Label Password;
    private static TextField uNameField;
    private static PasswordField passwordField;
    private ImageView grpLogo;
    private Label note;
    private ScrollBar scroll;
    private Hyperlink[] nav;
    private final HBox row1 = new HBox(2);
    private final HBox row2 = new HBox(2);
    private final HBox row3 = new HBox(2);
    private final HBox hLogo = new HBox();

    private GridPane gp;

    public void displayRow1() {
        // Row 1: email
        Username = new Label("Email:");
        Username.setFont(Font.font("Comic Sans MS", 18));
        Username.setMinSize(Label.USE_PREF_SIZE, Label.USE_PREF_SIZE); // prevent txt bcome ellipsis
        uNameField = new TextField();
        uNameField.setPromptText("you@example.com"); // set placeholders
        uNameField.setMinSize(TextField.USE_PREF_SIZE, TextField.USE_PREF_SIZE); // prevent txt bcome ellipsis
        Username.setAlignment(Pos.CENTER_RIGHT);

        row1.getChildren().addAll(Username, uNameField);
        row1.setSpacing(15.0);
        row1.setAlignment(Pos.CENTER_RIGHT);
    }

    public void displayRow2() {
        // Row 2: password
        Password = new Label("Password:");
        Password.setMinSize(Label.USE_PREF_SIZE, Label.USE_PREF_SIZE); // prevent txt bcome ellipsis
        Password.setFont(Font.font("Comic Sans MS", 18));
        passwordField = new PasswordField();
        passwordField.setPromptText("Enter password"); // set placeholders        
        passwordField.setMinSize(TextField.USE_PREF_SIZE, TextField.USE_PREF_SIZE); // prevent txt bcome ellipsis

        row2.getChildren().addAll(Password, passwordField);
        row2.setAlignment(Pos.CENTER_RIGHT);
        row2.setSpacing(15.0);

        // Sign in Btn
        SignIn = new Button("Sign-In");
    }

    public void loginEventHandlers() {
        // create controller object
        HomeController hc = new HomeController();
        LoginController loginControl = new LoginController();
        // event handlers
        EventHandler<KeyEvent> enterHandler = (KeyEvent k) -> {
            if (k.getCode().equals(KeyCode.ENTER)) {
                loginControl.signIn(uNameField, passwordField, note);
            }
        };

        EventHandler<ActionEvent> signInHandler = (ActionEvent e) -> {
            loginControl.signIn(uNameField, passwordField, note);
        };

        // register eventfilters
        SignIn.addEventFilter(ActionEvent.ACTION, signInHandler);
        SignIn.addEventFilter(KeyEvent.KEY_RELEASED, enterHandler);
        uNameField.addEventFilter(KeyEvent.KEY_RELEASED, enterHandler);
        passwordField.addEventFilter(KeyEvent.KEY_RELEASED, enterHandler);

    }

    public void displayIconLogo() {
        // Icon and Logo
        String ic = "icons/BugAppLogo.PNG"; // change to group logo
        grpLogo = new ImageView(new Image(ic,
                150, 80, false, false)); // place image in image view

        hLogo.getChildren().add(grpLogo);
        hLogo.setAlignment(Pos.CENTER);
    }

    public void displayRow3() {
        // Note Label
        note = new Label("Email/Password is left blank");
        note.setTextFill(Color.RED);
        note.setVisible(false);
        row3.getChildren().add(note);
        row3.setAlignment(Pos.CENTER);
    }

    // return Login UI
    public ScrollPane Login() {
        gp = Main.mainGrid(); // create default grid

        displayIconLogo();
        displayRow1(); // username
        displayRow2(); // password and signin btn
        displayRow3(); // label

        loginEventHandlers();

        /* Add to gridpane */
        gp.add(hLogo, 0, 0, 3, 1); // grp icon at top
        gp.add(row1, 0, 1, 2, 1);
        gp.add(row2, 0, 2, 2, 1);
        gp.add(SignIn, 2, 2);
        gp.add(row3, 0, 3, 3, 1);
        gp.setAlignment(Pos.CENTER);
//        gp.setGridLinesVisible(true);

        /* Add to scrollpane */
        ScrollPane scroll = new ScrollPane();
        scroll.setContent(gp);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scroll;
    }

}
