const express = require('express');
const cors = require('cors');
const path = require('path');

const app = express();
const PORT = 3000;

app.use(cors());
app.use(express.json());

// Serve static files from the "frontend" folder
app.use(express.static(path.join(__dirname, '../frontend')));

// API route
app.post('/save-record', (req, res) => {
  console.log("req.body:", req.body);
  const { content } = req.body;
  console.log("Received content:", content);

  res.json({ message: `Data saved successfully! : ${content}` });
});

// Default route: serve index.html
app.get('/', (req, res) => {
  res.sendFile(path.join(__dirname, '../frontend/index.html'));
});

app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});