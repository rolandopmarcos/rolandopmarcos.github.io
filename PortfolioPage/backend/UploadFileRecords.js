const fs = require('fs');

const rawData = fs.readFileSync('users.json', 'utf-8');
const users = JSON.parse(rawData);

console.log(users); // Array of objects

