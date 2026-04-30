/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

var name;
var name_1;
		
function login(){
    //alert(' name xy'  );
                                var login_fl = true;
				var name = document.getElementById('name').value;
                                var name_1 = document.getElementById('name').value; //CONTENT
                                //alert(' name LOGIN ' + name + ' ' + name_1);
				
				var password = document.getElementById('password').value;
				document.getElementById('password').value = '';
				
				var authString = name + ':' + password;
//                                
				var encodedAuth = btoa(authString);
                                
				var authHeader = 'Basic ' + encodedAuth;
				var ajaxRequest = new XMLHttpRequest();
				//alert("ajaxRequest = new XMLHttpRequest() XX");
				var source = "SOURCE_Client";
				ajaxRequest.open('POST', 'http://localhost:9080/SimpleRestMapData/Auth' );
				//alert("ajaxRequest = new XMLHttpRequest() - finISH" );
				ajaxRequest.setRequestHeader("authorization", authHeader);
                                //alert("ajaxRequest = SET AUTH O" );
                                ajaxRequest.setRequestHeader("source", source);

                                //alert("ajaxRequest = new XMLHttpRequest() - after set" );
                               //ajaxRequest.v.valueOf({"source": "SOURCE_Client"});
                                
                                //var source = "SOURCE_Client"; 
				//ajaxRequest.send(`source=${source}`);
				ajaxRequest.send();
                                //alert("ajaxRequest AFTER SEND" );
                                
                                //alert("ajaxRequest.send after === 4 login " );
                                //alert(authHeader + ' ' + password);
                                //alert("ajaxRequest.readyState === 4 login " + ajaxRequest.readyState);
                                ajaxRequest.onreadystatechange = function(){
                                //                alert("begin ...");
                                    	if(ajaxRequest.readyState === 4){
                                //            alert("begin 123");
                                                if(ajaxRequest.status === 200)
                                                {
                                                    //alert("ajaxRequest.responseText XX" + ajaxRequest.responseText);
							token = ajaxRequest.responseText;
                                                        //alert("begin getPersonInfo()login " + login_fl);
							 getPersonInfo(login_fl);
                                                         //alert("after getPersonInfo() ");
                                                
						}
                                                else if(ajaxRequest.status === 401)
                                                {
							alert("Loginx failed! Try again.");
                                                        
                                                }
                                                //alert("ajaxRequest.status login" + ajaxRequest.status);
                                                
					};
                                        //alert("Login " + ajaxRequest.readyState);
				};
                            //alert("Login fin" );
			}
