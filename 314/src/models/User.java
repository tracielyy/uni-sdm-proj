package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import utils.ConnectionUtil;



public class User {
    public enum Role {
        RERPORTER ("Reporter"),
        DEVELOPER ("Developer"),
        TRIAGER("Triager"),
        REVIEWER("Reviewer");
        private final String role;
        
        Role(String role)
        {
            this.role = role;
        }        
    }
    String username; // email
    String password;
    Role role;

    public User(){
        
    }
    public User(String username, String password, Role role){
        this.username = username;
        this.password = password;
        this.role = role;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public void setRole(Role role){
        this.role = role;
    }
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    public Role getRole(){
        return role;
    }

    public ArrayList<User> retrieveUser() {
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        ArrayList<User> uArrayList = new ArrayList<>();
       // String query = "SELECT * FROM user WHERE email = ? and password = ?";
        String query = "SELECT * FROM user";
        
        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement(query);
//            stm.setString(1, username); // first param in query
//            stm.setString(2, password); // second param in query
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                User user = new User(rs.getString("email"),rs.getString("password"),Role.valueOf(rs.getString("role")));
                uArrayList.add(user);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                rs.close();
                stm.close();
                dbCon.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return uArrayList;
    }
}
