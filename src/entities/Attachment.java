package entities;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import utils.ConnectionUtil;

public class Attachment {

    String fileName;
    String username;
    int bugId;
    int attachmentId;

    public Attachment() {

    }

    public Attachment(String fileName, String username, int bugId) {
        this.fileName = fileName;
        this.username = username;
        this.bugId = bugId;
    }

    public Attachment(String fileName, String username, int bugId, int attachmentId) {
        this.fileName = fileName;
        this.username = username;
        this.bugId = bugId;
        this.attachmentId = attachmentId;
    }

    public Attachment(Attachment a, int attachmentId) {
        this(a.fileName, a.username, a.bugId);
        this.attachmentId = attachmentId;
    }

    /* Mutators */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setBugID(int bugId) {
        this.bugId = bugId;
    }

    private void setAttachmentID(int attachmentId) {
        this.attachmentId = attachmentId;
    }

    /* Accessors */
    public String getFileName() {
        return fileName;
    }

    public String getUsername() {
        return username;
    }

    public int getBugID() {
        return bugId;
    }

    public int getAttachmentID() {
        return attachmentId;
    }

    //============================================
    //      Methods Accessing Database (Only Called by Controllers)
    //============================================

    /* Retrieve file */
    public ArrayList<Attachment> getBugAttachment(int bugId) {
        ArrayList<Attachment> attachmentList = new ArrayList<>();
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            String query = "SELECT * FROM Attachments WHERE bugId = ? ";
            stm = dbCon.prepareStatement(query);
            stm.setInt(1, bugId); // Assign value input param

            rs = stm.executeQuery(); // Get result 
            while (rs.next()) // Cursor pointer
            {
                Attachment file = new Attachment(rs.getString("fileName"), rs.getString("username"),
                        rs.getInt("bugId"), rs.getInt("atId"));
                attachmentList.add(file);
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
        return attachmentList;

    }

    /* Insert file */
    public boolean insertAttachment(Attachment attachment) {
        Connection dbCon = null;
        PreparedStatement stm = null;
        int count = 0;

        //try connecting to database
        try {
            dbCon = ConnectionUtil.connectdb();
            /* 6 insert elements */
            stm = dbCon.prepareStatement("INSERT INTO Attachments(username,bugId,fileName) "
                    + "VALUES(?,?,?)");
            stm.setString(1, attachment.getUsername());
            stm.setInt(2, attachment.getBugID());
            stm.setString(3, attachment.getFileName());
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
