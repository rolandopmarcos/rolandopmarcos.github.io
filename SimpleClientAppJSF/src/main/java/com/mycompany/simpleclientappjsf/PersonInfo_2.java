/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simpleclientappjsf;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;
import org.apache.http.HttpEntity;
import org.apache.http.HttpRequest;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;

/**
 *
 * @author rolando
 */
public class PersonInfo_2 {
    
    public static final PersonInfo instance = new PersonInfo();
    private String inputName = null;
    public static PersonInfo getInstance(){
		return instance;
    }
    private String name ="Ada";
    private String name_1 = "Ada";
    private String password = null;
        
    private String about;
    private int birthYear;
        
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
    
    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public int getBirthYear() {
        return this.birthYear;
    }
    
    public void setAbout(String about) {
        this.about = about;
    }

    public String getAbout() {
        return this.about;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return this.password;
    }
    
    PersonInfo_2(){}
    
    PersonInfo_2(Properties props)
    { 
      this.props = props;
    }
    
    PersonInfo_2(String name, String password)
    { 
      this.name = name;
    }
  
    protected static Properties props = new Properties();
    
    public void setPersonInfoProps(Properties props) {
        this.props = props;
    }

    public Properties getPersonInfoProps() {
        return this.props;
    }
//    props.put("user", "root");
//    props.put("password", "admin");
//            
    
        
    public String logIn(Properties props) throws IOException{
        
        //name = "Ada";
//        props.put("name", "root");
//        props.put("password", "admin");
        
    
        String name = props.getProperty("name");
        String name_1 = props.getProperty("name_1");
        String password = props.getProperty("password"); //"password one";
        String source = props.getProperty("source"); //source = "SOURCE_Client";
        
        String authString = name + ':' + password;
        String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes()); //btoa(authString);
        
//                                
        String authHeader = "Basic " + encodedAuth;
        props.put("authorization",authHeader);
        props.put("encodedAuth", encodedAuth);
        props.put("logIn_fl",true);
            
