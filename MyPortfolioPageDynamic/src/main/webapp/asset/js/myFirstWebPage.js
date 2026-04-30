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
