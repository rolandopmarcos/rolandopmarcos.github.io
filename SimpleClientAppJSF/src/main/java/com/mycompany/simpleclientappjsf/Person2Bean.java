/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simpleclientappjsf;

import java.io.IOException;
import java.io.Serializable;
import java.util.Properties;
import jakarta.enterprise.context.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.AjaxBehaviorEvent;
import javax.inject.Named;

/**
 *
 * @author rolando
 */
@SessionScoped
//@ManagedBean(name="personBean")
@Named("person2Bean")
public class Person2Bean implements Serializable {
    private static final long serialVersionUID = 5443351151396868724L;
         private String name;
         private String username;
	 private String about;
	 private int birthYear;
         private String password;
         private String userpassword;
         private String token;
         private String navigationOutcome = "success";
        
    public Person2Bean(){
    }
    public Person2Bean(String name){
        name = this.name;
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
        {return "index_4";}
        
        
    }
}
