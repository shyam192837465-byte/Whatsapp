// Load Node.js's built-in "http" module so we can create a web server (no extra install needed).
const http = require("http");

// Create the server. This function runs every time someone sends a request to port 8081.
// "req" = the incoming request (URL, method like GET/POST, etc.)
// "res" = the response we send back to the browser or client
const server = http.createServer((req, res) => {
  // Tell the browser/client that our response is JSON data.
  res.setHeader("Content-Type", "application/json");

  // If someone sends a GET request to "/health", send {"status":"ok"} and stop here.
  if (req.method === "GET" && req.url === "/health") {
    res.end(JSON.stringify({ status: "ok" })); // Convert JS object to JSON text and finish the response.
    return; // Exit the function so none of the code below runs.
  }

  // If someone sends a GET request to "/" (the home route), send a hello-world message.
  if (req.method === "GET" && req.url === "/") {
    res.end(JSON.stringify({ message: "Hello, World!" }));
    return;
  }

  // For any other URL or method, set HTTP status 404 (Not Found) and send an error message.
  res.statusCode = 404;
  res.end(JSON.stringify({ error: "Not found" }));
});

// Start listening for requests on port 8081.
// The callback runs once the server is ready and prints helpful info to the terminal.
server.listen(8081, () => {
  console.log("Server running on http://localhost:8081");
  console.log("Start with: node services/register-service/server.js");
});
