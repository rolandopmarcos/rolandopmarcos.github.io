/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rolpmarjcplus.pijonclientappjsf;

/**
 *
 * @author rolan
 */
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.AjaxBehaviorEvent;
import javax.inject.Named;
import org.json.JSONObject;

@ManagedBean
@SessionScoped
@Named("person3Bean")
public class Person3Bean implements Serializable {
private static final long serialVersionUID = 5443351151396868724L;
    private String name;
         private String username;
	 private String about;
	 private int birthYear;
         private String password;
         private String favoriteColor;
         private String userpassword;
         private String token;
         private String navigationOutcome;
    
         public Person3Bean() {
        
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
    public void setUserName(String name) {
        this.username = name;
    }

    public String getUserName() {
        return this.username;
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
    public void setUserPassword(String password) {
        this.userpassword = password;
    }

    public String getUserPassword() {
        return this.userpassword;
    }

    public void setNavigationOutcome(String navigationOutcome) {
        this.navigationOutcome = navigationOutcome;
    }

    public String getNavigationOutcome() {
        return this.navigationOutcome;
    }

    public void setToken(String name) {
        //this.token = token;
        this.token = name;
    }

    public String getToken() {
        return this.token;
    }
    
    public void setFavoriteColor(String favoriteColor) {
        this.favoriteColor = favoriteColor;
    }

    public String getFavoriteColor() {
        return this.favoriteColor;
    }
    
    private String inputValue;
    private String inputValue_x;
    private int inputValue_y;
    private String response;
    private String retMessage=null;
    

    public String getInputValue() {
        return inputValue;
    }

    public void setInputValue(String inputValue) {
        this.inputValue = inputValue;
    }
    
    public String getRetMessage() {

            
          return this.retMessage ;

    }
    public void setRetMessage(String retMessage) {
            this.retMessage = retMessage;

    }
    
    
    public void eventAjaxListener(AjaxBehaviorEvent event) throws IOException{
        System.out.println("event_inc ajax " + event_inc++);
        System.out.println("event.getBehavior() getComponent 1 " + event.getComponent().getId()  );
         
       // this.navigationOutcome = eventAction(event); //based on ajax result
        
                //return this.navigationOutcome;
        FacesContext context = FacesContext.getCurrentInstance();
//        UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
//        System.out.println("usernameComponent " + usernameComponent.getAttributes().get("value"));
//        String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;
//        System.out.println("enteredUsername " + enteredUsername); 
//        if (usernameComponent instanceof UIInput) {
//            UIInput input = (UIInput) usernameComponent;
////                    input.setImmediate(true);
////                    input.setLocalValueSet(true);
////                    input.updateModel(context);
//                    inputValue = (String) input.getValue();
//                    inputValue_x = enteredUsername;
//                    // Pass the value as a parameter to another method call
//        }
//                    
            
//            for (Object arr1 : arr) {
//                System.out.print(arr1.toString());
//            }
            
            String result;
            String v_retMessage=null;

            System.out.println("event.getBehavior() getComponent 2 " + event.getComponent().getId()  );
                        //process logIn : vheck if valid user
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;
                //String enteredUsername = "Ada7" ;
        
//                UIComponent userloggedinComponent = context.getViewRoot().findComponent("personInfo:username");
//                String enteredUserloggedin = (String) userloggedinComponent.getAttributes().get("value") ;
                //String enteredUsername = "Ada7" ;
                String enteredUserloggedin = enteredUsername;
        
                
                if (usernameComponent instanceof UIInput) {
                    UIInput input = (UIInput) usernameComponent;
                    input.setImmediate(true);
                    input.setLocalValueSet(true);
                    input.updateModel(context);
                    inputValue = (String) input.getValue();                   //inputValue_x = enteredUsername;        
                }

        
                UIComponent passwordComponent = context.getViewRoot().findComponent("personInfo:password");
                String enteredpassword = (String) passwordComponent.getAttributes().get("value");
                
//                UIComponent userpasswordComponent = context.getViewRoot().findComponent("personInfo:userpassword");
//                String entereduserpassword = (String) userpasswordComponent.getAttributes().get("value");
                String entereduserpassword = enteredpassword;
                //String enteredpassword = "password one";
                Properties props = new Properties();
                props.setProperty("name", enteredUsername); 
                props.setProperty("password", enteredpassword);
                props.setProperty("username", enteredUserloggedin); 
                props.setProperty("userpassword", entereduserpassword);
                props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                this.name = props.getProperty("name");
                this.password = props.getProperty("password");
                this.username = props.getProperty("username");
                this.userpassword = props.getProperty("userpassword");
                PersonInfo.getInstance().setPersonInfoProps(props);
        
                if (passwordComponent instanceof UIInput) {
                    UIInput input = (UIInput) passwordComponent;
                    inputValue = (String) input.getValue();
                    inputValue_x = enteredpassword;
                }
                 
                result = PersonInfo.getInstance().logIn(props);
                
                //update personbean from content
                this.setRetMessage(result);
                //convert string to json format
                
                token = props.getProperty("token");
//                return result;                //return result; //message success or fail
                this.setNavigationOutcome(result);
                

                
    }
    
    
    private int event_inc =0;
    public String eventAction() throws IOException{
        System.out.println("event_inc eventaction " + event_inc++);
        System.out.println("navigationOutcome 1 " + navigationOutcome  + event_inc++);
        
        //String status =  handleAjax(event); //if login return status, scuccess for successful login

        if ("success".equals(this.navigationOutcome))
        { System.out.println("event_inc eventaction success " + event_inc++);
          
          return "getinfo.xhtml?username=" + this.name +"&userpassword=" + this.password;
          }
        else if("failure".equals(this.navigationOutcome))
        { return "LogonFailForm"; }
        else if("Invalid user".equals(this.navigationOutcome))
        { return "LogonFailForm"; }
        else
        {return "index";}
        
        
    }
    
    public String handleAjax(AjaxBehaviorEvent event) throws IOException {//throws NoSuchFieldException, IOException {
        // Handle the event
        System.out.println("event.getBehavior() getComponent " + event.getComponent().getId() + "hi" );
        //System.out.println("event getclass () " + event.getComponent()..getAttributes().getClass().getField("inputName"));
          
        // Access the username value from the input field
        String eventName = (String) event.getComponent().getAttributes().get("value");
        // Or access it directly from the bean
        String usernameFromBean = this.getName(); 
       

//        FacesContext context = FacesContext.getCurrentInstance();
//        UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:inputName");
//        String enteredUsername = (String) usernameComponent.getAttributes().get("value");
//        
        //String usernameComponent = (String) event.getComponent().getAttributes().get("value");
        
                    
        //Object[] arr =  usernameComponent.getAttributes().values().parallelStream().toArray();
            
        // Iterating array elements  
//        for (Object i : arr) {  
//                System.out.print(i + " ");  
//                
//        }  
        FacesContext context = FacesContext.getCurrentInstance();
//        UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
//        System.out.println("usernameComponent " + usernameComponent.getAttributes().get("value"));
//        String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;
//        System.out.println("enteredUsername " + enteredUsername); 
//        if (usernameComponent instanceof UIInput) {
//            UIInput input = (UIInput) usernameComponent;
////                    input.setImmediate(true);
////                    input.setLocalValueSet(true);
////                    input.updateModel(context);
//                    inputValue = (String) input.getValue();
//                    inputValue_x = enteredUsername;
//                    // Pass the value as a parameter to another method call
//        }
//                    
            
//            for (Object arr1 : arr) {
//                System.out.print(arr1.toString());
//            }
            
            String result;
            String v_retMessage=null;
 
        switch (event.getComponent().getId()) {
            case "login":
            {
                //process logIn : vheck if valid user
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;
                
                UIComponent userloggedinComponent = context.getViewRoot().findComponent("personInfo:username");
                String enteredUserloggedin = (String) userloggedinComponent.getAttributes().get("value") ;
                
                //String enteredUsername = "Ada7" ;
                if (usernameComponent instanceof UIInput) {
                    UIInput input = (UIInput) usernameComponent;
                    input.setImmediate(true);
                    input.setLocalValueSet(true);
                    input.updateModel(context);
                    inputValue = (String) input.getValue();
                    //inputValue_x = enteredUsername;
        
                }

        
                UIComponent passwordComponent = context.getViewRoot().findComponent("personInfo:password");
                String enteredpassword = (String) passwordComponent.getAttributes().get("value");
                
                UIComponent userpasswordComponent = context.getViewRoot().findComponent("personInfo:userpassword");
                String enteredUserpassword = (String) userpasswordComponent.getAttributes().get("value") ;
                
                //String enteredpassword = "password one" ;
                Properties props = new Properties();
                props.setProperty("name", enteredUsername); 
                props.setProperty("password", enteredpassword);    
                props.setProperty("username", enteredUserloggedin); 
                props.setProperty("userpassword", enteredUserpassword);
                props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                PersonInfo.getInstance().setPersonInfoProps(props);
        
                if (passwordComponent instanceof UIInput) {
                    UIInput input = (UIInput) passwordComponent;
                    inputValue = (String) input.getValue();
                    inputValue_x = enteredpassword;
        
                }
                 
                result = PersonInfo.getInstance().logIn(props);
                //update personbean from content
                this.setRetMessage(result);
                //convert string to json format
                
                this.token = props.getProperty("token");
                return result;                //return result; //message success or fail
                
            }
            
            case "getInfo":
            {
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;

                if (usernameComponent instanceof UIInput) {
                    UIInput input = (UIInput) usernameComponent;
//                    input.setImmediate(true);
//                    input.setLocalValueSet(true);
//                    input.updateModel(context);
                        inputValue = (String) input.getValue();
                        inputValue_x = enteredUsername;
                        // Pass the value as a parameter to another method call
                }
        
                Properties props = PersonInfo.getInstance().getPersonInfoProps();
                props.setProperty("name", enteredUsername); 
                //props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                PersonInfo.getInstance().setPersonInfoProps(props);
             
                //process getPersonInfo : get data
                result = PersonInfo.getInstance().getPersonInfo(props);
                if (result != null)
                {
                    //extract status message v_retMessage and data content
                   v_retMessage = result.substring(0,result.indexOf("::"));
                   
                   String jsonStringContent = result.substring(result.indexOf("::")+2);
                   System.out.println("jsonStringContent " + jsonStringContent);
                   if ((jsonStringContent!=null) || (!"".equals(jsonStringContent)))
                   {
                   JSONObject jsonObject = new JSONObject(jsonStringContent);
                   if (!jsonObject.isEmpty()) 
                        {        
                        System.out.println("name x" + !jsonObject.isEmpty());    
                        String json_name = jsonObject.getString("name");
                        System.out.println("name " + json_name);
                        
                        Integer json_birthYear = jsonObject.getInt("birthYear");
                        System.out.println("json_birthYear " + json_birthYear);
			
			String json_about = jsonObject.getString("about");
			System.out.println("about " + json_about);
                        
                        String json_password = jsonObject.getString("password");
			System.out.println("password " + json_password);

                        String json_favoriteColor = jsonObject.getString("favoriteColor");
			System.out.println("favoriteColor " + json_favoriteColor);
                        
                        //update person bean from the result.
                        this.setName(json_name);
                        this.setBirthYear(json_birthYear);
                        this.setAbout(json_about);
                        this.setPassword(json_password);
                        this.setFavoriteColor(json_favoriteColor);
                        
//                        this.getName();
//                        this.getBirthYear();
//                        this.getAbout();
//                        this.getPassword(); 

                   }
                   }
                System.out.println("v_retMessage 0 " + v_retMessage);
                this.setRetMessage(v_retMessage + ": Record found.");
                
                //return v_retMessage; //Message name record found
                
                }
                else{
                this.setBirthYear(0000);
                this.setAbout(null);
                this.setPassword(null);
                this.setFavoriteColor(null);
                this.setRetMessage("Fail: Record not found.");
                this.getName();
                this.getPassword();
                this.getFavoriteColor();
                System.out.println("v_retMessage 1 " + v_retMessage);                
                }           
               return v_retMessage; 
                //return v_retMessage; //Message name record found
            }

            case "getNext":
            {
                
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;

                if (usernameComponent instanceof UIInput) {
                    UIInput input = (UIInput) usernameComponent;
                        inputValue = (String) input.getValue();
                        inputValue_x = enteredUsername;
                        // Pass the value as a parameter to another method call
                }
        
                Properties props = PersonInfo.getInstance().getPersonInfoProps();
                props.setProperty("name", enteredUsername); 
                //props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                PersonInfo.getInstance().setPersonInfoProps(props);
             
                //process getPersonInfo : get data
                result = PersonInfo.getInstance().getNextPerson(props);
                //result = PersonInfo.getInstance().getPersonInfo(enteredUsername);
                if (result != null)
                {
                    //extract status message v_retMessage and data content
                   v_retMessage = result.substring(0,result.indexOf("::"));
                   
                   String jsonStringContent = result.substring(result.indexOf("::")+2);
                   if ((jsonStringContent!=null) || (!"".equals(jsonStringContent)))
                   {
                   JSONObject jsonObject = new JSONObject(jsonStringContent);
                   if (!jsonObject.isEmpty()) 
                        {        
                            
                        String json_name = jsonObject.getString("name");
                        System.out.println("name " + json_name);
                        
                        Integer json_birthYear = jsonObject.getInt("birthYear");
                        System.out.println("json_birthYear " + json_birthYear);
			
			String json_about = jsonObject.getString("about");
			System.out.println("about " + json_about);
                        
                        String json_password = jsonObject.getString("password");
			System.out.println("password " + json_password);
                        
                        String json_favoriteColor = jsonObject.getString("favoriteColor");
			System.out.println("favoriteColor " + json_favoriteColor);
                        
                        //update person bean from the result.
                        this.setName(json_name);
                        this.setBirthYear(json_birthYear);
                        this.setAbout(json_about);
                        this.setPassword(json_password);
                        this.setFavoriteColor(json_favoriteColor);
                        
//                        this.getName();
//                        this.getBirthYear();
//                        this.getAbout();
//                        this.getPassword(); 

                   }
                   }
                System.out.println("v_retMessage 0 " + v_retMessage);
                this.setRetMessage(v_retMessage + ": Record found.");
                
                //return v_retMessage; //Message name record found
                
                }
                else{
                this.setBirthYear(0000);
                this.setAbout(null);
                this.setPassword(null);
                this.setFavoriteColor(null);
                this.setRetMessage("Fail: Record not found.");
                this.getName();
                this.getPassword();
                System.out.println("v_retMessage 1 " + v_retMessage);                
                }           
               return v_retMessage; 
                //return v_retMessage; //Message name record found
            }

            case "getPrev":
            {
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;

                if (usernameComponent instanceof UIInput) {
                    UIInput input = (UIInput) usernameComponent;
//                    input.setImmediate(true);
//                    input.setLocalValueSet(true);
//                    input.updateModel(context);
                        inputValue = (String) input.getValue();
                        inputValue_x = enteredUsername;
                        // Pass the value as a parameter to another method call
                }
        
                Properties props = PersonInfo.getInstance().getPersonInfoProps();
                props.setProperty("name", enteredUsername); 
                //props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                PersonInfo.getInstance().setPersonInfoProps(props);
             
                //process getPersonInfo : get data
                result = PersonInfo.getInstance().getPrevPerson(props);
                if (result != null)
                {
                    //extract status message v_retMessage and data content
                   v_retMessage = result.substring(0,result.indexOf("::"));
                   
                   String jsonStringContent = result.substring(result.indexOf("::")+2);
                   if ((jsonStringContent!=null) || (!"".equals(jsonStringContent)))
                   {
                   JSONObject jsonObject = new JSONObject(jsonStringContent);
                   if (!jsonObject.isEmpty()) 
                        {        
                            
                        String json_name = jsonObject.getString("name");
                        System.out.println("name " + json_name);
                        
                        Integer json_birthYear = jsonObject.getInt("birthYear");
                        System.out.println("json_birthYear " + json_birthYear);
			
			String json_about = jsonObject.getString("about");
			System.out.println("about " + json_about);
                        
                        String json_password = jsonObject.getString("password");
			System.out.println("password " + json_password);

                        String json_favoriteColor = jsonObject.getString("favoriteColor");
        		System.out.println("favoriteColor " + json_favoriteColor);
                        
                        
                        //update person bean from the result.
                        this.setName(json_name);
                        this.setBirthYear(json_birthYear);
                        this.setAbout(json_about);
                        this.setPassword(json_password);
                        this.setFavoriteColor(json_favoriteColor);
                        this.getName();
                        this.getBirthYear();
                        this.getAbout();
                        this.getPassword(); 

                   }
                   }
                System.out.println("v_retMessage 0 " + v_retMessage);
                this.setRetMessage(v_retMessage + ": Record found.");
                
                //return v_retMessage; //Message name record found
                
                }
                else{
                this.setBirthYear(0000);
                this.setAbout(null);
                this.setPassword(null);
                this.setFavoriteColor(null);
                this.setRetMessage("Fail: Record not found.");
                this.getName();
                this.getPassword();
                System.out.println("v_retMessage 1 " + v_retMessage);                
                }           
               return v_retMessage; 
                //return v_retMessage; //Message name record found
            }

            
            case "saveInfo":
            { 
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;
                
                UIComponent userloggedinComponent = context.getViewRoot().findComponent("personInfo:username");
                String enteredUserloggedin = (String) userloggedinComponent.getAttributes().get("value") ;
                
                //context.getViewRoot().findComponent("personInfo:name").getAttributes().get("value");
                UIComponent birthYearComponent = context.getViewRoot().findComponent("personInfo:birthYear");
                Integer enteredbirthYear = (Integer) birthYearComponent.getAttributes().get("value");
                
//                if (birthYearComponent instanceof UIInput) {
//                    UIInput input = (UIInput) birthYearComponent;
//                    inputValue = (String) input.getValue();
//                    inputValue_y = enteredbirthYear;
//                    
//                    // Pass the value as a parameter to another method call
//                    //String result = anotherMethod(enteredUsername);
//                }
                
                UIComponent aboutComponent = context.getViewRoot().findComponent("personInfo:about");
                String enteredabout = (String) aboutComponent.getAttributes().get("value");
                
                UIComponent passwordComponent = context.getViewRoot().findComponent("personInfo:password");
                String enteredpassword = (String) passwordComponent.getAttributes().get("value");
                
                UIComponent userpasswordComponent = context.getViewRoot().findComponent("personInfo:userpassword");
                String enteredUserpassword = (String) userpasswordComponent.getAttributes().get("value");
                
                UIComponent favoriteColorComponent = context.getViewRoot().findComponent("personInfo:favoriteColor");
                String enteredFavoriteColor = (String) favoriteColorComponent.getAttributes().get("value");

                Properties props = PersonInfo.getInstance().getPersonInfoProps();
                //props.put("name", enteredUsername); 
                //props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                
                props.setProperty("name", enteredUsername);
                props.setProperty("username", enteredUserloggedin);
                props.setProperty("birthYear", "'" + enteredbirthYear + "'");
                props.setProperty("about", enteredabout);
                props.setProperty("password", enteredpassword);
                props.setProperty("userpassword", enteredUserpassword);
                props.setProperty("favoriteColor", enteredFavoriteColor);
//                props.getProperty("name");
//                props.getProperty("birthYear");
//                props.getProperty("about");
//                props.getProperty("password");
                //PersonInfo.getInstance().setPersonInfoProps(props);
                
                //process setPersonInfo : set data
//                return result = PersonInfo.getInstance().setPersonInfo(enteredUsername,
//                        enteredbirthYear.toString(),
//                        enteredabout,
//                        enteredpassword);

                result = PersonInfo.getInstance().setPersonInfo(props);
                this.setRetMessage(result);
                return result;                
            }    
            case "saveNew":
            {
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;

                
                UIComponent birthYearComponent = context.getViewRoot().findComponent("personInfo:birthYear");
                Integer enteredbirthYear = (Integer) birthYearComponent.getAttributes().get("value");
                
//                if (birthYearComponent instanceof UIInput) {
//                    UIInput input = (UIInput) birthYearComponent;
//                    inputValue = (String) input.getValue();
//                    inputValue_y = enteredbirthYear;
//                    
//                    // Pass the value as a parameter to another method call
//                    //String result = anotherMethod(enteredUsername);
//                }
                
                UIComponent aboutComponent = context.getViewRoot().findComponent("personInfo:about");
                String enteredabout = (String) aboutComponent.getAttributes().get("value");
                
//                if (aboutComponent instanceof UIInput) {
//                    UIInput input = (UIInput) aboutComponent;
//                    inputValue = (String) input.getValue();
//                    inputValue_x = enteredabout;
//                    
//                    // Pass the value as a parameter to another method call
//                    //String result = anotherMethod(enteredUsername);
//                }
                
                UIComponent passwordComponent = context.getViewRoot().findComponent("personInfo:password");
                String enteredpassword = (String) passwordComponent.getAttributes().get("value");
                
                UIComponent favoriteColorComponent = context.getViewRoot().findComponent("personInfo:favoriteColor");
                String enteredfavoriteColor = (String) favoriteColorComponent.getAttributes().get("value");
                
//                if (passwordComponent instanceof UIInput) {
//                        UIInput input = (UIInput) passwordComponent;
//                        inputValue = (String) input.getValue();
//                        inputValue_x = enteredpassword;
//                    
//                    // Pass the value as a parameter to another method call
//                    //String result = anotherMethod(enteredUsername);
//                }
                Properties props = PersonInfo.getInstance().getPersonInfoProps();
                //props.put("name", enteredUsername); 
                //props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                
                props.setProperty("name", enteredUsername);
                props.setProperty("birthYear", "'" + enteredbirthYear + "'");
                //props.setProperty("birthYear", String.valueOf(enteredbirthYear));
                props.setProperty("about", enteredabout);
                props.setProperty("password", enteredpassword);
                props.setProperty("favoriteColor", enteredfavoriteColor);

                
                PersonInfo.getInstance().setPersonInfoProps(props);
                
                //process setPersonInfo : set data
//                return result = PersonInfo.getInstance().setPersonInfo(enteredUsername,
//                        enteredbirthYear.toString(),
//                        enteredabout,
//                        enteredpassword);

                result = PersonInfo.getInstance().newPersonInfo(props);
                this.setRetMessage(result);
                return result;                
            } //addinfo    
            case "removeInfo":
            {
                UIComponent usernameComponent = context.getViewRoot().findComponent("personInfo:name");
                String enteredUsername = (String) usernameComponent.getAttributes().get("value") ;

                if (usernameComponent instanceof UIInput) {
                    UIInput input = (UIInput) usernameComponent;
//                    input.setImmediate(true);
//                    input.setLocalValueSet(true);
//                    input.updateModel(context);
                        inputValue = (String) input.getValue();
                        inputValue_x = enteredUsername;
                        // Pass the value as a parameter to another method call
                }
        
                Properties props = PersonInfo.getInstance().getPersonInfoProps();
                props.setProperty("name", enteredUsername); 
              //  props.setProperty("password", enteredpassword);
                //props.setProperty("logIn_fl", "true");
                props.setProperty("source", "SOURCE_Client");
                PersonInfo.getInstance().setPersonInfoProps(props);
             
                //process getPersonInfo : get data
                result = PersonInfo.getInstance().removePersonInfo(props);
                this.setBirthYear(0000);
                this.setAbout(null);
                this.setPassword(null);
                this.setFavoriteColor(null);

                this.setRetMessage(null);
                this.getName();
                this.getPassword();
                           
               return result; 
                //return v_retMessage; //Message name record found
            }


            default:
                break;
        
        
        } //switch
        System.out.println("ending handleajax");
        return null;
        
        
    } //handleajax

//    private Object DataStore(String property) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }
    
}
