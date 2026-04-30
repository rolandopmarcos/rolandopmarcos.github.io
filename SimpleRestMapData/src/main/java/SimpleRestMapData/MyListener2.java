/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimpleRestMapData;

/**
 *
 * @author rolando
 */
import java.sql.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MyListener2 implements ServletContextListener{

    public void contextInitialized(ServletContextEvent arg0) {
	
        String databaseName = "MyDatabase";
	
        Connection conn1 = null;
        Connection conn2 = null;
        Connection conn3 = null;
        Connection connection = null;
        PreparedStatement ps;
        
        try {
            
            
                    
            //Class.forName("com.mysql.jdbc.Driver");
            //Class.forName("com.mysql.cj.jdbc.Driver");
            String url1 = "jdbc:mysql://localhost:3306"; //MyDatabase";
            //private final String connectionUrl = "jdbc:mysql://localhost:3306/" + databaseName;
            String user = "root";
            String password = "admin";
//            String password = "root9adminME!";
            


            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
             
            connection = DriverManager.getConnection(url1, user, password);
            if (connection != null)
                System.out.println("Connected to the database mydatabase");

            Statement createDatabaseStatement;
            createDatabaseStatement = connection.createStatement();
            createDatabaseStatement.executeUpdate("create database if not exists `MyDatabase`;");
            System.out.println("MyDatabase created.");
            
            Statement createDatabaseSchemaStatement = connection.createStatement();
            createDatabaseSchemaStatement.executeUpdate("create schema if not exists `MyDatabase`;");
            System.out.println("MyDatabase schema created.");
            
            Statement useDatabaseStatement = connection.createStatement();
            useDatabaseStatement.executeUpdate("use " + databaseName);
            System.out.println("Using MyDatabase.");

            Statement createPostsTableStatement = connection.createStatement();
            createPostsTableStatement.executeUpdate("create table if not exists " + databaseName + ".Posts(name varchar(32), post text, postTime timestamp)");
            System.out.println("Posts table created.");

            Statement createPersonTableStatement = connection.createStatement();
            createPersonTableStatement.executeUpdate
                ("create table if not exists " + databaseName + ".Person(name varchar(32), about text, birthYear int, password varchar(20), favoriteColor varchar(20) )");
            System.out.println("Person table created.");
            
            
//            personMap.put("Ada", new Person("Ada", "Ada Lovelace was the first programmer.", 1815, "password one"));
//            personMap.put("Kevin", new Person("Kevin", "Kevin is the author of HappyCoding.io.", 1986, "password two"));
//            personMap.put("Stanley", new Person("Stanley", "Stanley is Kevin's cat.", 2007, "password three"));
            

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("select count(*) from " + databaseName + ".PERSON");
            int count=0;
            while (rs.next()){
                count = rs.getInt(1);
            }
            
            if (count == 0)
               
            {
              //create person records
            String insertSQL1 = "insert into " + databaseName + ".PERSON( name, about, birthyear, password) "
                    + "values('Ada7','Ada Lovelace was the first programmer.', 1815, 'password one')";
            
            
            
            ps=connection.prepareStatement(insertSQL1);
            ps.executeUpdate();
            String insertSQL = "commit";
            ps=connection.prepareStatement(insertSQL);
            ps.executeUpdate();
            
            
            //insertSQL = "commit";

            String insertSQL2 = "insert into " + databaseName + ".PERSON( name, about, birthyear, password) "
                    + "values('Kevin','Kevin is the author of HappyCoding.io.', 1986, 'password two')";
            
            ps=connection.prepareStatement(insertSQL2);
            ps.executeUpdate();
            insertSQL = "commit";
            ps=connection.prepareStatement(insertSQL);
            ps.executeUpdate();
            
            String insertSQL3 = "insert into " + databaseName + ".PERSON( name, about, birthyear, password) "
                    + "values('Stanley','Stanley is Kevins cat.', 2007, 'password three')";
            
                
            ps=connection.prepareStatement(insertSQL3);
            ps.executeUpdate();
            
            insertSQL = "commit";
            ps=connection.prepareStatement(insertSQL);
            ps.executeUpdate();
            
            System.out.println("3 Person records created.");
            }
            else
                System.out.println("Person records found.");
            
            
//            ResultSet rs = stmt.executeQuery(SQL);
//                
//                // Iterate through the data in the result set and display it.
//                while (rs.next()) {
////                    System.out.println(rs.getString("userName") + " " + rs.getString("email"));
//                    System.out.println(rs.getString("last_name") + " " + rs.getString("first_name"));
//                }
                
                
            
//            String url2 = "jdbc:mysql://localhost:3306/aavikme?user=root&password=aa";
//            conn2 = DriverManager.getConnection(url2);
//            if (conn2 != null) {
//                System.out.println("Connected to the database test2");
//            }
//
//            String url3 = "jdbc:mysql://localhost:3306/aavikme";
//            Properties info = new Properties();
//            info.put("user", "root");
//            info.put("password", "aa");
//
//            conn3 = DriverManager.getConnection(url3, info);
//            if (conn3 != null) {
//                System.out.println("Connected to the database test3");
//            }
        } catch (SQLException ex) {
            System.out.println("An error occurred. Maybe user/password is invalid");
            ex.printStackTrace();
        } //catch (ClassNotFoundException ex) {
//            Logger.getLogger(MyListener2.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        catch (ClassNotFoundException e) {
//    // TODO Auto-generated catch block
//    e.printStackTrace();
//   }
//        catch (ClassNotFoundException e) {
//    // TODO Auto-generated catch block
//    e.printStackTrace();
//   }
        }
	    
	public void contextDestroyed(ServletContextEvent arg0) {
		System.out.println("project undeployed");
		
	}
}


