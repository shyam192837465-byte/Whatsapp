import http from "http";

const GATEWAY_PORT = 8000;
const SERVICE_URL = "http://localhost:8081";

const server = http.createServer(async (req, res) => {
  res.setHeader("Access-Control-Allow-Origin", "*");
  res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
  res.setHeader("Access-Control-Allow-Headers", "Content-Type");
  res.setHeader("Content-Type", "application/json");

  // Handle browser CORS preflight requests
  if (req.method === "OPTIONS") {
    res.statusCode = 204;
    res.end();
    return;
  }

  // Read incoming request body for POST/PUT requests
  const chunks = [];
  for await (const chunk of req) {
    chunks.push(chunk);
  }
  const body = chunks.length > 0 ? Buffer.concat(chunks).toString() : undefined;

  try {
    const fetchOptions = {
      method: req.method,
      headers: { "Content-Type": "application/json" },
    };
    if (body && req.method !== "GET" && req.method !== "HEAD") {
      fetchOptions.body = body;
    }

    const reply = await fetch(SERVICE_URL + req.url, fetchOptions);
    const data = await reply.text();

    res.statusCode = reply.status;
    res.end(data);
  } catch (error) {
    res.statusCode = 502;
    res.end(JSON.stringify({ error: "Could not reach service on port 8081" }));
  }
});

server.listen(GATEWAY_PORT, () => {
  console.log("Gateway running on http://localhost:8000");
  console.log("Forwarding requests to http://localhost:8081");
});