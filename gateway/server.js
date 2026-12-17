const express = require("express");
const app = express();
const path = require("path");
app.use(require("cors")());
app.use(express.json());//to access the req.body 
app.get("/health", (req, res) => {
  res.json({ "health": "full" });
})
app.get("/api/register", async (req, res) => {
  res.sendFile(path.join(__dirname, "..", "web-ui", "index.html"))
})
app.get("/api/login", async (req, res) => {
  res.sendFile(path.join(__dirname, "..", "web-ui", "index.html"))
})
app.post("/api/register", async (req, res) => {
  try {
    const result = await fetch("http://localhost:8082/api/register", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(req.body)
    });
    const data = await result.json();
    res.status(result.status).json(data);
  }
  catch {
    res.status(503).json({ error: "port unavailabele" })
  }
})
app.post("/api/login", async (req, res) => {
  try {
    const result = await fetch("http://localhost:8082/api/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(req.body)
    });
    const data = await result.json();
    res.status(result.status).json(data);
  }
  catch {
    res.status(503).json({ error: "port unavailabele" })
  }
})
app.get("/api/profile", async (req, res) => {
  try {
    const result = await fetch("http://localhost:8082/api/login/verify", { headers: { Authorization: req.headers.authorization } })
    const data = await result.json()
    res.status(result.status).json(data)
  }
  catch {
    res.status(503).json({ error: "unavailable" })
  }
})
app.patch("/me", async (req, res) => {
  try {
    const result = await fetch("http://localhost:8082/api/profile/me", { method: "PATCH", headers: { "Content-Type": "application/json", Authorization: req.headers.authorization }, body: JSON.stringify(req.body) });
    const text = await result.text();
    res.status(result.status).json(text);
  }
  catch {
    res.status(503).json({ error: "unavailable" })
  }
}
)
app.listen(8000, () => {
  console.log("Gateway started on port 8000")
});