/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;

import enums.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.Hyperlink;
import utils.ConnectionUtil;

public class BugReport
{

    private SimpleStringProperty bugId;
    private SimpleStringProperty priority;
    private SimpleStringProperty status;
    private SimpleStringProperty assignee;
    private SimpleStringProperty dateReported;
    private SimpleStringProperty dateClosed;
    private SimpleStringProperty product;
    private SimpleStringProperty type;
    private SimpleStringProperty reporter;  // quinn@ice.com
    private SimpleStringProperty triager;   // han@ice.com
    private SimpleStringProperty developer;
    private SimpleStringProperty description;
    private SimpleStringProperty comments;
    private Hyperlink titleLink;
    private SimpleStringProperty stat;
    private SimpleStringProperty count;

    // Default Constructor
    public BugReport()
    {

    }

    //constructor for dashboard display
    public BugReport(String bugId, String title, String priority, String status, String assignee, String dateReported, String developer)
    {
        this.bugId = new SimpleStringProperty(bugId);
        this.status = new SimpleStringProperty(status);
        this.priority = new SimpleStringProperty(priority);
        this.titleLink = new Hyperlink(title);
        this.assignee = new SimpleStringProperty(assignee);
        this.dateReported = new SimpleStringProperty(dateReported);
        this.developer = new SimpleStringProperty(developer);
    }

    //constructor for bug info display
    public BugReport(String bugId, String title, String priority, String status, String assignee, String dateReported, String developer,
            String dateClosed, String product, String type, String reporter, String triager, String description)
    {
        this.bugId = new SimpleStringProperty(bugId);
        this.status = new SimpleStringProperty(status);
        this.priority = new SimpleStringProperty(priority);
        this.titleLink = new Hyperlink(title);
        this.assignee = new SimpleStringProperty(assignee);
        this.dateReported = new SimpleStringProperty(dateReported);
        this.developer = new SimpleStringProperty(developer);
        this.dateClosed = new SimpleStringProperty(dateClosed);
        this.product = new SimpleStringProperty(product);
        this.type = new SimpleStringProperty(type);
        this.reporter = new SimpleStringProperty(reporter);
        this.triager = new SimpleStringProperty(triager);
        this.description = new SimpleStringProperty(description);
    }

    /* Copy Constructor */
    public BugReport(BugReport br)
    {
        this.bugId = br.bugId;
        this.status = br.status;
        this.priority = br.priority;
        this.titleLink = br.titleLink;
        this.assignee = br.assignee;
        this.dateReported = br.dateReported;
        this.developer = br.developer;
        this.dateClosed = br.dateClosed;
        this.product = br.product;
        this.type = br.type;
        this.reporter = br.reporter;
        this.triager = br.triager;
        this.description = br.description;

    }

    /* Bug Info Display Copy Constructor with additional args */
    public BugReport(BugReport br, String comments)
    {
        this.bugId = br.bugId;
        this.status = br.status;
        this.priority = br.priority;
        this.titleLink = br.titleLink;
        this.assignee = br.assignee;
        this.dateReported = br.dateReported;
        this.developer = br.developer;
        this.dateClosed = br.dateClosed;
        this.product = br.product;
        this.type = br.type;
        this.reporter = br.reporter;
        this.triager = br.triager;
        this.description = br.description;
        this.comments = new SimpleStringProperty(comments);

    }

    //constructor for statistics report
    public BugReport(String stat, String count)
    {
        this.stat = new SimpleStringProperty(stat);
        this.count = new SimpleStringProperty(count);
    }

    public String getBugId()
    {
        return bugId.get();
    }

    public Hyperlink getTitle()
    {
//        return title.get();
        return titleLink;
    }

    public String getPriority()
    {
        return priority.get();
    }

    public String getDeveloper()
    {
        return developer.get();
    }

    public String getStatus()
    {
        return status.get();
    }

    public String getAssignee()
    {
        return assignee.get();
    }

    public String getDateReported()
    {
        return dateReported.get();
    }

    public String getDateClosed()
    {
        return dateClosed.get();
    }

    public String getProduct()
    {
        return product.get();
    }

    public String getType()
    {
        return type.get();
    }

    public String getReporter()
    {
        return reporter.get();
    }

    public String getTriager()
    {
        return triager.get();
    }

