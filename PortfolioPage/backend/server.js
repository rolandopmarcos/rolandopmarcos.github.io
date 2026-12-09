/* global __dirname */

const express = require('express');
const cookieParser = require('cookie-parser')
const cors = require('cors');
const path = require('path');
const multer  = require('multer');
const fs = require('fs');



const app = express();
const PORT = 3000;


//var urlencodedParser = bodyParser.urlencoded({ extended: false })
app.use(cookieParser())
app.use(cors());
app.use(express.json());
app.use(express.urlencoded({ extended: true })); // for form data
//app.use(multer({ dest: path.join(__dirname, 'uploads/')}));
const filePath = path.join(__dirname, 'filerecs', 'user', 'userfile.json');

// Configure multer
//const upload = multer({ dest: path.join(__dirname, 'uploads/') });

const storage = multer.diskStorage({
  destination: (req, file, cb) => {
    cb(null, path.join(__dirname, 'uploads/'));
  },
  filename: (req, file, cb) => {
    const timestamp = Date.now();
    const safeName = file.originalname.replace(/\s+/g, '-');
    cb(null, `${timestamp}-${safeName}`);
  }
});

const upload = multer({ storage: storage });



// Serve static files from the "frontend" folder
app.use(express.static(path.join(__dirname, '../frontend')));
//app.use('/uploads', express.static(path.join(__dirname, 'uploads')));


console.log("Start: ");
app.get('/deleteUser/:id', function (req, res) {
   // First read existing users.
    console.log(" req.params.Id " + req.params.Id);
    console.log(" req.query.Id " + req.query.Id);
    
    const contentId  = req.params.Id;
   if (contentId === "")
   {  console.log("No data to delete" );
      return;
   }
   
   try
   {
        const fileContent = fs.readFileSync(filePath, 'utf-8');
        var users = JSON.parse(fileContent);
        const id = req.params.id.trim();
        console.log( ' users before user = users["user" + id]');

        var user = users["user" + id];
        if (!user)  {
            console.log( ' not found error ');
            return res.status(404).json({success: false, message: `user${id} not found`});
        }
        console.log( ' users before delete ' +  user.user + ' ' + user.name + ' ' + user.password + ' ' + user.profession);
        delete users["user" + id];  
        // Write back to file (overwrite value?)
        console.log('users ' + users);
        fs.writeFileSync(filePath, JSON.stringify(users, null, 2));

        //console.log( ' Object.keys(users) ' + Object.keys(users) );
        console.log( ' deleted. user.name ' +  user.user + ' ' + user.name + ' ' + user.password + ' ' + user.profession);
      
        res.json({ message: `Data deleted successfully! : `,
                success: true,
                user: user.user,
                name: user.name,
                password: user.password,
                profession: user.profession,
                id: user.id                
        });
        console.log('bye. server '); 
     
    } catch (err) {
        res.status(500).json({ error: 'File/database error', details: err.message });    
  }
   
     
   });

console.log("/listUsers");
// This responds a GET request for the /list_user page.
app.get('/listUsers', function (req, res) {
   console.log("Got a GET request for /list_user");
   //res.send('Page Listing');
    
    // Read existing file (or start empty if not found)
    let existingData = {};

    if (fs.existsSync(filePath)) {
        console.log("filePath " + filePath);
        const fileContent = fs.readFileSync(filePath, 'utf-8', 
            function (err, data) {
                console.log( data );
                res.end( data );
            });
        console.log("fileContent " + fileContent );

        existingData = JSON.parse(fileContent);
    }

    // Send back the updated data to frontend
    res.json({
      message: 'Records read successfully',
      count: Object.keys(existingData).length,
      data: existingData
    });
/*
    fs.readFile( __dirname + "/" + "users.json", 'utf8', 
        function (err, data) {
        console.log( data );
        res.end( data );
   });
   */
});


console.log('/:id');
app.get('/:id', function (req, res) {
   // First read existing users.
   console.log( "req.body " + req.body.id );
   
   const contentId  = req.params.Id;
   console.log( "req.query " + req.query.id );
   console.log( "req.params " + req.params.id );

   if (contentId === "")
   {  console.log("No data to search " );
      return;
   }
   const fileContent = fs.readFileSync(filePath, 'utf-8');
   var users = JSON.parse(fileContent);
   const id = req.params.id.trim();

   var user = users["user" + id];
   if (!user)  {
       console.log( ' not found error ');
      return res.status(404).json({success: false, message: `user${id} not found`});
   }

   //console.log( ' Object.keys(users) ' + Object.keys(users) );
   //console.log( ' user.name ' );
   console.log( ' user.name ' +  user.user + ' ' + user.name + ' ' + user.password + ' ' + user.profession);
      // Prepare output in JSON format
/*      
   response = {
      user: user.user,
      name: user.name,
      password: user.password,
      profession: user.profession,
      
   };
   console.log(response);
   res.end(JSON.stringify(response));
*/
res.json({ message: `Data retrieved successfully! : `,
                success: true,
                user: user.user,
                name: user.name,
                password: user.password,
                profession: user.profession,
                id: user.id
                
     });
   console.log('bye. server '); 
     
     
     
   });


/*
app.get('/:id', function (req, res) {
   // First read existing users.
   fs.readFileSync( filePath, 'utf8', function (err, data) {
      console.log('JSON.parse( data ) '+ JSON.parse( data ));
      
      var users = JSON.parse( data );
      var user = users["user" + req.params.id];
      //var user = users[0] 

      console.log( 'filePath ' + filePath + ' req.params.id ' + req.params.id);

      console.log(  user );
      console.log(  users );

      console.log(  typeof(user));

      //console.log( user.user + ' '+ user.name);
      
      res.end(JSON.stringify(user));
   });
})
*/








