/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PIJON;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author rolan
 */
public class DataStore {
    
    //Map of names to Person instances.
	private Map<String, Person> personMap = new HashMap<>();
	
        private LinkedHashMap<String, Person> personLinkedHashMap = new LinkedHashMap<>();
	//this class is a singleton and should not be instantiated directly!
//	private static final DataStore instance = new DataStore();
        static final DataStore instance = new DataStore();
        static final DataStore instance_source = new DataStore("SOURCE_Client");
	public static DataStore getInstance(){
		return instance;
	}
        public static DataStore getInstance_source(){
		return instance_source;
	}

        //private constructor so people know to use the getInstance() function instead
	private DataStore(){
            System.out.println("datastore : " + personMap.size());
            //dummy data
            personMap.put("Ada", new Person("Ada", "Ada Lovelace was the first programmer.", 1815, "password one", "red"));
            personMap.put("Kevin", new Person("Kevin", "Kevin is the author of HappyCoding.io.", 1986, "password two", "red"));
            personMap.put("Stanley", new Person("Stanley", "Stanley is Kevin's cat.", 2007, "password three", "red"));

            personLinkedHashMap.put("Ada", new Person("Ada", "Ada Lovelace was the first programmer.", 1815, "password one", "red"));
            personLinkedHashMap.put("Kevin", new Person("Kevin", "Kevin is the author of HappyCoding.io.", 1986, "password two", "red"));
            personLinkedHashMap.put("Stanley", new Person("Stanley", "Stanley is Kevin's cat.", 2007, "password three", "red"));
            
	}
        
        public DataStore(String source){
               System.out.println("datastore 0 " + source);
//            personMap.put("Ada5", new Person("Ada5", "Ada5 Lovelace was the first programmer.", 1815, "password one"));
//            personMap.put("Kevin5", new Person("Kevin5", "Kevin5 is the author of HappyCoding.io.", 1986, "password two"));
//            personMap.put("Stanley5", new Person("Stanley5", "Stanley5 is Kevin's cat.", 2007, "password three"));
            if ("".equals(source)) {
            //dummy data
            personMap.put("Ada", new Person("Ada", "Ada 1 Lovelace was the first programmer.", 1815, "password one", "red"));
            personMap.put("Kevin", new Person("Kevin", "Kevin is the author of HappyCoding.io.", 1986, "password two", "red"));
            personMap.put("Stanley", new Person("Stanley", "Stanley is Kevin's cat.", 2007, "password three", "red"));
            
            personLinkedHashMap.put("Ada", new Person("Ada", "Ada 1 Lovelace was the first programmer.", 1815, "password one", "red"));
            personLinkedHashMap.put("Kevin", new Person("Kevin", "Kevin is the author of HappyCoding.io.", 1986, "password two", "red"));
            personLinkedHashMap.put("Stanley", new Person("Stanley", "Stanley is Kevin's cat.", 2007, "password three", "red"));
            
             System.out.println("datastore 1 " + personMap.size());
            return;
            }
            
            System.out.println("datastore 2 " + personMap.size() + " " + personLinkedHashMap.size());
                String databaseName = "MyDatabase";
                Connection conn1 = null;
                Connection conn2 = null;
            //Connection conn3 = null;
                Connection connection = null;
                PreparedStatement ps;
                try {
            
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url3 = "jdbc:mysql://localhost:3306/" + databaseName;
                Properties info = new Properties();
                info.put("user", "root");
                info.put("password", "admin");

                Connection conn3 = DriverManager.getConnection(url3, info);
                if (conn3 != null) {
                System.out.println("Connected to the database " + databaseName);
            }

            String SQL = "Select name, about, birthYear,password, favoriteColor from " + databaseName + ".PERSON";
            Statement stmt = conn3.createStatement();
            ResultSet rs = stmt.executeQuery(SQL);
            System.out.println("result " + rs.getFetchSize());
            //int index = 0;
                // Iterate through the data in the result set and display it.
                while (rs.next()) {
//                    System.out.println(rs.getString("userName") + " " + rs.getString("email"));
                    System.out.println(rs.getString("name") + " " + 
                                       rs.getString("about") + " " + 
                                       rs.getString("birthYear") + " " + 
                                       rs.getString("password") + " " +
                                       rs.getString("favoriteColor"));
                    
                    personMap.put(rs.getString("name"), 
                            new Person(rs.getString("name"),
                                rs.getString("about"), 
                                rs.getInt("birthYear"), 
                                rs.getString("password"),
                                rs.getString("favoriteColor")));
                    
                   //index++;
                    personLinkedHashMap.put(rs.getString("name"), 
                            new Person(rs.getString("name"),
                                rs.getString("about"), 
                                rs.getInt("birthYear"), 
                                rs.getString("password"),
                                rs.getString("favoriteColor")));
//                    System.out.println(
//                            personLinkedHashMap.for(Map.Entry<Object, Object> entry : info.entrySet()) {
//                                        Object key = entry.getKey();
//                                        Object val = entry.getValue();        
//                            });
                            personLinkedHashMap.forEach((key, value) -> System.out.println("datatastore key " + key + "value = " + value.getAbout()));
//.get("name") + " " 
//                                                                + personLinkedHashMap.get("password"));
                }
                System.out.println("result 2 " + rs.getFetchSize() + " " + personLinkedHashMap.size());

            } catch (SQLException ex) {
                System.out.println("An error occurred. Maybe user/password is invalid");
              }    
               catch (ClassNotFoundException ex) {
                Logger.getLogger(DBPreCreateListener.class.getName()).log(Level.SEVERE, null, ex);
                }        
            
            }
        

//	public Person getPerson(String name) {
//		return personMap.get(name);
//	}

