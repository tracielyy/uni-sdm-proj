package controllers;

import models.User;
import models.User.Role;


import java.util.ArrayList;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.Main;
import views.LoginView;

public class LoginController {
    private int width = Main.getWidth();
    private int height = Main.getHeight();
    public  String roleName = null;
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
                roleName = userList.get(i).getRole().name();
            }
        }
        if (verify)
        {
            System.out.println("Your role is "+ roleName);
        }
        return verify;
    }
    public String getRoleName(String username){
        for (User u: userList){
            if(u.getUsername().equals(username)){
                roleName =u.getRole().name();
            }
        }
        return roleName;
    }
    
    public void displayLogin(){
        LoginView lv = new LoginView();
        Scene loginView = new Scene(lv.Login(), width, height);
        loginView.getStylesheets().add("css/MainCSS.css");
        Main.getStage().setScene(loginView);
        
        
    }
    

    public  void LogOut() {
        displayLogin();
    }


    
}
