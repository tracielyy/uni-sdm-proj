/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;

import enums.Role;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Stack;
import utils.ConnectionUtil;

/**
 *
 * @author yanyi
 */
public class Comment {

    private int cId;
    private String username;
    private int bugId;
    private String remarks;

    /* Default Constructor */
    public Comment() {
    }

    /* Constructor */
    public Comment(String username, int bugId, String remarks) {
        this.username = username;
        this.bugId = bugId;
        this.remarks = remarks;
    }

    public Comment(int cId, String username, int bugId, String remarks) {
        this.cId = cId;
        this.username = username;
        this.bugId = bugId;
        this.remarks = remarks;
    }

    /* Constructor */
    public Comment(Comment c, int cId) {
        this(c.username, c.bugId, c.remarks);
        this.cId = cId;
    }

    /* Copy Constructor */
    public Comment(Comment c) {
        this(c.username, c.bugId, c.remarks);
    }

    /* Accessors */
    public int getCommentID() {
        return cId;
    }

    public String getUsername() {
        return username;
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

    public void setUsername(int uId) {
        this.username = username;
    }

    public void setBugID(int bugId) {
        this.bugId = bugId;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    //============================================
    //      Methods Accessing Database (Only Called by Controllers)
    //============================================

    /* Retrieve List of Comments */
    public ArrayList<Comment> retrieveComment(int bugId) {
        ArrayList<Comment> commentList = new ArrayList<>();
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            String query = "SELECT * FROM Comments WHERE bugId = ? ";
            stm = dbCon.prepareStatement(query);
            stm.setInt(1, bugId); // Assign value input param

            rs = stm.executeQuery(); // Get result 
            while (rs.next()) // Cursor pointer
            {
                Comment comment = new Comment(rs.getInt("cId"), rs.getString("username"),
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

    public boolean insertComments(Comment comment) {
        Connection dbCon = null;
        PreparedStatement stm = null;
        int count = 0;
        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            /* 6 insert elements */
            stm = dbCon.prepareStatement("INSERT INTO Comments(username,bugId,remarks) "
                    + "VALUES(?,?,?)");
            stm.setString(1, comment.getUsername());
            stm.setInt(2, comment.getBugID());
            stm.setString(3, comment.getRemarks());
            count = stm.executeUpdate(); // insert value to database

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
        System.out.println("Insert comment action count: " + count);
        return (count > 0);

    }
}
