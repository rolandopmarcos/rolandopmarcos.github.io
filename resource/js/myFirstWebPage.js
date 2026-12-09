function myFunction(element_id) {
                    var x = document.getElementById(element_id);
                    if (x.className.indexOf("w3-show") === -1) {
                        x.className += " w3-show";
                    } else {
                        x.className = x.className.replace(" w3-show", "");
                    }
                }

function showFunction(element_id) {
                    var x = document.getElementById(element_id);
                    alert(x + " " + element_id);
                    
                    if (x.className.indexOf(element_id) === -1) {
                        x.className += id="id_skills"; alert(x.className + "-1");
                        
                    } else {
                        x.className = x.className.replace(" w3-show", "");
                        alert(x.className + "not -1");
                    }
                }

function  loadFunction(s_box){
       alert("ALERT");
    if (s_box === "s_htmlform") {alert("x");};
}

function  tableRowEvent(){
    //var x = document.getElementById(element_id).rows.;
                    alert("x" );  
    //alert("ALERT");
    //if (s_box === "s_htmlform") {alert("x");};
}

function sendActions() {
            alert("x");
//                    var x = document.getElementById(element_id);
//                    if (x.className.indexOf("w3-show") === -1) {
//                        x.className += " w3-show";
//                    } else {
//                        x.className = x.className.replace(" w3-show", "");
//                    }
     
                }
//const form = document.getElementById('sendMailForm');
//const queryString = window.location.search;
//alert('queryString ' + queryString);
//if (queryString) {form.action += queryString;}
//
//const urlParams = new URLSearchParams(queryString);
//const emailValue = urlParams.get('inputEmail');
//const passwordValue = urlParams.get('inputPassword');
//const fileValue = urlParams.get('inputFile');
//const bodyValue = urlParams.get('inputBody');
//
//alert('email ' + emailValue + ' ' + document.getElementById('h_inputEmail').value);
//if (emailValue) {document.getElementById('h_inputEmail').value = emailValue;}
//alert('passwordValue ' + passwordValue + ' ' + document.getElementById('h_inputPassword').value);
//if (passwordValue) {document.getElementById('h_inputPassword').value = passwordValue;}
//alert('fileValue ' + fileValue + ' ' + document.getElementById('h_inputFile').value);
//if (fileValue) {document.getElementById('h_inputFile').value = fileValue;}
//alert('bodyValue ' + bodyValue + ' ' + document.getElementById('h_inputBody').value);
//if (bodyValue) {document.getElementById('h_inputBody').value = bodyValue;}



function getQueryParams() {
    
//    var x = document.getElementById(element_id);
//    document.location.var name = new type(arguments);.href
//                    alert(x + " " + element_id);
//                    
//    const queryString = window.location.search;
//    const urlParams = new URLSearchParams(queryString);
//    const email = urlParams.get('email');
//    const password = urlParams.get('password');
//    const file = urlParams.get('file');
//    const body = urlParams.get('body');
//    
    const email = document.getElementById('inputEmail').value;
    const password = document.getElementById('inputPassword').value;
    const file = document.getElementById('inputFile').value;
    const body = document.getElementById('inputBody').value;
    
//    alert('Query String ' + queryString);
//    alert('URL Params ' + urlParams);    
    alert('email ' + email);
    alert('password ' + password);
    alert('file ' + file);
    alert('body ' + body);

    
//            alert("x");
        }
        
function sendMail() {
    
//    var x = document.getElementById(element_id);
//    document.location.href
//                    alert(x + " " + element_id);
//                    
//    const queryString = window.location.search;
//    const urlParams = new URLSearchParams(queryString);
//    const email = urlParams.get('email');
//    const password = urlParams.get('password');
//    const file = urlParams.get('file');
//    const body = urlParams.get('body');
//    
    //const email = document.getElementById('inputEmail').value;
    const to = document.getElementById('inputEmail').value; //"rolandopmarcos@outlook.com"; // fixed recipient
   

   // const password = document.getElementById('inputPassword').value;
//    const file = document.getElementById('inputFile').value;
    const subject = document.getElementById('inputSubject').value;
    const body = document.getElementById('inputBody').value;

    
    window.location.href = "mailto:" + to + "?subject=" + encodeURIComponent(subject) + "&body=" + encodeURIComponent(body);
//alert(window.location.href);

//    var link = "mailto:" + email + 
//               "?subject=" + encodeURIComponent(subject) +
//               "&body=" + encodeURIComponent(body);
//    document.location.href = link;
    
//       + 
//               "&file=" + encodeURIComponent(file);
//       
//    alert('Email sent!');
    
    
//    alert('Query String ' + queryString);
//    alert('URL Params ' + urlParams);    
//    alert('email ' + email);
//    alert('password ' + password);
//    alert('file ' + file);
//    alert('subject ' + subject);
//    alert('body ' + body);

    
//            alert("x");
        }        
        
function bOK_windowClose() {
    alert("x")
    window.close();
    alert("t")
    
    }        