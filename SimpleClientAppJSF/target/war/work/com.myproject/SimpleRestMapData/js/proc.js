                /* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

			var name;
                        var name_1;
		
			function login(){
//                            alert(name  + " bef name login ");
				name = document.getElementById('name').value;
  //                              alert(name + " name login ");
				
				var password = document.getElementById('password').value;
				document.getElementById('password').value = '';
//				alert(password);
				var authString = name + ':' + password;
  //                            alert("authString " + authString);  

				var encodedAuth = btoa(authString);
    //                            alert("encodedAuth " + encodedAuth);
				var authHeader = 'Basic ' + encodedAuth;
				var ajaxRequest = new XMLHttpRequest();
				
				ajaxRequest.open('POST', 'http://localhost:9080/SimpleRestMapData/Auth');
				
				ajaxRequest.setRequestHeader("authorization", authHeader);
				ajaxRequest.send();
                                alert(authHeader + ' ' + password);
                                ajaxRequest.onreadystatechange = function(){
                                    	if(ajaxRequest.readyState === 4){
                                                
						if(ajaxRequest.status === 200){
							token = ajaxRequest.responseText;
							getPersonInfo();
						}
                                                else if(ajaxRequest.status === 401){
							alert('Login failed! Try again.');
                                                    }
					}			
				};
			
                        }
                        
		
			function getPersonInfo(){
                                //name_1 = name;
                                var name_1 = document.getElementById('name_1').value;
                                var name = document.getElementById('name').value;
				
				var encodedAuth = btoa(token);
				var authHeader = 'Bearer ' + encodedAuth;
				alert('getPersonInfo(in) 1 token ' + token);
				var ajaxRequest = new XMLHttpRequest();
  				
				
				ajaxRequest.open('GET', 'http://localhost:9080/SimpleRestMapData/people/' + name_1);
                                //ajaxRequest.open('GET', 'http://localhost:9080/SimpleRestMapData/people/' + name);
                                //alert(name + ' ' + name_1);
				ajaxRequest.setRequestHeader("authorization", authHeader);
				ajaxRequest.send();
                                
                                ajaxRequest.onreadystatechange = function(){
					if(ajaxRequest.readyState === 4){
						if(ajaxRequest.status === 200){
  //                                                      alert('ajaxRequest.status restext ' + ajaxRequest.responseText);
							var person = JSON.parse(ajaxRequest.responseText);
							document.getElementById('birthYear').value = person.birthYear;
							document.getElementById('about').value = person.about;
							
							// hide login, show content
							document.getElementById('login').style.display = 'none';
							document.getElementById('content').style.display = 'block';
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
  //                                          alert('ajaxRequest.status responseText ' +  ajaxRequest.status + ' ' + ajaxRequest.responseText);
                                                //check if token exists
                                                
						if(ajaxRequest.status !== 200){
							
							// hide content, show login
							document.getElementById('content').style.display = 'none';
							document.getElementById('login').style.display = 'block';
						}
						
					}			
				};
                                
			                       
                        }
