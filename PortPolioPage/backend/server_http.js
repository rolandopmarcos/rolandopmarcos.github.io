const var express = require('express');
const cors = require('cors');
const app = express();

app.use(cors()); //allow requests from your frontend
app.use('express.json()); //read json data

//Example: reaceive data from frontend
app.post(/save-record', (req, res) => { 
	const.data = req.body;
	console.log('Received:' data);
	res.json( {message: 'Data saved successfully!', received: data});
        });
//Important: Render uses a dynamic port.

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
	console.log(`Server running on port ${PORT}`);
});

