/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package PIJON;

import java.io.IOException;
import java.io.PrintWriter;

//import javax.servlet.annotation.WebServlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
import java.net.URLDecoder;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONException;

import  org.json.JSONObject;
/**
 *
 * @author rolando
 */
@WebServlet(name = "PersonServlet_3", urlPatterns = {"/PersonServlet_3"})
public class PersonServlet_3 extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet PersonServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PersonServlet at " + request.getContextPath() + "</h1>");
            out.println("<h1>Servlet PersonServlet at " + request.getRequestURL() + "</h1>");
            out.println("<h1>Servlet PersonServlet at " + request.getRequestURI() + "</h1>");
            
            out.println("</body>");
            out.println("</html>");
        }
    }
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       // System.out.println(" doget y" );
            
        //processRequest(request, response);
//        String requestUrl = request.getRequestURI();
//                System.out.println("requestUrl " + requestUrl);
//                System.out.println(requestUrl.substring("/SimpleRestMapData/people".length()));
//		String name = requestUrl.substring("/SimpleRestMapData/people".length());
//                String name = requestUrl.substring(requestUrl.length());
//            String name_0 = request.getRequestURI().substring(request.getContextPath().length()); 
    
            String name_key = request.getRequestURI().substring(request.getRequestURI().lastIndexOf("/")+1);
    
            String source = "SOURCE_Default" ;

//            System.out.println("name_key " + name_key + DataStore.getInstance().getPersons_All().size());
            
            
            switch (name_key) 
            {
                case "SOURCE_Client":
                    source = name_key;
                    name_key = request.getRequestURI().substring(0,request.getRequestURI().lastIndexOf("/")).substring(request.getRequestURI().substring(0,request.getRequestURI().lastIndexOf("/")).lastIndexOf("/")+1);
                    break;
                case "SOURCE_Default":
                    source = name_key;
                    name_key = request.getRequestURI().substring(0,request.getRequestURI().lastIndexOf("/"))
                        .substring(request.getRequestURI()
                        .substring(0,request.getRequestURI().lastIndexOf("/")).lastIndexOf("/")+1);
                    break;
                default:
                    source = "SOURCE_Default";
            //        break;
            }
            
            Map<String, Person> persons = new HashMap<>();
            if ("SOURCE_Default".equals(source))  
                {
                    
                    if ("*".equals(name_key)) {
                        persons = DataStore.getInstance().getPersons_All();
                    }
                    else 
                    {
                        Person person = DataStore.getInstance().getPerson(name_key);
//                    Map<String, Person> persons = new HashMap<>();
                    persons.put(name_key, person);
                    }
                }
                else 
                {
                    //DataStore dataStore =  DataStore(source);
                    if ("*".equals(name_key)) {
                        persons = new DataStore(source).getPersons_All();
                    }
                    else 
                    {
                        Person person = new DataStore(source).getPerson(name_key);
//                    Map<String, Person> persons = new HashMap<>();
                        persons.put(name_key, person);
                    }
                }
                    
//		Person person = DataStore.getInstance().getPerson(name_key);
                
                for (Map.Entry<String, Person> person_entry : persons.entrySet()) {
//                   String key = person_entry.getKey();
//                   String val = person_entry.getValue();
//                   System.out.println("name " + key + " " +val);
                
//                   if (!(("*".equals(name_key)) || (person_entry.getKey().equals(name_key))))
//                        break;
                   Person person = person_entry.getValue(); //DataStore.getInstance().getPerson(key);
                    String json = "{\n";
//                   System.out.println("person " + person.getName());
                   if(null != person){
			//String json = "{\n";
			json += "\"name\": " + JSONObject.quote(person.getName()) + ",\n";
			json += "\"about\": " + JSONObject.quote(person.getAbout()) + ",\n";
			json += "\"birthYear\": " + person.getBirthYear() + ",\n";
                        json += "\"password\": " + JSONObject.quote(person.getPassword()) + ",\n";
                        json += "\"favoriteColor\": " + JSONObject.quote(person.getFavoriteColor()) + "\n";
			json += "}";
                        System.out.println("json " + json);
			response.getOutputStream().println(json);
                    }
                    else{
			//That person wasn't found, so return an empty JSON object. We could also return an error.
			json = "{}";
                        //response.getOutputStream().println(json);
                        //System.out.println("response.getOutputStream(). " );
                    }   
                }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        //request.getAttribute("name");
        System.out.println("post. ");
        String authHeader = request.getHeader("authorization");
	String encodedAuth = authHeader.substring(authHeader.indexOf(' ')+1);
        