//cookies sent by the client
app.get('/cookies', function(req, res) {
   console.log("Cookies: ", req.cookies)
})
console.log("/cookies ");

console.log("/");

// Default route: serve index.html

app.get('/', (req, res) => {
  res.sendFile(path.join(__dirname, '../frontend/index.html'));
});

// API route
app.post('/save-record', (req, res) => {
  console.log("req.body:", req.body);
  const { content } = req.body;
  console.log("Received content:", content);

  res.json({ message: `Data saved successfully! : ${content}` });
});

console.log('/save-users');
// backend route
app.post('/save-users', async (req, res) => {
  console.log("/save-users");
  var records = req.body; // should be an array
  console.log("req.body:", req.body);



// If it's not already an array, convert object into array of {identifier, ...fields}
  if (!Array.isArray(records)) {
    records = Object.entries(records).map(([key, value]) => ({
      user: key,   // preserve "user1", "user2", "user3"
      name: value.name,
      password: value.password,
      profession: value.profession,
      id: value.id
      //...value           // include the actual user fields
    }));
  }

  console.log("records:", records);

  if (records.length === 0) {
    return res.status(400).json({ error: 'No records provided' });
  }



// If it's a single object, wrap it in an array
//  if (!Array.isArray(records)) {
//    records = [records];
//  }

  try {

    // Get just the folder path from the full file path
    const folderPath = path.dirname(filePath);

    // Create the folder if it doesn't exist
    // { recursive: true } means it creates all missing parent folders automatically
    if (!fs.existsSync(folderPath)) {
        fs.mkdirSync(folderPath, { recursive: true });
    }

    // Read existing file (or start empty if not found)
    let existingData = {};
    if (fs.existsSync(filePath)) {
      const fileContent = fs.readFileSync(filePath, 'utf-8');
      existingData = JSON.parse(fileContent);
    }


    console.log("records.length:", records.length);
    // Append new records into existingData
    for (const record of records) {
      existingData[record.user] = record;
    }

    // Write back to file
    fs.writeFileSync(filePath, JSON.stringify(existingData, null, 2));

    
    // Send back the updated data to frontend
    res.json({
      message: 'Records uploaded and appended successfully',
      count: records.length,
      data: existingData
    });




  } catch (err) {
    res.status(500).json({ error: 'File/database error', details: err.message });

  }

});



console.log("/getme ");

// This responds with "Hello World" on the homepage
app.get('/getme', function (req, res) {
   console.log("Got a GET request for the homepage");
   res.send('Hello GET');
});

console.log("/process_get ");
app.get('/process_get', function (req, res) {
  
   // Prepare output in JSON format
   response = {
      first_name:req.query.first_name,
      last_name:req.query.last_name
   };
   console.log(response);
   res.end(JSON.stringify(response));
});

console.log("/process_post ");
app.post('/process_post', function (req, res) {
   // Prepare output in JSON format
   response = {
      first_name:req.body.first_name,
      last_name:req.body.last_name
   };
   console.log(response);
   res.end(JSON.stringify(response));
});



// File upload route
/*
app.post('/upload', upload.single('file'), (req, res) => {
  console.log('Uploaded file info:', req.file);
  res.json({ message: 'File uploaded successfully!', file: req.file });
});
*/

console.log("/upload");
app.post('/upload', upload.single('file'), (req, res) => {
  console.log('Uploaded file info:', req.file);

  res.json({
    message: 'File uploaded successfully!',
    filename: req.file.filename,   // saved filename with timestamp
    original: req.file.originalname, // original name from user
    path: req.file.path
  });
});




// This responds a DELETE request for the /del_user page.
app.delete('/del_user', function (req, res) {
   console.log("Got a DELETE request for /del_user");
   res.send('Hello DELETE');
});

console.log("/addUser ");
app.post('/addUser', function (req, res) {
   console.log("Got a POST request for the homepage");
    //compose the one object array

var records = req.body; // should be an array
console.log("req.body:", req.body);

// If it's a single object, wrap it in an array
   
if (!Array.isArray(records)) {
    records = [records];
}

console.log("records:", records);

if (records.length === 0) {
    return res.status(400).json({ error: 'No records provided' });
  }

    try {

    // Get just the folder path from the full file path
    const folderPath = path.dirname(filePath);

    // Create the folder if it doesn't exist
    // { recursive: true } means it creates all missing parent folders automatically
    if (!fs.existsSync(folderPath)) {
        fs.mkdirSync(folderPath, { recursive: true });
    }

    // Read existing file (or start empty if not found)
    let existingData = {};
    if (fs.existsSync(filePath)) {
      const fileContent = fs.readFileSync(filePath, 'utf-8');
      existingData = JSON.parse(fileContent);
    }


    console.log("records.length:", records.length);
    // Append new records into existingData
    for (const record of records) {
      existingData[record.user] = record;
      console.log("record " + record);
    }
    // Append new records into existingData
    //console.log(" existingData " + existingData);
    //existingData[dataToAdd.user] = dataToAdd;
    // Write back to file
    fs.writeFileSync(filePath, JSON.stringify(existingData, null, 2));

    // Send back the updated data to frontend
    /*
    res.json({
      message: 'Record added successfully',
      data: records
    });
*/
/*
    res.json({
      message: 'Record added successfully',
      data: records
    }); // now safe
    */
    res.send('<p>' + 'Record added successfully' + '</p>');

    } catch (err) {
    res.status(500).json({ error: 'File/database error', details: err.message });

  }

});



// This responds a GET request for abcd, abxcd, ab123cd, and so on
app.get('/ab*cd', function(req, res) {   
   console.log("Got a GET request for /ab*cd");
   res.send('Page Pattern Match');
});

console.log('app.listen');
app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});