    public String getDescription()
    {
        return description.get();
    }

    public String getComments()
    {
        return comments.get();
    }

    private String getStat()
    {
        return stat.get();
    }

    private String getCount()
    {
        return count.get();
    }

    public StringProperty statProperty()
    {
        return stat;
    }

    public StringProperty countProperty()
    {
        return count;
    }

    private void setBugId(String bugid)
    {
        bugId.set(bugid);
    }

    private void setTitle(String title)
    {
//        this.title.set(title);
        this.titleLink = new Hyperlink(title);
    }

    public void setPriority(String priority)
    {
        this.priority.set(priority);
    }

    public void setDeveloper(String developer)
    {
        this.developer.set(developer);
    }

    public void setStatus(String status)
    {
        this.status.set(status);
    }

    public void setAssignee(String assignee)
    {
        this.assignee.set(assignee);
    }

    private void setDateReported(String dateReported)
    {
        this.dateReported.set(dateReported);
    }

    public void setDateClosed(String dateClosed)
    {
        this.dateClosed.set(dateClosed);
    }

    public void setProduct(String product)
    {
        this.product.set(product);
    }

    public void setType(String type)
    {
        this.type.set(type);
    }

    private void setReporter(String reporter)
    {
        this.reporter.set(reporter);
    }

    private void setTriager(String triager)
    {
        this.triager.set(triager);
    }

    private void setDescription(String description)
    {
        this.description.set(description);
    }

    private void setComments(String comments)
    {
        this.comments.set(comments);
    }

    private void setStat(String stat)
    {
        this.stat.set(stat);
    }

    private void setCount(String count)
    {
        this.count.set(count);
    }

    @Override
    public String toString()
    {
        String bugStr = "Bug ID: " + bugId.get() + ", product category: " + product.get() + ", priority is: " + priority.get() + ", classification type is: " + type.get();
        return bugStr;
    }