//        System.out.println(" encodedAuth  " + encodedAuth);
//        String decodedAuth = new String(Base64.getDecoder().decode(encodedAuth)); //token if not password-based
//        System.out.println(" decodedAuth  " + decodedAuth);
//        String username = decodedAuth.substring(0, decodedAuth.indexOf(':'));
//        System.out.println(" username  " + username);
//	String password = decodedAuth.substring(decodedAuth.indexOf(':')+1);
//        System.out.println("password " + password);
             
        String  inputData = "";
        String nameToEdit=null;
        String about=null;
        String birthYear=null;
        String password=null;
        String favoriteColor=null;
        try (Scanner scanner = new Scanner(request.getInputStream())) {
        //The order of the parameters is nametoedit, birthYear, about and password. 
        //dont change the order
        
            while(scanner.hasNextLine() ){
                inputData += scanner.nextLine();
                //jsonString += jsonData.substring(jsonData.lastIndexOf("jsonData=")+9);
                //System.out.println("nameToEdit " + inputData + " " + 
                //inputData.substring(inputData.lastIndexOf("name=")+5) + " "  +
                //inputData.substring(inputData.lastIndexOf("birthYear=")+10));

                nameToEdit = inputData.substring(inputData.lastIndexOf("name=")+5,
                                                 inputData.lastIndexOf("birthYear=")-1);
                
                
                
                System.out.println("nameToEdit " + nameToEdit);

//                System.out.println("birthYear " + inputData + " " + 
//                         inputData.substring(inputData.lastIndexOf("birthYear=")+10) + " "  +
//                         inputData.substring(inputData.lastIndexOf("about=")+6));
                //
                String birthYear_temp = inputData.substring(inputData.lastIndexOf("birthYear=")+10,
                                                            inputData.lastIndexOf("about=")-1);
                birthYear = URLDecoder.decode(birthYear_temp,"UTF-8").replace("'", ""); //decoded string
                
                System.out.println("birthYear 2 "  + birthYear);
                //inputData.substring(inputData.lastIndexOf("birthYear=")+10,inputData.lastIndexOf("about=")-1));
                //int bday = Integer.parseInt(inputData.substring(inputData.lastIndexOf("birthYear=")+10,inputData.lastIndexOf("about=")-1));
                //System.out.println("birthYear 2 '" + bday + "'");
                
//                System.out.println("about " + inputData + " " + 
//                         inputData.substring(inputData.lastIndexOf("about=")+6) + " "  +
//                         inputData.substring(inputData.lastIndexOf("password=")+9));
//                
//                System.out.println("about 2 "  + 
//                         inputData.substring(inputData.lastIndexOf("about=")+6,
//                                             inputData.lastIndexOf("password=")-1).replace("+", " "));

                about = inputData.substring(inputData.lastIndexOf("about=")+6,
                                             inputData.lastIndexOf("password=")-1).replace("+", " ");
                
                System.out.println("inputData.lastIndexOf(\"about=\")+6 " + inputData.lastIndexOf("about=")+6);
                System.out.println("inputData.lastIndexOf(\"password=\")-1 " + inputData.lastIndexOf("about=")+6);
                System.out.println("about " + about);

//                System.out.println("password " +  
//                         inputData.substring(inputData.lastIndexOf("password=")+9).replace("+", " ")); //+ " "  
//                
                        
//                password = inputData.substring(inputData.lastIndexOf("password=")+9).replace("+", " ");

                System.out.println("password " +  
                         inputData.substring(inputData.lastIndexOf("password=")+9,
                                             inputData.lastIndexOf("favoriteColor=")-1).replace("+", " ")); //+ " "  


                password = inputData.substring(inputData.lastIndexOf("password=")+9,
                                             inputData.lastIndexOf("favoriteColor=")-1).replace("+", " ");

                System.out.println("favoriteColor " +  
                         inputData.substring(inputData.lastIndexOf("favoriteColor=")+14).replace("+", " ")); 
                

//                favoriteColor = inputData.substring(inputData.lastIndexOf("favoriteColor=")+14).replace("+", " ");

                
                System.out.println("favoriteColor " +  
                         inputData.substring(inputData.lastIndexOf("favoriteColor=")+14,
                                             inputData.lastIndexOf("token=")-1).replace("+", " ")); //+ " "  
                
                        
                favoriteColor = inputData.substring(inputData.lastIndexOf("favoriteColor=")+14, 
                                               inputData.lastIndexOf("token=")-1).replace("+", " ");

//                String token = inputData.substring(inputData.lastIndexOf("token=")+6).replace("+", " ");
                
                
            }
            scanner.close();
            
            System.out.println("inputData 2 " + inputData);
            
            String source_key = "SOURCE_Default"; //request.getHeader("source"); 
            
            
            //save to clent source database
//            DatabaseConnection currInstance = DatabaseConnection.getInstance();
            DBConnectPerson currInstance = DBConnectPerson.getInstance();

            boolean exists = currInstance.chkPersonIfExists(nameToEdit);        
            if (!exists){ 
                System.out.println("currInstance.addPerson " + nameToEdit);
                currInstance.addPerson(nameToEdit, about, Integer.parseInt(birthYear), password, favoriteColor);
//                DataStore.getInstance_source().putPerson(new Person(nameToEdit));
//                DataStore.getInstance().putPerson(new Person(nameToEdit));
                
//                Person personToEdit = DataStore.getInstance_source().putPerson(nameToEdit);
                DataStore.getInstance_source().putPerson(new Person(nameToEdit,about, Integer.parseInt(birthYear), password, favoriteColor) );
                DataStore.getInstance().putPerson(new Person(nameToEdit,about, Integer.parseInt(birthYear), password, favoriteColor) );
            
                System.out.println("about " + about);
                //saving to hashmap
//                personToEdit.setAbout(about);
//                System.out.println("birthYear " + birthYear);
//                personToEdit.setBirthYear(Integer.parseInt(birthYear));
//                personToEdit.setFavoriteColor(favoriteColor);
//                DataStore.getInstance().putPerson(personToEdit);
//                DataStore.getInstance_source().putPerson(personToEdit);
            
//                System.out.println("personToEdit x " + personToEdit + " " + DataStore.getInstance_source().getPerson(personToEdit.getName()).getAbout());
                

            }
            else{
                 System.out.println("currInstance.editPerson " + nameToEdit);
                 response.sendError(1001, "Record already exists.");
                 //return;
                 //currInstance.editPerson(nameToEdit, about, Integer.parseInt(birthYear), password);
            }
            
                        //response.sendRedirect(request.getRequestURI()); //"/posts");

        } catch (IOException ex) {
            Logger.getLogger(PersonServlet_3.class.getName()).log(Level.SEVERE, null, ex);
        }    
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        //request.getAttribute("name");
        System.out.println("post. ");
        String authHeader = request.getHeader("authorization");
	String encodedAuth = authHeader.substring(authHeader.indexOf(' ')+1);
        
        System.out.println(" encodedAuth  " + encodedAuth);
        String decodedAuth = new String(Base64.getDecoder().decode(encodedAuth)); //token if not password-based
        System.out.println(" decodedAuth  " + decodedAuth);
        String username = decodedAuth.substring(0, decodedAuth.indexOf(':'));
        System.out.println(" username  " + username);
	String password = decodedAuth.substring(decodedAuth.indexOf(':')+1);
        System.out.println("password " + password);
             
        //check if token exists
        System.out.println("post.. authHeader " + authHeader);
