// asset/js/my_jquery.js

//$(function() {
//	$("#l_default").hide(1000); // hide id = 'l_default' using # operator after 300 ms
//	$(".label-danger").html("Shark is dangerous"); // change content using 'html'
// });
 
// toggle 'warning label' based on click on the button 'Toggle Warning Label'
//$(function() {
//	$('#b_warning').on('click', 
//		function(){
//			$('#l_warning').toggle();
//			});
//	});
	
// toggle panels according to the clicked-buttons
//$(function(){
//	$('.label-btn').on('click', function(){ // select class 'label-btn'
//		var labelId = $(this).attr('label_id'); // store the attribute value of 'label_id'
//		$('#' + labelId).toggle(); // toggle the label with id stored in 'label_id'
//		});
// });
 
//$(function() {
//	$("#w3-container_primary").hide(); // hide id = 'primary' using # operator after 300 ms
//        $("#w3-container_success").hide(); // hide id = 'success' using # operator after 300 ms
//        $("#w3-container_info").hide(); // hide id = 'info' using # operator after 300 ms
// });

//$(function() {
//	$("#l_primary").hide(); // hide id = 'l_default' using # operator after 300 ms
//        $("#l_success").hide(); // hide id = 'l_default' using # operator after 300 ms
//        $("#l_info").hide(); // hide id = 'l_default' using # operator after 300 ms
// });

//$(function() {
//	$("#w3-container_primary").hide(); // hide id = 'l_default' using # operator after 300 ms
//        $("#w3-container_success").hide(); // hide id = 'l_default' using # operator after 300 ms
//        $("#w3-container_info").hide(); // hide id = 'l_default' using # operator after 300 ms
////	$(".label-primary").html("Primary-two"); // change content using 'html'
// });

 
 //orig
// $(function() {
//	$('#b_default').on('click', 
//		function(){
//			$('#l_default').toggle();
//			});
//        
//        $('#b_primary').on('click', 
//		function(){
//			$('#l_primary').toggle();
//			});
//	
//        $('#b_success').on('click', 
//		function(){
//			$('#l_success').toggle();
//			});
//        
//        $('#b_info').on('click', 
//		function(){
//			$('#l_info').toggle();
//			});
//        });
// 
//$(function() {
//	$('#b_primary').on('click', 
//		function(){
//			$('#l_primary').toggle();
//			});
//                        
//        $('#b_success').on('click', 
//		function(){
//			$('#l_success').toggle();
//			});
//	});
//        
// $(function() {
//	$('#b_success').on('click', 
//		function(){
//			$('#l_success').toggle();
//			});
//	});
// $(function() {
//	$('#b_info').on('click', 
//		function(){
//			$('#l_info').toggle();
//			});
//	});

$(function() {
	$('#b_default').on('click', 
		function(){
                    $('#w3-container_default').toggle();
                        
			});
                        
        });

$(function() {        
        $('#b_primary').on('click', 
		function(){
                    
			$('#w3-container_primary').toggle();
                        
			});
        });

$(function() {        
        $('#b_success').on('click', 
		function(){
                    
			$('#w3-container_success').toggle();
			});
        });

$(function() {
        $('#b_info').on('click', 
		function(){
                    $('#w3-container_info').toggle();                        
                    });
        });

$(function() {
        $('#b_danger').on('click', 
		function(){                   
                        var x = document.getElementById("s_opt");
                        //alert("s_opt " + x.value);
                        if (x.value === "s_htmlform") {
                            document.location.href='http://localhost:9080/SimpleRestDB/posts';
//                            document.location.href='http://localhost:8383/HTML5Website/MyFirstFormPage.html/';}
                        }
                        else if (x.value === "s_jsp") {
                            document.location.href='http://localhost:9080/PortPagePostJSP/GuestPost.jsp';
                            //document.location.href='http://localhost:9080/IfThenElseStatement/';
                        }
                        else if (x.value === "s_react") {
                            document.location.href='http://localhost:3000/';
                        }
                        else //(x.value === "s_struts")                        
                        {
                            document.location.href='http://localhost:9080/IfThenElseStatement/';
                        };
                    });
        });

 
$(function() {
        $('#b_warning').on('click', 
		function(){ 
                    document.location.href='http://localhost:3000/';
//http://localhost:8383/HTML5Website/jquery.html';    
//http://localhost:8080/Login/
                    });
        });

$(function() {
        $('#table_row').on('mouseclicked', 
		function(){ 
                    alert("x");
                    //document.location.href='http://localhost:3000/';
//http://localhost:8383/HTML5Website/jquery.html';    
//http://localhost:8080/Login/
                    });
        });
