package controllers;

import models.User;
import enums.Role;


import java.util.ArrayList;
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
    private final User user = new User(); // create user object
    private ArrayList<User> userList;

    
    public boolean checkCredentials(String username, String password) {
        boolean verify = false;
        userList =user.retrieveUser();
        for (int i = 0; i < userList.size();i++)
        {
            String dataUser = userList.get(i).getUsername();
            String dataPassword = userList.get(i).getPassword();
            if(dataUser.equals(username) && dataPassword.equals(password))
            {
                verify = true;
                roleName = userList.get(i).getRole();
                user.setCurrentUser(new User(dataUser, roleName));
                
            }
        }
        if (verify)
        {
            System.out.println("Your role is "+ roleName);
        }
        return verify;
    }
    public Role getRoleName(){
        
        return roleName;
    }
    
    public void displayLogin(){
        LoginView lv = new LoginView();
        Scene loginView = new Scene(lv.Login(), width, height);
        loginView.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(loginView);
        
        
    }
    
    
    public void signIn(TextField uNameField, TextField passwordField, Label note){
        String user = uNameField.getText().trim();
        String pw = passwordField.getText().trim();
        HomeController homeControl = new HomeController();
            /* debug input values */
            System.out.println(user);
            System.out.println(pw);

            if (!user.equals("") && !pw.equals("")) { // check for empty fields
                note.setVisible(false);
                if (checkCredentials(user, pw)) {
//		    move to home
                    System.out.println("Successfully logged in"); //debug txt
                    homeControl.displayHome();
//		    show bug reported by user list
//		    show bug assigned to user list
                } else {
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
    }


    
}
