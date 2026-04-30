/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simpleclientappjsf.resources;

/**
 *
 * @author rolando
 */
import org.apache.http.client.methods.CloseableHttpResponse;
     import org.apache.http.client.methods.HttpGet;
     import org.apache.http.impl.client.CloseableHttpClient;
     import org.apache.http.impl.client.HttpClients;
     import org.apache.http.util.EntityUtils;

     public class MyGlassFishClient {

         public static void main(String[] args) throws Exception {
             CloseableHttpClient httpClient = HttpClients.createDefault();
             HttpGet request = new HttpGet("http://localhost:9080/SimpleRestMapData/people/Ada" );

             try (CloseableHttpResponse response = httpClient.execute(request)) {
                 String responseBody = EntityUtils.toString(response.getEntity());
                 System.out.println("response " + responseBody); 
             }
         }
     }

