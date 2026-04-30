<%-- 
    Document   : header.jsp
    Created on : 13 Oct 2022, 4:03:09 pm
    Author     : rolan
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>


<!DOCTYPE html>

<html>
<head>
<title>Main Header Port Page</title>
    <link rel="stylesheet" type="text/css" href="asset/css/w3.css">
    <link rel="stylesheet" type="text/css" href="asset/css/myFirstWebPage.css">
</head>
<body>
    <%! 
       int pageCount = 0;
        void addCount() {
        pageCount++;
        }
    %>
    <% addCount(); %>
    <!-- Page Container -->
    <div class="w3-content w3-margin-top " style="max-width:1400px;">
 
        <!-- The Grid -->        
        <div class="w3-row-padding">
            <!--"w3-third"-->
            <!-- Left Column --> 
            <div class="w3-half">  
                <div>               
                    <p class="c_cust_header"> Welcome, Thanks for viewing my portfolio 2025.</p>
                    <!--<h3>Welcome,   <span class="label label-info">Thanks for viewing my portfolio 2025.</span> </h3>-->
                    <p > This site has been visited <%= pageCount %> times.</p>
                </div>
            </div>
            <div class="w3-half">  
                <br/><br/>
                <div>
                    Current Time: <%= java.util.Calendar.getInstance().getTime() %>;
                </div>

                            
                <div class="w3-display-topright w3-container w3-text-white ">
                    <div class="w3-right-align">                                
                        <img class="w3-text-white w3-right-align" 
                                src="Img\star-transparent.gif" 
                                style="width:25%" alt="Avatar"> 
                    </div>
                    <div class="w3-display-bottomright w3-margin-right w3-right-align">
                        <a class="c_head w3-text-white w3-right-align">Star Sheep</a>
                    </div>
                                
                </div>
                        
            </div>
        </div> 
        <!-- The Grid -->
    </div>        
    <!-- Page Container -->






