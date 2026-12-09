// server_express.js
const express = require('express');
const cors = require('cors');
//const bodyParser = require('body-parser');

const app = express();

app.use(cors());
app.use(express.json()); // important!



//Example: reaceive data from frontend - Route to handle POST /save-record


app.post('/save-record', (req, res) => { 
	
console.log("req.body:", req.body);   // shows the full object


	const { content } = req.body;  //data is content
	//console.log("Received:" ,  { content });
	console.log("Received content:", content);


	res.json( {message: `Data saved successfully! : ${ content }`});
        });

    
//Important: Render uses a dynamic port.

//const PORT = process.env.PORT || 3000;
const PORT = 3000;

app.listen(PORT, () => {
	console.log(`Server running on port ${PORT}`);
});
