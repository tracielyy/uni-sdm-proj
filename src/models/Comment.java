/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import enums.Role;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import utils.ConnectionUtil;

/**
 *
 * @author yanyi
 */
public class Comment {

    private int cId;
    private int uId;
    private int bugId;
    private String remarks;

    /* Default Constructor */
    public Comment() {
    }

    /* Constructor */
    public Comment(int cId, int uId, int bugId, String remarks) {
        this.cId = cId;
        this.uId = uId;
        this.bugId = bugId;
        this.remarks = remarks;
    }

    /* Accessors */
    public int getCommentID() {
        return cId;
    }

    public int getUserID() {
        return uId;
    }

    public int getBugID() {
        return bugId;
    }

    public String getRemarks() {
        return remarks;
    }

    /* Mutators */
    public void setCommentID(int cId) {
        this.cId = cId;
    }

    public void setUserID(int uId) {
        this.uId = uId;
    }

    public void setBugID(int bugId) {
        this.bugId = bugId;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    /* Retrieve List of Comments */
    public ArrayList<Comment> retrieveComment(int bugId) {
        ArrayList<Comment> commentList = new ArrayList<>();
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            String query = "SELECT * FROM Comments WHERE bugId = '?' ";
            stm = dbCon.prepareStatement(query);
            stm.setInt(1, bugId); // Assign value input param

            rs = stm.executeQuery(); // Get result 
            while (rs.next()) // Cursor pointer
            {
                Comment comment = new Comment(rs.getInt("cId"), rs.getInt("uId"),
                        rs.getInt("bugId"), rs.getString("remarks"));
                commentList.add(comment);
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
        return commentList;
    }
    public void insertComments(Comment comment){
                Connection dbCon = null;
        PreparedStatement stm = null;

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            /* 6 insert elements */
            stm = dbCon.prepareStatement("INSERT INTO Comments(uId,bugId,remarks) "
                    + "VALUES(?,?,?)");
            stm.setInt(1, comment.getUserID());
            stm.setInt(2, comment.getBugID());
            stm.setString(3, comment.getRemarks());
            stm.executeUpdate(); // insert value to database

        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                stm.close();
                dbCon.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    
}