	public Person getPerson(String name) {
                return personLinkedHashMap.get(name);
	}
        
        public Person getNextPerson(String name) {
            System.out.println("getNextPerson " + name + " " + personLinkedHashMap.size());
            //if (personLinkedHashMap.containsKey(name) ) {                
                System.out.println("getNextPerson " + "personLinkedHashMap.containsKey(name) " + personLinkedHashMap.containsKey(name));
            	Iterator iterator = personLinkedHashMap.keySet().iterator();
                System.out.println("personLinkedHashMap.keySet() " + personLinkedHashMap.keySet().size());
                while (iterator.hasNext()){
                    System.out.println("iterator.hasNext() " );
                    Object key = iterator.next();
                    System.out.println("key =  " + key);
                    if (key.equals(name)) {
                        System.out.println("key = name " + key + " " + name);			
                        if (iterator.hasNext()) {
                            key = iterator.next();
                            System.out.println("key 2 next 1 =  " + key + " " );
                            
                            Person person_next = personLinkedHashMap.get((String)key);
                            
                            System.out.println("key 2 next 2 =  " + key + " " + person_next.getName() + " " + person_next.getPassword());
				return person_next; //(Person)iterator.next();
                                
                        }
			else {return null; //currentkey was the last one.
				}
                    
                    }
                    System.out.println("key = name else " + key + " " + name);
                }
            System.out.println("getNextPersonend " + name + " " + personLinkedHashMap.size() + " " + personLinkedHashMap.containsKey(name));
            return null; 
	}

