/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simpleclientappjsf;

//import java.io.IOException;
//import java.io.OutputStreamWriter;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.net.URLEncoder;
//import java.util.Base64;
//import java.util.Scanner;
//import org.json.JSONObject;
//
/**
 *
 * @author rolando
 */
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
import java.io.IOException;

import java.io.OutputStreamWriter;
        
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Base64;
import java.util.Scanner;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;

public class RestAPIClientPersonData {

	public static void main(String[] args) throws IOException{
		
            CloseableHttpClient httpClient = HttpClients.createDefault();
             HttpGet request = new HttpGet("http://localhost:8080/SimpleRestMapData/people/Ada" );

             try (CloseableHttpResponse response = httpClient.execute(request)) {
                 String responseBody = EntityUtils.toString(response.getEntity());
                 System.out.println("response " + responseBody); 
             }
			String name = "Ada";
                        String jsonString = getPersonData(name);
			JSONObject jsonObject = new JSONObject(jsonString);
                        if (!jsonObject.isEmpty()) 
                        {        
                            
                        Integer birthYear = jsonObject.getInt("birthYear");
                        System.out.println("birthYear " + birthYear);
			System.out.println(name + " was born in " + birthYear + ".");
                        System.out.println("birthYear " + birthYear);
			
			String about = jsonObject.getString("about");
			System.out.println(about);
                        System.out.println("about " + about);
                        }
                else
                            System.out.println("No record found. " + jsonString);
                
		}
        
//		else if("set".equalsIgnoreCase(getOrSet)){
//			System.out.println("Whose info do you want to set?");
//			System.out.println("(Type a person's name now.)");
//			String name = scanner.nextLine();
//			
//			System.out.println("When was " + name + " born?");
//			System.out.println("(Type a year now.)");
//			String birthYear = scanner.nextLine();
//			
//			System.out.println("Can you tell me about " + name + "?");
//			System.out.println("(Type a sentence now.)");
//			String about = scanner.nextLine();
//			
//                        System.out.println("Enter a password for " + name );
//			System.out.println("(Type in password now.)");
//			String password = scanner.nextLine();
//			
//			setPersonData(name, birthYear, about, password);
//		}
//		
//		scanner.close();
//		
//		System.out.println("Thanks for using PICLER.");
//		
//	}
//	
	public static String getPersonData(String name) throws IOException{

                //URL url = new URL("http://localhost:9080/SimpleRestMapData/people/" + name);
                HttpURLConnection connection = (HttpURLConnection) new URL("http://localhost:9080/SimpleRestMapData/people_/" + name).openConnection();
//		HttpURLConnection connection = (HttpURLConnection) new URL("http://localhost:9080/SimpleRestClientMapData/people/" + name).openConnection();
		
		connection.setRequestMethod("GET");
                connection.setRequestProperty("source", "SOURCE_MYSQL");
                
		int responseCode = connection.getResponseCode();
                //connection.setDoOutput(true); 
                
                
            
		if(responseCode == 200){
//                        System.out.println("connection.getContent() " + connection.getContent());
//                        System.out.println("connection.getContentType() " + connection.getContentType());
//                        System.out.println("connection.getContentLength() " + connection.getContentLength());
//                       
                    //connection.setDoOutput(true);
                    
            
                    String response = "";
//                    try (BufferedReader in = new BufferedReader(
//                            new InputStreamReader(
//                                    connection.getInputStream()))) {
//                        while ((response = in.readLine()) != null) {
//                            System.out.println("in.readLine() " + response );
//                            response += in.readLine();
//                            response += "\n";
//                        }
//                    }
//            
//
//                    return response;
                        
//			Scanner scanner = new Scanner(connection.getInputStream());
//			while(scanner.hasNextLine()){
//				response += scanner.nextLine();
//				response += "\n";
//			}
//			scanner.close();
//
//			return response;
                    try (Scanner scanner = new Scanner(connection.getInputStream())) {
                       while(scanner.hasNextLine() ){
                           
                           response += scanner.nextLine();
                           response += "\n";
                           System.out.println("response " + response);
                        }
                       System.out.println("response 2 " + response);
                        scanner.close();
                       
                    }
                       return response;
                    
		}
                // an error happened
		return null;
	}

	public static void setPersonData(String name, String birthYear, String about, String password) throws IOException{
            HttpURLConnection connection = (HttpURLConnection) new URL("http://localhost:9080/SimpleRestMapData/people/" + name).openConnection();
//            HttpURLConnection connection = (HttpURLConnection) new URL("http://localhost:9080/SimpleRestClientMapData/people/" + name).openConnection();

            connection.setRequestMethod("POST");
                
            String authString = name + ":" + password;
            String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes());
            String authHeader = "Basic " + encodedAuth;
            connection.setRequestProperty ("Authorization", authHeader);
        
		
		String postData = "name=" + URLEncoder.encode(name);
		postData += "&about=" + URLEncoder.encode(about);
		postData += "&birthYear=" + birthYear;
		
		connection.setDoOutput(true);
	    
                OutputStreamWriter wr = new OutputStreamWriter(connection.getOutputStream());
                wr.write(postData);
                wr.flush();
		
		int responseCode = connection.getResponseCode();
		if(responseCode == 200){
			System.out.println("POST was successful.");
		}
//		else if(responseCode == 401){
//                        
//			System.out.println("Wrong password.");
//		}
	}
}

    
