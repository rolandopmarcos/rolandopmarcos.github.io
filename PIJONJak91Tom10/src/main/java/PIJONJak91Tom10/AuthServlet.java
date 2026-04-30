/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package PIJONJak91Tom10;

//import com.rolpmarjcplus.pijon.*;
import java.io.IOException;
import java.util.Base64;

//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthServlet extends HttpServlet {
    
	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
            System.out.println("begin doposting mine" );
            String authHeader = request.getHeader("authorization");
            
            System.out.println(" authHeader  " + authHeader);
            String encodedAuth = authHeader.substring(authHeader.indexOf(' ')+1);
            System.out.println(" encodedAuth  " + encodedAuth);
            String decodedAuth = new String(Base64.getDecoder().decode(encodedAuth)); //token if not password-based
            System.out.println(" decodedAuth  " + decodedAuth);
            String username = decodedAuth.substring(0, decodedAuth.indexOf(':'));
            System.out.println(" username  " + username);
	    String password = decodedAuth.substring(decodedAuth.indexOf(':')+1);
             System.out.println("password " + password);
            
            String source_key = request.getHeader("source");
            System.out.println("source key " + source_key);
            
            //String source = "SOURCE_Default" ;
            
            
            //Person loggedInPerson = DataStore.getInstance().getPerson(username);
            //System.out.println("loggedInPerson " + loggedInPerson + " " + username);
            
//            Person loggedInPerson = switch (source_key) {
//                case "SOURCE_Client", "SOURCE_Default" -> new DataStore(source_key).getPerson(username);
//                default -> DataStore.getInstance().getPerson(username);
//            };
//            System.out.println("loggedInPerson " + loggedInPerson + " " + username);
            
            Person loggedInPerson = null; //DataStore.getInstance().getPerson(username);
            
            if (("SOURCE_Client".equals(source_key)) || ("SOURCE_Default".equals(source_key)))
            {
                    System.out.println("source key 1 " + source_key + " " + username);
                    loggedInPerson = new DataStore(source_key).getPerson(username);
                    System.out.println("source loggedInPerson " + loggedInPerson + " " + username);
            }
            else 
            {
                    System.out.println("source key 2 " + source_key + " " + username);
                    loggedInPerson = DataStore.getInstance().getPerson(username);
                    System.out.println("source loggedInPerson  2 "  + loggedInPerson + " " + username);
            }
            
            
                    
            //make sure user is in our data
            if(loggedInPerson == null){
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
		return;
            }

		
//		//make sure password is valid
//		//use hashed passwords in real life!
                
                    if(!password.equalsIgnoreCase(loggedInPerson.getPassword())){
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
			return;
                    }
                    
                

                String token = TokenStore.getInstance().putToken(username);
                
                System.out.println("token username " + username + " " + token);
		
		//the body of the response is just the token
		response.getOutputStream().print(token);
                
                System.out.println("response.getOutputStream() " + username + " " + token);
                
	}

}