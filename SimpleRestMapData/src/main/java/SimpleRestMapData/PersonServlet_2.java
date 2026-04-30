package SimpleRestMapData;

import java.io.IOException;
import java.io.PrintWriter;

//import javax.servlet.annotation.WebServlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//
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
@WebServlet(name = "PersonServlet_2", urlPatterns = {"/PersonServlet_2"})
public class PersonServlet_2 extends HttpServlet {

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
        String  inputData2 = "";
        String nameToEdit=null;
        String about=null;
        String birthYear=null;
        String password=null;
        String username=null;
        
        try (Scanner scanner = new Scanner(request.getInputStream())) {
        //The order of the parameters is nametoedit, birthYear, about and password. 
        //dont change the order
        
            while(scanner.hasNextLine() ){
                inputData += scanner.nextLine();
                username = TokenStore.getInstance().getUsername(inputData.substring(inputData.lastIndexOf("token=")+6));//encodedAuth);
                System.out.println("username " + username + " token " + inputData.substring(inputData.lastIndexOf("token=")+6));
                //token is invalid or expired
                if(username == null){
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                    return;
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
                                             inputData.lastIndexOf("token=")-1).replace("+", " ")); //+ " "  
                
                        
                password = inputData.substring(inputData.lastIndexOf("password=")+9, 
                                               inputData.lastIndexOf("token=")-1).replace("+", " ");
                                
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
                personToEdit = new DataStore(source_key).getPerson(nameToEdit);
                System.out.println("personToEdit 1 " + personToEdit.getName() + " " + source_key + " " + username);
                loggedInPerson = new DataStore(source_key).getPerson(username);
                System.out.println("loggedInPerson " + loggedInPerson.getName());
            }
            else
                {
                personToEdit = DataStore.getInstance().getPerson(nameToEdit);
                System.out.println("personToEdit " + personToEdit.getName());
                loggedInPerson = DataStore.getInstance().getPerson(username);
                System.out.println("loggedInPerson " + loggedInPerson.getName());
            }
                
            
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

            System.out.println("about " + about);
            //if we made it here, everything is okay, save the user
            loggedInPerson.setAbout(about);
            System.out.println("birthYear " + birthYear);
            loggedInPerson.setBirthYear(Integer.parseInt(birthYear));
            System.out.println("birthYear after " + birthYear);
            //loggedInPerson.setPassword(password);
        //	DataStore.getInstance().putPerson(new Person(nameToEdit, about, birthYear, password));
            DataStore.getInstance().putPerson(loggedInPerson);
            System.out.println("loggedInPerson x " + loggedInPerson + " " + DataStore.getInstance().getPerson(loggedInPerson.getName()).getAbout());
            
            if (("SOURCE_Client".equals(source_key)) || ("SOURCE_Default".equals(source_key)))
            {
                DatabaseConnection currInstance = DatabaseConnection.getInstance();
                //currInstance.addPersonStatement.getConnection();
            
                boolean exists = currInstance.chkPersonIfExists(nameToEdit);        
                if (!exists){ 
                    System.out.println("currInstance.addPerson " + nameToEdit);
                    currInstance.addPerson(nameToEdit, about, Integer.parseInt(birthYear), password);
                }
                else{
                    System.out.println("currInstance.editPerson " + nameToEdit);
                    currInstance.editPerson(nameToEdit, about, Integer.parseInt(birthYear), password);
                }
            }
            //response.sendRedirect(request.getRequestURI()); //"/posts");
                
                
            
        } catch (IOException ex) {
            Logger.getLogger(PersonServlet_2.class.getName()).log(Level.SEVERE, null, ex);
        }
        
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