    //============================================
    //      Methods Accessing Database (Only Called by Controllers)
    //============================================
    /* get all bug reports from database and store in arraylist */
    public ArrayList<BugReport> retrieveBugReport()
    {
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        ArrayList<BugReport> bugReportArrayList = new ArrayList<>();
        String query = "SELECT * FROM BugReports";

        //try connecting to database
        try
        {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement(query);
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                String priority = "";
                String dateClosed = "";
                String developer = "";
                if (rs.getString("priority") != null || "".equals(rs.getString("priority")))
                {
                    priority = rs.getString("priority");
                }
                if (rs.getString("dateClosed") != null || "".equals(rs.getString("dateClosed")))
                {
                    dateClosed = rs.getString("dateClosed");
                }
                if (rs.getString("developer") != null || "".equals(rs.getString("developer")))
                {
                    developer = rs.getString("developer");
                }

                BugReport bugReport = new BugReport(rs.getString("bugId"), rs.getString("title"), priority, rs.getString("bugStatus"),
                        rs.getString("assignee"), rs.getString("dateReported"), developer, dateClosed, rs.getString("product"), rs.getString("classification"),
                        rs.getString("reporter"), rs.getString("triager"), rs.getString("descriptions"));
                bugReportArrayList.add(bugReport);
            }
        } catch (SQLException ex)
        {
            ex.printStackTrace();
        } finally
        {
            try
            {
                rs.close();
                stm.close();
                dbCon.close();
            } catch (SQLException ex)
            {
                ex.printStackTrace();
            }
        }
        return bugReportArrayList;
    }

    /* get all bug reports from database and store in arraylist */
    public BugReport retrieveCurrentReport(int bugId)
    {
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        BugReport bugReport = null;
        String query = "SELECT * FROM BugReports WHERE bugId = ? ";

        //try connecting to database
        try
        {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement(query);
            stm.setInt(1, bugId);
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                bugReport = new BugReport(rs.getString("bugId"), rs.getString("title"), rs.getString("priority"), rs.getString("bugStatus"),
                        rs.getString("assignee"), rs.getString("dateReported"), rs.getString("developer"), rs.getString("dateClosed"), rs.getString("product"), rs.getString("classification"),
                        rs.getString("reporter"), rs.getString("triager"), rs.getString("descriptions"));
            }
        } catch (SQLException ex)
        {
            ex.printStackTrace();
        } finally
        {
            try
            {
                rs.close();
                stm.close();
                dbCon.close();
            } catch (SQLException ex)
            {
                ex.printStackTrace();
            }
        }
        return bugReport;
    }

    /* insert submitted bug report to database */
    public void insertBugReport(String title, String bugStatus, String assignee,
            String dateReported, String reporter, String triager, String descriptions, String product, Classification type)
    {
        Connection dbCon = null;
        PreparedStatement stm = null;

        //try connecting to database
        try
        {
            dbCon = ConnectionUtil.connectdb();
            /* 6 insert elements */
            stm = dbCon.prepareStatement("INSERT INTO BugReports(title, bugStatus, dateReported, reporter, triager, assignee, descriptions, product, classification) "
                    + "VALUES(?,?,?,?,?,?,?,?,?)");
            stm.setString(1, title);
            stm.setString(2, bugStatus);
            stm.setString(3, dateReported);
            stm.setString(4, reporter);
            stm.setString(5, triager);
            stm.setString(6, assignee);
            stm.setString(7, descriptions);
            stm.setString(8, product);
            stm.setString(9, type.name());
            stm.executeUpdate(); // insert value to database

        } catch (SQLException ex)
        {
            ex.printStackTrace();
        } finally
        {
            try
            {
                stm.close();
                dbCon.close();
            } catch (SQLException ex)
            {
                ex.printStackTrace();
            }
        }
    }

    /* insert submitted bug report to database */
    public void updateBugReport(String bugStatus, String assignee, String product,
            String type, String priority, String developer, String dateClosed, String bugId)
    {
        Connection dbCon = null;
        PreparedStatement stm = null;

        //try connecting to database
        try
        {
            dbCon = ConnectionUtil.connectdb();
            /* 6 insert elements */
            stm = dbCon.prepareStatement("UPDATE BugReports "
                    + "SET bugStatus = ?, assignee = ?, product = ?, classification = ?, priority = ?, developer =?, dateClosed = ? "
                    + "WHERE bugId = ?");
            stm.setString(1, bugStatus);
            stm.setString(2, assignee);
            stm.setString(3, product);
            stm.setString(4, type);
            stm.setString(5, priority);
            stm.setString(6, developer);
            stm.setString(7, dateClosed);
            stm.setInt(8, Integer.parseInt(bugId));
            int rowAffected = stm.executeUpdate(); // insert value to database
            System.out.println("Rows Affected: " + rowAffected);

        } catch (SQLException ex)
        {
            ex.printStackTrace();
        } finally
        {
            try
            {
                stm.close();
                dbCon.close();
            } catch (SQLException ex)
            {
                ex.printStackTrace();
            }
        }
    }

    public ArrayList<BugReport> getStats(String query)
    {
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        ArrayList<BugReport> bugReportStatsArrayList = new ArrayList<>();

        //try connecting to database
        try
        {
            dbCon = ConnectionUtil.connectdb();
            stm = dbCon.prepareStatement(query);
            rs = stm.executeQuery();
            if (query.contains("reporter"))
            {
                while (rs.next()) // cursor points to the first row
                {
                    BugReport bugReport = new BugReport(rs.getString("reporter"), rs.getString("total_bugs"));
                    bugReportStatsArrayList.add(bugReport);
                }
            } else if (query.contains("developer"))
            {
                while (rs.next()) // cursor points to the first row
                {
                    BugReport bugReport = new BugReport(rs.getString("developer"), rs.getString("total_bugs"));
                    bugReportStatsArrayList.add(bugReport);
                }
            } else if (query.contains("MONTH"))
            {
                while (rs.next()) // cursor points to the first row
                {
                    BugReport bugReport = new BugReport(rs.getString("month_year"), rs.getString("total_bugs"));
                    bugReportStatsArrayList.add(bugReport);
                }
            } else if (query.contains("week"))
            {
                while (rs.next()) // cursor points to the first row
                {
                    BugReport bugReport = new BugReport(rs.getString("week_beginning"), rs.getString("total_bugs"));
                    bugReportStatsArrayList.add(bugReport);
                }
            }
        } catch (SQLException ex)
        {
            ex.printStackTrace();
        } finally
        {
            try
            {
                rs.close();
                stm.close();
                dbCon.close();
            } catch (SQLException ex)
            {
                ex.printStackTrace();
            }
        }
        return bugReportStatsArrayList;
    }

    public boolean removeDuplicate(String bugId)
    {
        Connection dbCon = null;
        PreparedStatement stm = null;
        boolean deleted = false;
        //try connecting to database
        try
        {
            dbCon = ConnectionUtil.connectdb();
            /* 6 insert elements */
            stm = dbCon.prepareStatement("DELETE FROM BugReports " + "WHERE bugId = ?");
            stm.setInt(1, Integer.parseInt(bugId));
            stm.execute(); // insert value to database
            deleted = true;

        } catch (SQLException ex)
        {
            ex.printStackTrace();
        } finally
        {
            try
            {
                stm.close();
                dbCon.close();
            } catch (SQLException ex)
            {
                ex.printStackTrace();
            }
        }
        return deleted;
    }

    public ArrayList<BugReport> getSearchResults(String input, int opt)
    {
        Connection dbCon = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        ArrayList<BugReport> bugReportArrayList = new ArrayList<>();
        String query;

        //try connecting to database
        try
        {
            dbCon = ConnectionUtil.connectdb();

            if (opt == 1)
            {
                input = input.replace("%", "!%");
                query = "SELECT * FROM BugReports WHERE title LIKE ? ESCAPE '!' ;";
                stm = dbCon.prepareStatement(query);
                stm.setString(1, "%" + input + "%");

            } else if (opt == 2)
            {
                input = input.replace("%", "!%");
                query = "SELECT * FROM BugReports WHERE assignee LIKE ? ESCAPE '!'";
                stm = dbCon.prepareStatement(query);
                stm.setString(1, "%" + input + "%");
            } else if (opt == 3)
            {
                query = "SELECT * FROM BugReports WHERE (bugId LIKE ? OR priority LIKE ? OR bugStatus LIKE ? OR dateReported LIKE ? "
                        + "OR dateClosed LIKE ? OR developer LIKE ? OR product LIKE ? OR classification LIKE ? OR reporter LIKE ?"
                        + "OR triager LIKE ? OR descriptions LIKE ? ESCAPE '!');";
                stm = dbCon.prepareStatement(query);
                if (input.matches(".*\\d.*"))
                {
                    stm.setInt(1, Integer.parseInt(input));
                } else
                {
                    stm.setInt(1, 0);
                }
                stm.setString(2, "%" + input + "%");
                stm.setString(3, "%" + input + "%");
                stm.setString(4, "%" + input + "%");
                stm.setString(5, "%" + input + "%");
                stm.setString(6, "%" + input + "%");
                stm.setString(7, "%" + input + "%");
                stm.setString(8, "%" + input + "%");
                stm.setString(9, "%" + input + "%");
                stm.setString(10, "%" + input + "%");
                stm.setString(11, "%" + input + "%");
            }

//            stm = dbCon.prepareStatement(query);
//            stm.setInt(1, Integer.parseInt(input));
            rs = stm.executeQuery();
            while (rs.next()) // cursor points to the first row
            {
                String priority = "";
                String dateClosed = "";
                String developer = "";
                if (rs.getString("priority") != null || "".equals(rs.getString("priority")))
                {
                    priority = rs.getString("priority");
                }
                if (rs.getString("dateClosed") != null || "".equals(rs.getString("dateClosed")))
                {
                    dateClosed = rs.getString("dateClosed");
                }
                if (rs.getString("developer") != null || "".equals(rs.getString("developer")))
                {
                    developer = rs.getString("developer");
                }

                BugReport bugReport = new BugReport(rs.getString("bugId"), rs.getString("title"), priority, rs.getString("bugStatus"),
                        rs.getString("assignee"), rs.getString("dateReported"), developer, dateClosed, rs.getString("product"), rs.getString("classification"),
                        rs.getString("reporter"), rs.getString("triager"), rs.getString("descriptions"));
                bugReportArrayList.add(bugReport);
            }

        } catch (SQLException ex)
        {
            ex.printStackTrace();
        } finally
        {
            try
            {
                rs.close();
                stm.close();
                dbCon.close();
            } catch (SQLException ex)
            {
                ex.printStackTrace();
            }
            return bugReportArrayList;
        }
    }
}
