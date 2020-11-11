package controllers;

import models.User;
import enums.Role;


import java.util.ArrayList;
import java.util.Set;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import main.Main;
import views.LoginView;

public class LoginController {
    private int width = 500;
    private int height = 300;
    public  Role roleName = null;
    private User currentUser; // create user object
    private ArrayList<User> userList;

    /* Validate User Via Entity Class*/
    public boolean checkCredentials(String username, String password) {
        boolean verify = false;
        User user = new User();
        userList =user.retrieveUser();
        for (int i = 0; i < userList.size();i++)
        {
            String dataUser = userList.get(i).getUsername();
            String dataPassword = userList.get(i).getPassword();
            if(dataUser.equals(username) && dataPassword.equals(password))
            {
                verify = true;
                roleName = userList.get(i).getRole();
                currentUser = new User (userList.get(i).getUsername(), roleName);  
            }
        }
        /* debug */
        if (verify)
        {
            System.out.println("Your role is "+ roleName);
        }
        return verify;
    }
    
    /* Login Page Display */
    public void displayLogin(){
        LoginView lv = new LoginView();
        Scene loginView = new Scene(lv.Login(), width, height);
        loginView.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(loginView);
    }
    
    /*  Validate and Route User to Home Page */
    public void signIn(TextField uNameField, TextField passwordField, Label note){
        String username = uNameField.getText().trim();
        String pw = passwordField.getText().trim();
        HomeController homeControl = new HomeController();
            /* debug input values */
            System.out.println(username);
            System.out.println(pw);

            if (!username.equals("") && !pw.equals("")) { // check for empty fields
                note.setVisible(false);
                if (checkCredentials(username, pw)) {
                    System.out.println("Successfully logged in"); //debug txt
                    homeControl.displayHome(currentUser);
                } else { /* Show error msg */
                    System.out.println("Wrong credential. Fail to login"); // debug txt
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Error");
                    alert.setContentText("Wrong credential entered. Fail to login");
                    alert.show();
                    uNameField.setText("");
                    passwordField.setText("");
                }
            } else {
                System.out.println("Email/Password is left blank");
                note.setVisible(true);

            }
    }
    

    public  void LogOut() {
        displayLogin();
        System.out.println("User logged out");
    }


    
}
