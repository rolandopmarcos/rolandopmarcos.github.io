/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rolpmarjcplus.myportfoliopagedynamic;

/**
 *
 * @author rolan
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class DatabaseConnection {

	//make sure these match what you used during setup
        private final String databaseName = "MyDatabase";
	private final String connectionUrl = "jdbc:mysql://localhost:3306/" + databaseName;
	private final String username = "root";
//	private final String password = "root9adminME!";
	private final String password = "admin";
	

	public Connection connection;
	public PreparedStatement addPostStatement;

	//this class is a singleton and should not be instantiated directly!
	public static DatabaseConnection instance = new DatabaseConnection();
	public static DatabaseConnection getInstance(){
		return instance;
	}

	//private constructor so people know to use the getInstance() function instead
	private DatabaseConnection(){
		try {
                    System.out.println("connection. " + connection);
                    
//                    Class.forName("com.mysql.jdbc.Driver");
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    

                    connection = DriverManager.getConnection(connectionUrl, username, password);
			//connection.createStatement().executeUpdate("use " + databaseName);
                        if (connection != null)
                        {
                            System.out.println("Connected to the database test1");
                        
                        addPostStatement = connection.prepareStatement(
                                "insert into " + databaseName + ".Posts (name, post, postTime) values(?, ?, ?)");
                        }
                        
                        System.out.println("addPostStatement. ");
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
                catch (ClassNotFoundException e) {
                // TODO Auto-generated catch block
                    e.printStackTrace();
                }
	}

	/**
	 * Returns a List of all of the Posts in the database, sorted by postTime (newest first)
     * @return 
	 */
	public List<Post> getAllPosts() {
//		List<Post> posts = new ArrayList<Post>();
                List<Post> posts = new ArrayList<>();
		try{
//                    connection = DatabaseConnection.getInstance();
			ResultSet resultSet = connection.createStatement().executeQuery("select * from mydatabase.Posts order by postTime desc");
			while(resultSet.next()){
				String name = resultSet.getString("name");
				String postText = resultSet.getString("post");
				Timestamp postTime = resultSet.getTimestamp("postTime");
				Post post = new Post(name, postText, postTime);
				posts.add(post);
			}
		}
		catch(SQLException e){
			e.printStackTrace();
		}
		
		return posts;
	}

	public synchronized void addPost(String name, String post, Timestamp postTime) {
		try {
                    System.out.println("addPostStatement2. " + connection + " " + addPostStatement.toString());
//                    connection = DatabaseConnection.getInstance();
			addPostStatement = connection.prepareStatement(
                                "insert into mydatabase.Posts (name, post, postTime) values(?, ?, ?)");
                    
			this.addPostStatement.setString(1, name);
			this.addPostStatement.setString(2, post);
			this.addPostStatement.setTimestamp(3, postTime);
			this.addPostStatement.executeUpdate();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