            props.getProperty("authorization");
            props.getProperty("source");
            props.getProperty("encodedAuth");
            PersonInfo.getInstance().setPersonInfoProps(props);
            
            
        try {
        
        //check if authorized user 
        CloseableHttpResponse response  = httpClientRequestCall("POST", 
                                                                "http://localhost:9081/SimpleRestMapData/Auth"
                                                                );
        
        if (response.getStatusLine().getStatusCode() == 200 )
        {
            //String responseBody = EntityUtils.toString(response.getEntity());
            //String token = responseBody;
            //props.put("token", token);
            
            //props.getProperty("logi_fl");
            props.getProperty("logIn_fl");
            props.setProperty("logIn_fl", "true");
            props.getProperty("token");
            //props.put("token", token);
            PersonInfo.getInstance().setPersonInfoProps(props);
            String v_message = getPersonInfo(props);
            System.out.println("v_message " + v_message);
            
        }
        else if(response.getStatusLine().getStatusCode() == 401 )
        {
            
            return "Loginx failed! Try again.";
        }
        else 
        {
            return "failure";
        }    
             
        //return response.getStatusLine().getReasonPhrase() + " Login success. ";
        }
        catch(IOException e)
        {System.out.println(e.getMessage());}
       return  "success";
        
    } //logIn
    
    public static CloseableHttpResponse httpClientRequestCall(String httpRequestType, 
            String url) throws IOException{
        //Properties props
        if (httpRequestType == "POST"){
            List<NameValuePair> params = new ArrayList<>();
//            String json = "{\n";
//                   
//            //String json = "{\n";
//            json += "\"name\": " + JSONObject.quote(props.getProperty("name")) + ",\n";
//            json += "\"about\": " + JSONObject.quote(props.getProperty("about")) + ",\n";
//            json += "\"birthYear\": " + props.getProperty("birthYear") + ",\n";
//            json += "\"password\": " + JSONObject.quote(props.getProperty("password")) + "\n";
//            json += "}";
//            System.out.println("json " + json);
			
//            params.add(new BasicNameValuePair("jsonData",json));
            
            if (props.getProperty("name")!=null) 
            {
                params.add(new BasicNameValuePair("name",props.getProperty("name")));
            }

            if ((String)props.getProperty("birthYear")!= null)
            {
                params.add(new BasicNameValuePair("birthYear","'" +props.getProperty("birthYear")+"'"));
            }
            if (props.getProperty("about")!=null)
            {
                params.add(new BasicNameValuePair("about",props.getProperty("about")));
            }
            
            if (props.getProperty("password")!=null)
            {
                params.add(new BasicNameValuePair("password",props.getProperty("password"))); //PersonInfo.getInstance().getName()));
            }
            
            if (props.getProperty("token")!=null)
            {
                params.add(new BasicNameValuePair("token",props.getProperty("token"))); //PersonInfo.getInstance().getName()));
            }
//            if (props.getProperty("source")!=null)
//            {
//                params.add(new BasicNameValuePair("source",props.getProperty("source"))); //PersonInfo.getInstance().getName()));
//            }
            CloseableHttpResponse response = httpSendPost(url,params); 
            
            System.out.println("response = httpSendPost(url) ");
            
            return response; 
        }
        else if (httpRequestType == "GET"){
            CloseableHttpResponse response = httpSendGet(url); 
            System.out.println("response = httpSendGet(url) ");
            return response;
        }
        
        
        
        return null;
    }
    
    private static CloseableHttpResponse httpSendPost(String url,List<NameValuePair> params) throws IOException{
        
        CloseableHttpClient httpClient = HttpClients.createDefault(); 
                //HttpPost request = new HttpPost("http://localhost:9081/SimpleRestMapData/Auth" );
            HttpPost request = new HttpPost(url);
            
            request.setEntity(new UrlEncodedFormEntity(params));
            //
            request.addHeader("authorization", props.getProperty("authorization"));
            request.addHeader("Content-type", "application/x-www-form-urlencoded");
            request.addHeader("source", props.getProperty("source"));
                                
            
            //request.getHeaders("authorization")
            try { 
                CloseableHttpResponse response = httpClient.execute(request);
                
                String responseBody = EntityUtils.toString(response.getEntity());
                System.out.println("response " + responseBody); 
                String token = responseBody;
                props.put("token", token);
                PersonInfo.getInstance().setPersonInfoProps(props);
                
                return response;
            }
            catch (ClientProtocolException e){
                  System.err.println("Client Protocol Exception: " + e.getMessage());
                  e.printStackTrace();
                  }
            catch (IOException e){
                  System.err.println("IO Exception: " + e.getMessage());
                  e.printStackTrace();}
            finally{
                    try{ httpClient.close();
                    }
                    catch (IOException e){
                      System.err.println("Error closing http client: " + e.getMessage());
                      e.printStackTrace();
                    }
                    
                }
            
            return null;
        }
    private static CloseableHttpResponse httpSendGet(String url) throws IOException{
        
        CloseableHttpClient httpClient = HttpClients.createDefault(); 
                //HttpPost request = new HttpPost("http://localhost:9081/SimpleRestMapData/Auth" );
            HttpGet request = new HttpGet(url );
            
            request.addHeader("authorization", props.getProperty("authorization"));
            request.addHeader("source", props.getProperty("source"));

            try {   
//                (org.apache.http.client.methods.HttpGet) GET http://localhost:9080/SimpleRestMapData/people/Ada7/SOURCE_Client HTTP/1.1
//                "GET http://localhost:9080/SimpleRestMapData/people/Ada7/SOURCE_Client HTTP/1.1"
                CloseableHttpResponse response = httpClient.execute(request);
            
                //String responseBody = EntityUtils.toString(response.getEntity());
                //System.out.println("response x " + responseBody); 
                //
                return response;
            }
            catch (ClientProtocolException e){
                  System.err.println("Client {Protocol Exception: " + e.getMessage());
                  e.printStackTrace();}
            catch (IOException e){
                  System.err.println("IO Exception: " + e.getMessage());
                  e.printStackTrace();}
            finally{
                    try{ httpClient.close();
                    }
                    catch (IOException e){
                  System.err.println("Error closing http client: " + e.getMessage());
                  e.printStackTrace();
                    }
                    
                }
                           
        //    }
            
            return null;
        } 
          //CloseableHttpResponse httpSendGet
    
    
    public String getPersonInfo(Properties props) throws IOException{

        String authString = props.getProperty("name") + ':' + props.getProperty("password");
        String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes()); //btoa(authString);
        String authHeader = "Basic " + encodedAuth;

	//String decodedAuth = Base64.getDecoder()..getEncoder().encodeToString(authString.getBytes()); //decode token btoa(token);
        //var ajaxRequest = new XMLHttpRequest();
        //alert('login_fl = ' + login_fl);

        props.getProperty("logIn_fl");
        CloseableHttpResponse response;
        
  	if (props.getProperty("logIn_fl").toLowerCase() == "true")
        {
            response  = httpClientRequestCall("GET", "http://localhost:9081/SimpleRestMapData/people_2/" + props.getProperty("name") + '/' + props.getProperty("source"));
            //login_fl = false;
        }
        else{
            if ("".equals(props.getProperty("source")))
            {
                response  = httpClientRequestCall("GET", "http://localhost:9081/SimpleRestMapData/people/" + props.getProperty("name_1") );
            }
            else
            {
                response  = httpClientRequestCall("GET", "http://localhost:9081/SimpleRestMapData/people/" + props.getProperty("name_1") + '/' + props.getProperty("source"));
            }
            
            //CloseableHttpResponse response  = httpClientRequestCall('GET', 'http://localhost:9080/SimpleRestMapData/people/' + name_1 + '/' + props.source, props);
            //ajaxRequest.open('GET', 'http://localhost:9080/SimpleRestMapData/people/' + name_1 + '/' + source);
            String content = null;
            
            try {
                HttpEntity entity = response.getEntity();
                if (entity != null) {
                    content = EntityUtils.toString(entity);
                }
            }
            catch (IOException e){
                  System.err.println("IO Exception: " + e.getMessage());
                  e.printStackTrace();}
            finally{
                    try{ response.close();
                       }
                    catch (IOException e){
                       System.err.println("Error closing http client: " + e.getMessage());
                       e.printStackTrace();
                    }           
            }
            return content;
        }
        
        if (response.getStatusLine().getStatusCode() == 200 )
        {
            
            
            //String responseBody = EntityUtils.toString(response.getEntity());
            //String token = responseBody;
            //props.put("token", token);
            props.put("encodedAuth", encodedAuth);
            props.put("logIn_fl",true);
            PersonInfo.getInstance().setPersonInfoProps(props);
            
        }
        else if (response.getStatusLine().getStatusCode() == 401 )
        {
            
            return "Loginx failed! Try again.";
        }
        
    
