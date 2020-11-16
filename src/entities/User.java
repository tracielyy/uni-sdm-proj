package entities;

import enums.Role;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import utils.ConnectionUtil;

public class User {

    private static User currentUser; // current login user
    private String username; // email
    private String password;
    private Role role;
    private int uId;
    //default constructor
    public User() {

    }

    public User(int uId, String username, Role role) {
        this.uId = uId;
        this.username = username;
        this.role = role;
    }

    public User(int uId, String username, String password, Role role) {
        this.uId = uId;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public void setUID(int uId){
        this.uId = uId;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(Role role) {
        this.role = role;
    }
    public int getUID(){
        return uId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        System.out.println("Get Role: " + role);
        return role;
    }

    public void setCurrentUser(User user) {
        System.out.println("Setting current user"); // debug
        currentUser = user;
    }

    public User getCurrentUser() {
        System.out.println("Getting current user"); // debug
        return currentUser;
    }
    
      public Role retrieveRole(String username) {
        System.out.println("Retrieving Role of " + username);
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        Role role = null;
        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement("SELECT role FROM Users WHERE email = ? ");
            stm.setString(1,username);
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                role =Role.valueOf(rs.getString(1));
                System.out.println("Assign Role: "+ role);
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
        return role;
    }
    
      public ArrayList<User> retrieveDeveloper() {
        System.out.print("Retrieving Developer");
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        ArrayList<User> uArrayList = new ArrayList<>();
        String query = "SELECT * FROM Users WHERE role = 'Developer' ";

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement(query);
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                User user = new User(rs.getInt("uId"), rs.getString("email"), Role.valueOf(rs.getString("role")));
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



    public ArrayList<User> retrieveTriager() {
        System.out.print("Retrieving Triager");
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        ArrayList<User> uArrayList = new ArrayList<>();
        String query = "SELECT * FROM Users WHERE role = 'Triager' ";

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement(query);
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                User user = new User(rs.getInt("uId"), rs.getString("email"), Role.valueOf(rs.getString("role")));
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

    public ArrayList<User> retrieveUser() {
        System.out.println("Retrieve user");
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        ArrayList<User> uArrayList = new ArrayList<>();
        String query = "SELECT * FROM Users";

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement(query);
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                User user = new User(rs.getInt("uId"), rs.getString("email"), rs.getString("password"), Role.valueOf(rs.getString("role")));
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
