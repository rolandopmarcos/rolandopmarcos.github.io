/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimpleRestMapData;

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

public class DBConnectPerson {

	//make sure these match what you used during setup
        private final String databaseName = "MyDatabase";
	private final String connectionUrl = "jdbc:mysql://localhost:3306/" + databaseName;
	private final String username = "root";
//	private final String password = "root9adminME!";
	private final String password = "admin";
	

	public Connection connection;
	public PreparedStatement addPersonStatement;

	//this class is a singleton and should not be instantiated directly!
	public static DBConnectPerson instance = new DBConnectPerson();
	public static DBConnectPerson getInstance(){
		return instance;
	}

	//private constructor so people know to use the getInstance() function instead
	private DBConnectPerson(){
		try {
                    System.out.println("connection. " + connection);                    
//                    Class.forName("com.mysql.jdbc.Driver");
                    Class.forName("com.mysql.cj.jdbc.Driver");                    

                    connection = DriverManager.getConnection(connectionUrl, 
                            username, password);
			//connection.createStatement().executeUpdate("use " + databaseName);
                        if (connection != null)
                        {
                            System.out.println("Connected to the database test1");
                        
                        addPersonStatement = connection.prepareStatement(
                                "insert into " + databaseName + ".Person (name, about, birthYear, password, favoriteColor) values(?, ?, ?,?,?)");
                        } 
                        
                        System.out.println("addPersonStatement. ");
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
     * @param name
     * @param about
     * @param birthYear
     * @param password
     * @param favoriteColor
     * @return 
	 */
	public List<Person> getAllPeople() {
//		List<Post> posts = new ArrayList<Post>();
                List<Person> people = new ArrayList<>();
		try{
//                    connection = DatabaseConnection.getInstance();

			ResultSet resultSet = connection.createStatement().executeQuery("select * from mydatabase.Person order by name");
			while(resultSet.next()){
//                            name, about, birthYear, password, favoriteColor
				String name = resultSet.getString("name");
				String about = resultSet.getString("about");
				Integer birthYear = resultSet.getInt("birthYear");
                                String password = resultSet.getString("password");
                                String favoriteColor = resultSet.getString("favoriteColor");
				Person person = new Person(name);
                                person.setAbout(about);
                                person.setBirthYear(birthYear);
                                person.setPassword(password);
				people.add(person);
			}
		}
		catch(SQLException e){
			e.printStackTrace();
		}
		
		return people;
	}

	public synchronized void addPerson(String name, 
                                String about, 
                                Integer birthYear, 
                                String password, 
                                String favoriteColor ) {
		try {
                    System.out.println("addPersonStatement2. " + connection + " " + 
                            addPersonStatement.toString());
//                    connection = DatabaseConnection.getInstance();
			addPersonStatement = connection.prepareStatement(
                            "insert into mydatabase.Person (name, about, birthYear, password, favoriteColor) "
                                        + "values(?, ?, ?,?,?)");
                    
			this.addPersonStatement.setString(1, name);
			this.addPersonStatement.setString(2, about);
			this.addPersonStatement.setInt(3, birthYear);
                        this.addPersonStatement.setString(4, password);
                        this.addPersonStatement.setString(5, favoriteColor );
			this.addPersonStatement.executeUpdate();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