//                // an error happened
        return null;
	} //getPersonData

        //public  String setPersonInfo(String name, String birthYear, String about, String password) throws IOException{
        
    public String setPersonInfo(Properties props) throws IOException{
        CloseableHttpResponse response = null;
        try {
            String authString = props.getProperty("name") + ':' + props.getProperty("password");
            String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes()); //btoa(authString);
            String authHeader = "Basic " + encodedAuth;
            
            props.put("authorization",authHeader);
            props.put("encodedAuth", encodedAuth);
            props.put("logIn_fl",false);
            PersonInfo.getInstance().setPersonInfoProps(props);
            
            response = httpClientRequestCall("POST", "http://localhost:9081/SimpleRestMapData/people_2/" + props.getProperty("name") );
            String content = null;
            String ret_message = null;
       
            
            if (response.getStatusLine().getStatusCode() == 200 )
            {
                System.out.println("POST was successful.");
                return ret_message = "POST was successful.";
            
            }
            else if (response.getStatusLine().getStatusCode() == 401 )
            {
                System.out.println("POST was unsuccessful.");
                return ret_message = "POST was unsuccessful. Unauthorized person";
            
            }
            else if (response.getStatusLine().getStatusCode() == 500 )
            {
                System.out.println("POST was unsuccessful.");
                return ret_message = "POST was unsuccessful. Internal server error";
            
            }
            else {
                System.out.println("POST was unsuccessful.");
                return ret_message = "POST was unsuccessful.";
            } 
        }
        catch (IOException e){
                  System.err.println("IO Exception: " + e.getMessage());
                  e.printStackTrace();}
        finally{
            try{
            response.close(); }
            catch (IOException e){
                System.err.println("Error closing http client: " + e.getMessage());
                e.printStackTrace();
                }           
            }
        return null;