        public Person getPrevPerson( String name) {
            //if (personLinkedHashMap.containsKey(name)) {    
                //Map<String, Person> persons = new HashMap<>();
                
               //Map<String, Person> persons = (Map<String, Person>) personLinkedHashMap.keySet();
//               ArrayList<Map.Entry<String,Person>> dataArr = new ArrayList<>(DataStore.getInstance_source().personLinkedHashMap.entrySet());
                List<Map.Entry<String,Person>> entryList = new ArrayList<>(DataStore.getInstance_source().personLinkedHashMap.entrySet());
//                List<Map.Entry<String,Person>> entryList = dataArr;

                //Person prev_person = new Person();
                //ListIterator iterator = entryList.listIterator();
                int x = 0;
                
                ListIterator iterator = entryList.listIterator();
                //Map.Entry<String,Person> entry = entryList.listIterator().next();
                System.out.println("entryList.listIterator().hasPrevious() =  " + entryList.listIterator().hasPrevious() + " entryList " + entryList.size());
               // int itIndex = 0;
                while (iterator.hasNext() ) {
                    //System.out.println("x = " + x++);

                    Map.Entry<String,Person> entry = (Map.Entry<String,Person>) iterator.next();
                    System.out.println("entry 21 =  " + entry.getKey() + " " + entry.getValue().getName() + entry.getKey().equals(name));
//                    Map.Entry<String,Person> entry_tmp = (Map.Entry<String,Person>) iterator.next();
//                    System.out.println("entry_tmp =  " + entry_tmp.getKey() + " " + entry_tmp.getValue().getName() + entry_tmp.getKey().equals(name));


//                    Map.Entry<String,Person> entry_prev = entry;
//                    System.out.println("entry_prev =  " + entry_prev.getKey() + " " + entry_prev.getValue().getName() + entry_prev.getKey().equals(name)); 
                    if (entry.getKey().equals(name)) {
                        System.out.println("entry.getKey().equals(name)" ) ;
                        if (iterator.hasPrevious()) {
                            System.out.println(" iterator.hasPrevious() " + iterator.hasPrevious());
                            Map.Entry<String, Person> entry_prev = (Map.Entry<String, Person>) iterator.previous(); //entry.getValue();//entry.getValue();
                            Map.Entry<String, Person> entry_prev2 = (Map.Entry<String, Person>) iterator.previous(); 
                            System.out.println(" entry_prev = " + entry_prev2.getValue().getName() + " entry = " + entry.getValue().getName());
                            //Object entry_prev = entry.getValue().getName();
                            Person prev_person = DataStore.getInstance_source().personLinkedHashMap.get(entry_prev2.getValue().getName());
                            System.out.println(" prev_person = " + prev_person.getName() + " " + prev_person.getAbout() + " " + entry_prev.getValue().getAbout() + " " + entry.getValue().getAbout() + " " + entry_prev2.getValue().getAbout());
                            return prev_person;
                        }                        
                        else return null;
//                    { prev_person = entry_prev.getValue(); //entry.getValue();//entry.getValue();
//                        System.out.println("entry.getKey().equals(name) (else) prev_person " + prev_person.getName() );
//                    }  // return prev_person;}
                    
                    }    
                }
                //prev_person = personLinkedHashMap.get(name);
                return null; //prev_person;

                
//                        if (iterator.hasPrevious()) 
//                        {    
//                            entry =  (Map.Entry<String, Person>) iterator.previous(); 
//                            System.out.println("entry = it.prev " + entry.toString());
//                            prev_person = entry.getValue();
//                            System.out.println("prev_person = (Person) iterator.previous()" + prev_person.getName() + " "+ prev_person.getPassword());
//                            
//                            entry = (Map.Entry<String, Person>) iterator.next();
//                            System.out.println("entry = (Map.Entry<String, Person>) iterator.next() " + entry.getKey() + " " + entry.getValue());
//                        }
////                        else    
////                        {  
////                            prev_person = personLinkedHashMap.get(name);
////                        }
//                        System.out.println("entry =  " + entry + "pr"
//                               + "ev_person " + prev_person + " " + name);
//                        return prev_person;
//                       //entry =  Ada7=SimpleRestMapData.Person@3316975e
//                    }
                    
                    //else
                    // continue; //{return personLinkedHashMap.get(name);}
                  //}
                
                //return null; //currentkey not found                
                //return ; //personLinkedHashMap.get(name);
	}
        
        /*
        public Person getPrevPerson(String name) {
		return personLinkedHashMap.get(name);
	}
        */

	public void putPerson(Person person) {
		personMap.put(person.getName(), person);
                personLinkedHashMap.put(person.getName(), person);
                
	}

        
        public void removePerson(Person person) {
//            if(personMap.containsKey(person)){
//                personMap.remove(person);
//            }
            personMap.remove(person.getName());
            personLinkedHashMap.remove(person.getName());
            
        }
        
        public Map<String, Person> getPersons_All() {
		return personMap;
	}
        public LinkedHashMap<String, Person> getPersons_AllLinkedMap() {
		return personLinkedHashMap;
	}
    
}
