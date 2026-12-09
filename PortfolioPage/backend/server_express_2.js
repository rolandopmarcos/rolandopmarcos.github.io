// server_express.js

const express = require('express');
const cors = require('cors');
const bodyParser = require('body-parser');
const path = require('path');

const app = express();
const PORT = 3000;

// Middleware
app.use(cors());
app.use(bodyParser.json());

// Serve static frontend files (your index.html and others)
app.use(express.static(path.join(__dirname, '../frontend')));
// Adjust "../frontend" to the actual folder where index.html lives

// API route
app.post('/save-record', (req, res) => {
  const { content } = req.body;
  console.log("Received:", content);

  // Respond with JSON
  //res.json({ message: `Record saved: ${content}` });
});

// Start server
app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});