//        String authString = props.getProperty("name") + ":" + props.getProperty("password");
//        String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes());
//        String authHeader = "Basic " + encodedAuth;
//        response.addHeader("Authorization", authHeader);
//
//        String postData = "name=" + URLEncoder.encode(props.getProperty("name"));
//		postData += "&about=" + URLEncoder.encode(props.getProperty("about"));
//		postData += "&birthYear=" + props.getProperty("birthYear");
//		
//	    
//        OutputStreamWriter wr = new OutputStreamWriter(connection.getOutputStream());
//        wr.write(postData);
//        wr.flush();
		
	} //setPersonData
    
//        public String setPersonInfo(Properties props) throws IOException{
//            HttpURLConnection connection = (HttpURLConnection) new URL("http://localhost:9081/SimpleRestMapData/people/" + props.getProperty("name")).openConnection();
////            HttpURLConnection connection = (HttpURLConnection) new URL("http://localhost:9080/SimpleRestClientMapData/people/" + name).openConnection();
//
//            connection.setRequestMethod("POST");
//                
//            String authString = props.getProperty("name") + ":" + props.getProperty("password");
//            String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes());
//            String authHeader = "Basic " + encodedAuth;
//            connection.setRequestProperty ("Authorization", authHeader);
//        
//		
//            String postData = "name=" + URLEncoder.encode(props.getProperty("name"));
//		postData += "&about=" + URLEncoder.encode(props.getProperty("about"));
//		postData += "&birthYear=" + props.getProperty("birthYear");
//		
//		connection.setDoOutput(true);
//	    
//                OutputStreamWriter wr = new OutputStreamWriter(connection.getOutputStream());
//                wr.write(postData);
//                wr.flush();
//		
//		int responseCode = connection.getResponseCode();
//                String response=null;
//		if(responseCode == 200){
//			System.out.println("POST was successful.");
//                        response = "POST was successful.";
//		}
//                return response;
////		else if(responseCode == 401){
////                        
////			System.out.println("Wrong password.");
////		}
//	} //setPersonData

    public static void main(String[] args) throws IOException{
        //String inputName = PersonInfo.getInstance().name;
        PersonInfo personInfo = PersonInfo.getInstance();
        personInfo.props.setProperty("name", "Ada");
        personInfo.props.setProperty("name_1", "Ada");
        personInfo.props.setProperty("password", "password one");
        personInfo.props.setProperty("birthYear", "1938");
        personInfo.props.setProperty("about", "just as i am");
        personInfo.props.setProperty("logIn_fl", "false");
        personInfo.props.setProperty("source", "SOURCE_Default");
       try {
       //String v_response = personInfo.logIn(personInfo.props);
       String v_response = PersonInfo.getInstance().getPersonInfo(personInfo.props);
       //String v_response = personInfo.setPersonInfo(personInfo.props);
       System.out.println("Response " + v_response );
       }
       catch(IOException e)
       {System.out.println(e.getMessage());}
       
       
        
    } //main 
    
} //class PersonInfo