function getPersonInfo( login_fl){
                                //name_1 = name;
                                //var name_1 = document.getElementById('name_1').value; //CONTENT
                                //var name = document.getElementById('name').value; //LOGIN
                                //alert(document.getElementById('name').value + ' ' + ' name getinfo ' + 'name_x' +  document.getElementById('name_1').value + ' ' + name_1);

                                var name_1 = document.getElementById('name_1').value; //CONTENT
                                var name = document.getElementById('name').value;; //LOGIN
                                //
                                //var source = 'SOURCE_Default';
				var source = 'SOURCE_Client';
                               // alert(document.getElementById('name').value + ' ' + name + 'name_x' +  document.getElementById('name_1').value + ' ' + name_1);
                                
				var encodedAuth = atob(token);
				var authHeader = 'Bearer ' + encodedAuth;
				var ajaxRequest = new XMLHttpRequest();
                                //alert('login_fl = ' + login_fl);
  				if (login_fl === true)
                                {
                                    //alert(document.getElementById('name').value + ' ' + name + 'name_x login true ' +  document.getElementById('name_1').value + ' ' + name_1);
                                    ajaxRequest.open('GET', 'http://localhost:9080/SimpleRestMapData/people/' + name + '/' + source);
                                    //login_fl = false;
                                }
                                else{
                                    //alert(document.getElementById('name').value + ' ' + name + 'name_x login false ' +  document.getElementById('name_1').value + ' ' + name_1);
                                    ajaxRequest.open('GET', 'http://localhost:9080/SimpleRestMapData/people/' + name_1 + '/' + source);
                                }

                                //alert(name + ' name 1 '  + name_1 + ' ' + source);
				ajaxRequest.setRequestHeader("authorization", authHeader);
                                //alert(name + ' name 2 ' + name_1 + ' ' + source);
                                //alert("ajaxRequest fater setreqheader");
				ajaxRequest.send();
                                //alert("ajaxRequest.onreadystatechange");
                                //alert("ajaxRequest.readyState === 4 getpersonionfo " + ajaxRequest.readyState) ;

                                ajaxRequest.onreadystatechange = function(){
                                    
                                    	if(ajaxRequest.readyState === 4){
                                            //alert('ajaxRequest.status 200 check ...');
                                            	if(ajaxRequest.status === 200){
                                                        //alert('ajaxRequest.status 200 ' + ajaxRequest.status + ' y ' + ajaxRequest.responseText);
                                                        //alert('(!ajaxRequest.responseText === "{}") ' + (!ajaxRequest.responseText === "{}"));
                                                        if (ajaxRequest.responseText !== "{}")
                                                        {
                                                            //alert(" ajaxRequest.responseText 1.." + ajaxRequest.responseText);
                                                            var person = JSON.parse(ajaxRequest.responseText);
                                                            
                                                        // hide login, show content
                                                            //alert('login_fl doc ' + login_fl);
                                                            if (login_fl === true)
                                                            {
                                                            document.getElementById('login').style.display = 'none';
                                                             //alert(" document 1 " + ajaxRequest.responseText);
                                                            document.getElementById('content').style.display = 'block';
                                                            //document.getElementById('name').value = document.getElementById('name_1').value;
                                                            
                                                            //alert(" document 2 name " + document.getElementById('name').value + " name_1 " + document.getElementById('name_1').value);
                                                            document.getElementById('name_1').value =  name;
                                                            //document.getElementById('name').value =  document.getElementById('name_1').value;
                                                            };
                                                            //alert(" document 11 " + ajaxRequest.responseText);
                                                            document.getElementById('birthYear').value = person.birthYear;
                                                            //alert(" document 42" + document.getElementById('name').value + " " + document.getElementById('name_1').value);
                                                            // alert(" document 3 " + ajaxRequest.responseText);
                                                            //alert(" document 21 " + ajaxRequest.responseText);
                                                            document.getElementById('about').value = person.about;
                                                             //alert(" document 4" + ajaxRequest.responseText);
							
                                                             //alert(" document 31 " + ajaxRequest.responseText);
                                                             
                                                        }    
                                                        else if(ajaxRequest.status === 401)
                                                        {
							alert("Logins failed! Try again.");
                                                        }
                                                        else {
                                                            //alert("ajaxRequest.responseText 2" + ajaxRequest.responseText);
                                                            alert('No record found.');
                                                        }
                                                
                                                        login_fl = false;
                                            
                                    //                        alert(" ajaxRequest.responseText 1" + ajaxRequest.responseText);
//                                                            var person = JSON.parse(ajaxRequest.responseText);
//                                                            document.getElementById('birthYear').value = person.birthYear;
//                                                            document.getElementById('about').value = person.about;
//							
//                                                            // hide login, show content
//                                                            document.getElementById('login').style.display = 'none';
//                                                            document.getElementById('content').style.display = 'block';
//                                                        
                                                        
                                                }
                                        }			
				};
			}
function setPersonInfo(){
				var about = document.getElementById('about').value;
				var birthYear = document.getElementById('birthYear').value;
//				alert('encodeURIComponent(about) ' + encodeURIComponent(about)); 
				var postData = 'name=' + name;
				postData += '&about=' + encodeURIComponent(about);
				postData += '&birthYear=' + birthYear;
//				alert('token ' + token);
//				var encodedAuth = btoa(token);
//				var authHeader = 'Bearer ' + encodedAuth;
				var authHeader = 'Bearer ' + token;
  				
  				
				var ajaxRequest = new XMLHttpRequest();
				
				ajaxRequest.open('POST', 'http://localhost:9080/SimpleRestMapData/people/' + name);
                                
				ajaxRequest.setRequestHeader("authorization", authHeader);
                                ajaxRequest.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
                                ajaxRequest.send(postData);
                                ajaxRequest.onreadystatechange = function(){
					if(ajaxRequest.readyState === 4){
                                                //check if token exists
  						if(ajaxRequest.status !== 200){
							// hide content, show login
							document.getElementById('content').style.display = 'none';
							document.getElementById('login').style.display = 'block';
						}
						
					}			
				};
                                
			}
