/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimpleRestMapData;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 *
 * @author rolan
 */
/**
 * Class that holds token data. In real life this might use a database.
 */

public class TokenStore {
    //Map of token (ranodm string) to TokenData (username and expiration time)
    private final Map<String, TokenData> tokenMap = new HashMap<>();
    //this class is a singleton and should not be instantiated directly!
    private static final TokenStore instance = new TokenStore();
    public static TokenStore getInstance(){
    return instance;
}

    //private constructor so people know to use the getInstance() function instead
    private TokenStore(){}
    /**
    * Generates a token for the username, stores that token along with an
    * expiration time, and then returns the token so clients can store it.
     * @param username    
     * @return     
    */

    public String putToken(String username){
    
        String token = UUID.randomUUID().toString();
        tokenMap.put(token, new TokenData(username));
        return token;
    }
    
     
    public TokenData getTokenitem(String username) {
        //tokenMap.forEach(i0 -> System.out.println(i)); //Lambda //Consumer
        
        for(Map.Entry<String, TokenData> entry:tokenMap.entrySet()){    
            String key=entry.getKey();  
            TokenData token=entry.getValue();  
            if ((token.username.equals(username)) && 
               (token.expirationTime > System.currentTimeMillis()))
            {
            System.out.println(token.username+" "+token.expirationTime);
                return token;
            }
                   
 
//            System.out.println(key+" Details:");  
//            System.out.println(token.username+" "+token.expirationTime);   
     }    

        
//        for(Map.Entry<String, TokenData> entry:tokenMap.entrySet()){    
//            String key=entry.getKey();  
//            TokenData token=entry.getValue();  
//            System.out.println(key+" Details:");  
//            System.out.println(token.username+" "+token.expirationTime);   
//     }    

        
        System.out.println("return null ");
        
        return null;
    }


    /**
    * Returns the username mapped to the username, or null
    * if the token isn't found or has expired.
     * @param token
     * @return 
    */

    public String getUsername(String token){
        if(tokenMap.containsKey(token)){
            if(tokenMap.get(token).expirationTime > System.currentTimeMillis()){
                return tokenMap.get(token).username;
            }
            else{
                //the token has expired, delete it
                tokenMap.remove(token);
            }
            }
        return null;
    }

    /**
    * Internal class that holds a username and an expiration time.
    */

    protected static class TokenData{
        String username;
        long expirationTime;
        
        private TokenData(String username){
        this.username = username;
        //15 minutes from now or 3
        //expirationTime = System.currentTimeMillis() + 3 * 60 * 1000;
        expirationTime = System.currentTimeMillis() + 15 * 60 * 1000;
        
        }
    }
}