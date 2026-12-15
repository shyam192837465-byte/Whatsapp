// Load Node.js built-in modules (no npm install needed).
const http = require("http");
const fs = require("fs");
const path = require("path");

// Port 8000 is the gateway; port 8081 is register-service.
const GATEWAY_PORT = 8000;
const SERVICE_URL = "http://localhost:8081";

// Path to web-ui/index.html so http://localhost:8000 can display the Register page.
const HTML_FILE = path.join(__dirname, "..", "web-ui", "index.html");

// Create the gateway server. "async" lets us wait for request bodies and fetch() calls.
const server = http.createServer(async (req, res) => {
  // Allow browsers to send GET and POST JSON requests to this gateway.
  res.setHeader("Access-Control-Allow-Origin", "*");
  res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
  res.setHeader("Access-Control-Allow-Headers", "Content-Type");

  // Browsers send an OPTIONS check before a POST JSON request; reply 204 OK.
  if (req.method === "OPTIONS") {
    res.statusCode = 204;
    res.end();
    return;
  }

  // When someone opens http://localhost:8000 (or /register), show web-ui/index.html.
  if (req.method === "GET" && (req.url === "/" || req.url === "/register")) {
    const html = fs.readFileSync(HTML_FILE);
    res.setHeader("Content-Type", "text/html");
    res.end(html);
    return;
  }

  // Read the incoming body text (used when the form sends POST data like /api/register).
  let body = "";
  for await (const chunk of req) {
    body += chunk;
  }

  // Prepare the options for forwarding the request to port 8081.
  const options = {
    method: req.method,
    headers: { "Content-Type": "application/json" },
  };

  // Only attach a body for non-GET requests (GET/HEAD requests cannot carry a body).
  if (req.method !== "GET" && req.method !== "HEAD" && body !== "") {
    options.body = body;
  }

  try {
    // Forward the request to register-service on port 8081 and wait for its reply.
    const reply = await fetch(SERVICE_URL + req.url, options);
    const data = await reply.text();

    // Send port 8081's status code and JSON response back to the browser.
    res.setHeader("Content-Type", "application/json");
    res.statusCode = reply.status;
    res.end(data);
  } catch (error) {
    // If port 8081 is turned off, return 502 instead of crashing the gateway.
    res.setHeader("Content-Type", "application/json");
    res.statusCode = 502;
    res.end(JSON.stringify({ error: "Could not reach service on port 8081" }));
  }
});

// Start listening on port 8000.
server.listen(GATEWAY_PORT, () => {
  console.log("Gateway running on http://localhost:8000");
  console.log("Open http://localhost:8000 in your browser to view the Register page");
  console.log("Forwarding API requests to http://localhost:8081");
});