window.onload = function()
{ window.location.ref = "myServletURL"

//fetch("myServletURL").then(response=>response.text)
}
//function getPosts( login_fl){
//                                //name_1 = name;
//                                //var name_1 = document.getElementById('name_1').value; //CONTENT
//                                //var name = document.getElementById('name').value; //LOGIN
//                                //alert(document.getElementById('name').value + ' ' + ' name getinfo ' + 'name_x' +  document.getElementById('name_1').value + ' ' + name_1);
//                                var name = document.getElementById('name').value;; //LOGIN
//                                
////				var encodedAuth = atob(token);
////				var authHeader = 'Bearer ' + encodedAuth;
//				var ajaxRequest = new XMLHttpRequest();
//                                //alert('login_fl = ' + login_fl);
//                                    //alert(document.getElementById('name').value + ' ' + name + 'name_x login true ' +  document.getElementById('name_1').value + ' ' + name_1);
//                                ajaxRequest.open('GET', 'http://localhost:9080/SimpleRestDB/guestposts' );
////				ajaxRequest.setRequestHeader("authorization", authHeader);
//				ajaxRequest.send();
//                                //alert("ajaxRequest.readyState === 4 getpersonionfo " + ajaxRequest.readyState) ;
//
//                                ajaxRequest.onreadystatechange = function(){
//                                    
//                                    	if(ajaxRequest.readyState === 4){
//                                            //alert('ajaxRequest.status 200 check ...');
//                                            	if(ajaxRequest.status === 200){
//                                                        //alert('ajaxRequest.status 200 ' + ajaxRequest.status + ' y ' + ajaxRequest.responseText);
//                                                        //alert('(!ajaxRequest.responseText === "{}") ' + (!ajaxRequest.responseText === "{}"));
//                                                        if (ajaxRequest.responseText !== "{}")
//                                                        {
//                                                            alert(" ajaxRequest.responseText 1.." + ajaxRequest.responseText);
//                                                            var person = JSON.parse(ajaxRequest.responseText);
//                                                            
//                                                            document.getElementById('login').style.display = 'none';
//                                                             //alert(" document 1 " + ajaxRequest.responseText);
//                                                            document.getElementById('content').style.display = 'block';
//                                                            //document.getElementById('name').value = document.getElementById('name_1').value;
//                                                            
//                                                            //alert(" document 2 name " + document.getElementById('name').value + " name_1 " + document.getElementById('name_1').value);
//                                                            document.getElementById('name_1').value =  name;
//                                                            //document.getElementById('name').value =  document.getElementById('name_1').value;
//                                                            };
//                                                            //alert(" document 11 " + ajaxRequest.responseText);
//                                                            document.getElementById('birthYear').value = person.birthYear;
//                                                            //alert(" document 42" + document.getElementById('name').value + " " + document.getElementById('name_1').value);
//                                                            // alert(" document 3 " + ajaxRequest.responseText);
//                                                            //alert(" document 21 " + ajaxRequest.responseText);
//                                                            document.getElementById('about').value = person.about;
//                                                             //alert(" document 4" + ajaxRequest.responseText);
//							
//                                                             //alert(" document 31 " + ajaxRequest.responseText);
//                                                             
//                                                        }    
//                                                        else if(ajaxRequest.status === 401)
//                                                        {
//							alert("Logins failed! Try again.");
//                                                        }
//                                                        else {
//                                                            //alert("ajaxRequest.responseText 2" + ajaxRequest.responseText);
//                                                            alert('No record found.');
//                                                        }
//                                                
//                                                        login_fl = false;
//                                            
//                                    //                        alert(" ajaxRequest.responseText 1" + ajaxRequest.responseText);
////                                                            var person = JSON.parse(ajaxRequest.responseText);
////                                                            document.getElementById('birthYear').value = person.birthYear;
////                                                            document.getElementById('about').value = person.about;
////							
////                                                            // hide login, show content
////                                                            document.getElementById('login').style.display = 'none';
////                                                            document.getElementById('content').style.display = 'block';
////                                                        
//                                                        
//                                                }
//                                        }			
//				};
//			}
