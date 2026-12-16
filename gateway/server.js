import http from "http";
import fs from "fs";

const port = 8000;
const html = "web-ui/index.html";

const server = http.createServer((req, res) => {

  /*
  if (req.url == "/api/register/count") {
    res.setHeader("Content-Type", "application/json");
    res.end(JSON.stringify({ count:  }));
  }
    */
  if (req.url == "/api/register" || req.url == "/api/login") {
    res.setHeader("Content-Type", "text/html");
    res.end(fs.readFileSync(html));
  }

  else if (req.url == "/health") {
    res.setHeader("Content-Type", "application/json")
    res.end(JSON.stringify({ health: "full" }));
  }

  else {
    res.setHeader("Content-Type", "application/json");
    res.end(JSON.stringify({ error: "error" }));
  }

})
server.listen(port, () => {
  console.log("gateway was running successfluuy");
})