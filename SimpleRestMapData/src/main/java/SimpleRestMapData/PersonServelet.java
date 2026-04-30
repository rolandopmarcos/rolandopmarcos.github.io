/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package SimpleRestMapData;

import java.io.IOException;
import java.io.PrintWriter;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;


import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.annotation.WebServlet;

import  org.json.JSONObject;
/**
 *
 * @author rolando
 */
@WebServlet(name = "PersonServelet", urlPatterns = {"/PersonServelet"})
public class PersonServelet extends HttpServlet {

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
        response.setContentType("text/html;charset=UTF-8");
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
        System.out.println(" doget y" );
            
        //processRequest(request, response);
//        String requestUrl = request.getRequestURI();
//                System.out.println("requestUrl " + requestUrl);
//                System.out.println(requestUrl.substring("/SimpleRestMapData/people".length()));
//		String name = requestUrl.substring("/SimpleRestMapData/people".length());
//                String name = requestUrl.substring(requestUrl.length());
//            String name_0 = request.getRequestURI().substring(request.getContextPath().length()); 
    
            String name_key = request.getRequestURI().substring(request.getRequestURI().lastIndexOf("/")+1);
    
            String source = "SOURCE_Default" ;
            
            switch (name_key) 
            {
                case "SOURCE_Client": {
                    source = name_key;
                    name_key = request.getRequestURI().substring(0,request.getRequestURI().lastIndexOf("/")).substring(request.getRequestURI().substring(0,request.getRequestURI().lastIndexOf("/")).lastIndexOf("/")+1);
        }
                case "SOURCE_Default": {
                    source = name_key;
                    name_key = request.getRequestURI().substring(0,request.getRequestURI().lastIndexOf("/"))
                            .substring(request.getRequestURI()
                                    .substring(0,request.getRequestURI().lastIndexOf("/")).lastIndexOf("/")+1);
        }
                default: source = "SOURCE_Default";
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
                        json += "\"password\": " + JSONObject.quote(person.getPassword()) + "\n";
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
        
        System.out.println("post. ");
        String authHeader = request.getHeader("authorization");
	String encodedAuth = authHeader.substring(authHeader.indexOf(' ')+1);
        //check if token exists
        System.out.println("post. authHeader " + authHeader);
        //String username = TokenStore.getInstance().getUsername("ce84e910-86bd-483a-85ac-7de62d1d6f6f");//encodedAuth);
        //String username = null; 
        
        //System.out.println("post. username " + username);
        request.getInputStream();
//        if (username == null)
//        {
//            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
//            return;
//        }

/** **/
	String decodedAuth = new String(Base64.getDecoder().decode(encodedAuth));
	String username = decodedAuth.substring(0, decodedAuth.indexOf(':'));

	//String password = decodedAuth.substring(decodedAuth.indexOf(':')+1);
	
        //token is invalid or expired
	if(username == null){
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
	}
/** **/

        String nameToEdit = request.getParameter("name");
        System.out.println("post. nameToEdit " + nameToEdit);
	String about = request.getParameter("about");
        System.out.println("post. about " + about);
	int birthYear = Integer.parseInt(request.getParameter("birthYear"));
        System.out.println("post. birthYear " + birthYear);
        
        String source = request.getHeader("source");
        Person personToEdit   = DataStore.getInstance().getPerson(nameToEdit);
        Person loggedInPerson = DataStore.getInstance().getPerson(username);
            
//        if ((source == "SOURCE_Client") || (source == "SOURCE_Default")) 
//        {
//            personToEdit = DataStore(source).getInstance().getPerson(nameToEdit);
//            loggedInPerson = new DataStore(source).getInstance().getPerson(username);
//        }
//        else  
//        {
//            personToEdit = DataStore..getPerson(nameToEdit);
//            loggedInPerson = new DataStore(source).getInstance().getPerson(username);
//        }
        
//	if(personToEdit != null && personToEdit.getPassword().equals(password)){
//		DataStore.getInstance().putPerson(new Person(name, about, birthYear, password));
//	}
//	else{
//		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
//	}
        //make sure user is in our data
	if(personToEdit == null || loggedInPerson == null){
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}
        
        //don't let users edit other users
	if(!nameToEdit.equals(loggedInPerson.getName())){
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}
        
//        //make sure password is valid
//	//use hashed passwords in real life!
//	if(!password.equalsIgnoreCase(loggedInPerson.getPassword())){
//		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
//		return;
//	}

        //if we made it here, everything is okay, save the user
        loggedInPerson.setAbout(about);
        loggedInPerson.setBirthYear(birthYear);
        //loggedInPerson.setPassword(password);
//	DataStore.getInstance().putPerson(new Person(nameToEdit, about, birthYear, password));
        DataStore.getInstance().putPerson(loggedInPerson);
        
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}