// Load Node.js's built-in "http" module to create the gateway server.
const http = require("http");

// Port 8000 is the gateway; port 8081 is our register-service.
const GATEWAY_PORT = 8000;
const SERVICE_URL = "http://localhost:8081";

// Create the gateway server. "async" lets us use "await fetch(...)" to forward requests.
const server = http.createServer(async (req, res) => {
  // Allow browser pages (like web-ui/index.html) to call this gateway.
  res.setHeader("Access-Control-Allow-Origin", "*");
  res.setHeader("Content-Type", "application/json");

  // By default, forward the exact same path the user asked for (like "/health").
  let targetPath = req.url;

  // If someone visits "/test", change the path to "/" before forwarding to port 8081.
  if (req.url === "/test") {
    targetPath = "/";
  }

  try {
    // Forward the request to port 8081 and wait for its response.
    const reply = await fetch(SERVICE_URL + targetPath);
    const data = await reply.text();

    // Send port 8081's status code (like 200 or 404) and body back to the caller.
    res.statusCode = reply.status;
    res.end(data);
  } catch (error) {
    // If port 8081 is turned off, return a 502 error instead of crashing the gateway.
    res.statusCode = 502;
    res.end(JSON.stringify({ error: "Could not reach service on port 8081" }));
  }
});

// Start listening for requests on port 8000.
server.listen(GATEWAY_PORT, () => {
  console.log("Gateway running on http://localhost:8000");
  console.log("Forwarding requests to http://localhost:8081");
});