//        String username = TokenStore.getInstance().getUsername("ce84e910-86bd-483a-85ac-7de62d1d6f6f");//encodedAuth);
        //String username = "Ada";
//        System.out.println("post. username " + username);
        //request.getInputStream();
//        if (username == null)
//        {
//            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
//            return;
//        }
        
//	String decodedAuth = new String(Base64.getDecoder().decode(encodedAuth));
//	String username = decodedAuth.substring(0, decodedAuth.indexOf(':'));

//	String password = decodedAuth.substring(decodedAuth.indexOf(':')+1);
	
        
                
//        String nameToEdit = request.getParameter("name");
//        System.out.println("post. nameToEdit " + nameToEdit);
//	String about = request.getParameter("about");
//        System.out.println("post. about " + about);
//	int birthYear = Integer.parseInt(request.getParameter("birthYear"));
//        System.out.println("post. birthYear " + birthYear);
//        
        

        String  inputData = "";
        String nameToEdit=null;
        String about=null;
        String birthYear=null;
        String favoriteColor=null;
//        String password=null;
//        String username=null;
        
        try (Scanner scanner = new Scanner(request.getInputStream())) {
        //The order of the parameters is nametoedit, birthYear, about and password. 
        //dont change the order
        
            while(scanner.hasNextLine() ){
                inputData += scanner.nextLine();
                String username_token = TokenStore.getInstance().getUsername(inputData.substring(inputData.lastIndexOf("token=")+6));//encodedAuth);
                
                
                System.out.println("username " + username + " token " + inputData.substring(inputData.lastIndexOf("token=")+6));
                System.out.println("username_token "+ username_token);
                //token is invalid or expired
                if(username_token == null){
                    TokenStore.TokenData token =  TokenStore.getInstance().getTokenitem(username);
                    System.out.println("TokenStore.TokenData token  "+ token);
                    if (token==null) 
                    {
                        response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                        return;
                    }
                    
                    
                }
                
                //jsonString += jsonData.substring(jsonData.lastIndexOf("jsonData=")+9);
                //System.out.println("nameToEdit " + inputData + " " + 
                //inputData.substring(inputData.lastIndexOf("name=")+5) + " "  +
                //inputData.substring(inputData.lastIndexOf("birthYear=")+10));

                nameToEdit = inputData.substring(inputData.lastIndexOf("name=")+5,
                                                 inputData.lastIndexOf("birthYear=")-1);
                
                
                
                System.out.println("nameToEdit " + nameToEdit);

//                System.out.println("birthYear " + inputData + " " + 
//                         inputData.substring(inputData.lastIndexOf("birthYear=")+10) + " "  +
//                         inputData.substring(inputData.lastIndexOf("about=")+6));
                //
                String birthYear_temp = inputData.substring(inputData.lastIndexOf("birthYear=")+10,inputData.lastIndexOf("about=")-1);
                birthYear = URLDecoder.decode(birthYear_temp,"UTF-8").replace("'", ""); //decoded string
                
                System.out.println("birthYear 2 "  + birthYear);
                //inputData.substring(inputData.lastIndexOf("birthYear=")+10,inputData.lastIndexOf("about=")-1));
                //int bday = Integer.parseInt(inputData.substring(inputData.lastIndexOf("birthYear=")+10,inputData.lastIndexOf("about=")-1));
                //System.out.println("birthYear 2 '" + bday + "'");
                
//                System.out.println("about " + inputData + " " + 
//                         inputData.substring(inputData.lastIndexOf("about=")+6) + " "  +
//                         inputData.substring(inputData.lastIndexOf("password=")+9));
//                
//                System.out.println("about 2 "  + 
//                         inputData.substring(inputData.lastIndexOf("about=")+6,
//                                             inputData.lastIndexOf("password=")-1).replace("+", " "));

                about = inputData.substring(inputData.lastIndexOf("about=")+6,
                        inputData.lastIndexOf("password=")-1).replace("+", " ");
                
                System.out.println("password " +  
                         inputData.substring(inputData.lastIndexOf("password=")+9,
                                             inputData.lastIndexOf("favoriteColor=")-1).replace("+", " ")); //+ " "  
           
                password = inputData.substring(inputData.lastIndexOf("password=")+9,
                                             inputData.lastIndexOf("favoriteColor=")-1).replace("+", " ");

//                password = inputData.substring(inputData.lastIndexOf("password=")+9,
//                        inputData.lastIndexOf("token=")-1).replace("+", " ");        
                
//              password = inputData.substring(inputData.lastIndexOf("password=")+9).replace("+", " "); 

                System.out.println("favoriteColor " +  
                         inputData.substring(inputData.lastIndexOf("favoriteColor=")+14,
                                             inputData.lastIndexOf("token=")-1).replace("+", " "));

                favoriteColor = inputData.substring(inputData.lastIndexOf("favoriteColor=")+14,
                                             inputData.lastIndexOf("token=")-1).replace("+", " ");

                System.out.println("token " +  inputData.substring(inputData.lastIndexOf("token=")+6)); 

                String token = inputData.substring(inputData.lastIndexOf("token=")+6); 
            }
            scanner.close();
            
            System.out.println("inputData 2 " + inputData);
            
            String source_key = request.getHeader("source");
            System.out.println("personToEdit "  +  source_key);
            Person personToEdit;
            Person loggedInPerson;
            if (("SOURCE_Client".equals(source_key)) || (source_key == "SOURCE_Default"))
            {
               // System.out.println("personToEdit 0 " + personToEdit.getName());
//                personToEdit = new DataStore(source_key).getPerson(nameToEdit);
                personToEdit = DataStore.instance_source.getPerson(nameToEdit);
                System.out.println("personToEdit 1 " + personToEdit.getName() + " " + source_key + " " + username);
//                loggedInPerson = new DataStore(source_key).getPerson(username);
                loggedInPerson = DataStore.instance_source.getPerson(username);
                System.out.println("loggedInPerson 12 " + loggedInPerson.getName());
            }
            else
                {
                personToEdit = DataStore.getInstance().getPerson(nameToEdit);
                System.out.println("personToEdit 2 " + personToEdit.getName());
                loggedInPerson = DataStore.getInstance().getPerson(username);
                System.out.println("loggedInPerson 2 " + loggedInPerson.getName());
            }
                
            
            //make sure user is in our data
            System.out.println("loggedInPerson personToEdit " + loggedInPerson.getName() + " " + personToEdit.getName());
            if(personToEdit == null || loggedInPerson == null){
                System.out.println("response.sendError 0" + HttpServletResponse.SC_UNAUTHORIZED);
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
            }
        
            //don't let users edit other users data/record
            System.out.println("loggedInPerson nameToEdit " + loggedInPerson.getName() + " " + nameToEdit);
            
            if(!nameToEdit.equals(loggedInPerson.getName())){
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                System.out.println("response.sendError 1 " + HttpServletResponse.SC_UNAUTHORIZED);
		return;
            }
        
//        //make sure password is valid
//	//use hashed passwords in real life!
System.out.println("loggedInPerson password nameToEdit " + loggedInPerson.getPassword() + " " + password);
System.out.println("nameToEdit " + " " + password);

	if(!password.equalsIgnoreCase(loggedInPerson.getPassword())){
            System.out.println("response.sendError 2 " + HttpServletResponse.SC_UNAUTHORIZED);
            System.out.println("loggedInPerson password nameToEdit " + loggedInPerson.getPassword() + " " + password);
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}

            System.out.println("about " + about);
            //if we made it here, everything is okay, save the user
            //loggedInPerson.setAbout(about); personToEdit
            personToEdit.setAbout(about);
            System.out.println("birthYear " + birthYear);
            personToEdit.setBirthYear(Integer.parseInt(birthYear));
            
            System.out.println("birthYear after " + birthYear);
            personToEdit.setFavoriteColor(favoriteColor);
            //loggedInPerson.setPassword(password);
        //	DataStore.getInstance().putPerson(new Person(nameToEdit, about, birthYear, password));
            DataStore.getInstance().putPerson(personToEdit);
            DataStore.getInstance_source().putPerson(personToEdit);
            System.out.println("personToEdit x " + personToEdit + " " + DataStore.getInstance().getPerson(personToEdit.getName()).getAbout());
            System.out.println("personToEdit xx " + personToEdit + " " + DataStore.getInstance_source().getPerson(personToEdit.getName()).getAbout());
            if (("SOURCE_Client".equals(source_key)) || ("SOURCE_Default".equals(source_key)))
            {
                DBConnectPerson currInstance = DBConnectPerson.getInstance();
                //currInstance.addPersonStatement.getConnection();
            
                boolean exists = currInstance.chkPersonIfExists(nameToEdit);        
                if (!exists){ 
                    System.out.println("currInstance.addPerson " + nameToEdit);
                    currInstance.addPerson(nameToEdit, about, Integer.parseInt(birthYear), password, favoriteColor);
                }
                else{
                    System.out.println("currInstance.editPerson " + nameToEdit);
                    currInstance.editPerson(nameToEdit, about, Integer.parseInt(birthYear), password, favoriteColor);
                }
            }
            //response.sendRedirect(request.getRequestURI()); //"/posts");
                
                
            
        } catch (IOException ex) {
            Logger.getLogger(PersonServlet_3.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        //request.getAttribute("name");
        System.out.println("post. ");
        String authHeader = request.getHeader("authorization");
	String encodedAuth = authHeader.substring(authHeader.indexOf(' ')+1);
        
        System.out.println(" encodedAuth  " + encodedAuth);
        String decodedAuth = new String(Base64.getDecoder().decode(encodedAuth)); //token if not password-based
        System.out.println(" decodedAuth  " + decodedAuth);
        String username = decodedAuth.substring(0, decodedAuth.indexOf(':'));
        System.out.println(" username  " + username);
	String password = decodedAuth.substring(decodedAuth.indexOf(':')+1);
        System.out.println("password " + password);
             
        String  inputData = "";
        String nameToDelete=null;

        if(username == null){
            TokenStore.TokenData token =  TokenStore.getInstance().getTokenitem(username);
            if (token==null){ 
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                //return;
            }
        }

                
//        try (Scanner scanner = new Scanner(request.getInputStream())) {
//        //The order of the parameters is nametoedit, birthYear, about and password. 
//        //dont change the order
//        
//            while(scanner.hasNextLine() ){
//                inputData += scanner.nextLine();
//                String username_token = TokenStore.getInstance().getUsername(inputData.substring(inputData.lastIndexOf("token=")+6));//encodedAuth);
//                System.out.println("username " + username + " token " + inputData.substring(inputData.lastIndexOf("token=")+6));
//                //token is invalid or expired
//                if(username_token == null){
//                    TokenStore.TokenData token =  TokenStore.getInstance().getTokenitem(username);
//                    if (token==null) 
//                    {
//                        response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
//                        return;
//                    }
//                    
//                    
//                }
//                
//            }
//            scanner.close();
            nameToDelete = username;
            System.out.println("nameToDelete " + nameToDelete);
                
            System.out.println("inputData 2 " + inputData);
            
            String source_key = request.getHeader("source");
            System.out.println("personToDelete "  +  source_key);
            Person personToDelete = null;
            Person loggedInPerson;
            if (("SOURCE_Client".equals(source_key)) || ("SOURCE_Default".equals(source_key)))
            {
                //System.out.println("personToDelete 1 " + personToDelete.getName());
//                personToDelete = new DataStore(source_key).getPerson(nameToDelete);
                personToDelete = DataStore.getInstance_source().getPerson(nameToDelete);
                
                System.out.println("personToDelete 1 " + personToDelete.getName() + " " + source_key + " " + username);
//                loggedInPerson = new DataStore(source_key).getPerson(username);
                loggedInPerson = DataStore.getInstance_source().getPerson(username);
                
                System.out.println("loggedInPerson 1 " + loggedInPerson.getName());
            }
            else
                {
                personToDelete = DataStore.getInstance().getPerson(nameToDelete);
                System.out.println("personToEdit 2 " + personToDelete.getName());
                loggedInPerson = DataStore.getInstance().getPerson(username);
                System.out.println("loggedInPerson 2 " + loggedInPerson.getName());
            }
                
            
            //make sure user is in our data
            if(personToDelete == null || loggedInPerson == null){
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
            }
        
            //don't let users edit other users data/record
            if(!nameToDelete.equals(loggedInPerson.getName())){
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
            }
        
//        //make sure password is valid
//	//use hashed passwords in real life!
	if(!password.equalsIgnoreCase(loggedInPerson.getPassword())){
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}

            //if we made it here, everything is okay, save the user
            //loggedInPerson.setAbout(about); personToEdit
            DataStore.getInstance().removePerson(personToDelete);
            DataStore.getInstance_source().removePerson(personToDelete);
            
            if (("SOURCE_Client".equals(source_key)) || ("SOURCE_Default".equals(source_key)))
            {
                DBConnectPerson currInstance = DBConnectPerson.getInstance();
                //currInstance.addPersonStatement.getConnection();
            
                boolean exists = currInstance.deletePersonIfExists(nameToDelete);        
                if (!exists){ 
                    System.out.println("currInstance.removePerson " + nameToDelete);
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    
                }
                
            }
            //response.sendRedirect(request.getRequestURI()); //"/posts");
                
                
            
//        } catch (IOException ex) {
//            Logger.getLogger(PersonServlet_2.class.getName()).log(Level.SEVERE, null, ex);
//        }
        
    }
    
    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Person servlet ";
    }// </editor-fold>
}