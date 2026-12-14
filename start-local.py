import os
import subprocess

service_dir = os.path.abspath(os.path.join("services", "register-service"))
mvnw = os.path.join(service_dir, "mvnw.cmd" if os.name == "nt" else "mvnw")

# Start register-service (port 8081) and gateway (port 8000) as separate processes.
service = subprocess.Popen(
    [mvnw, "spring-boot:run"],
    cwd=service_dir,
)
gateway = subprocess.Popen(["node", "gateway/server.js"])

try:
    input("Servers starting! Press Enter (or Ctrl+C) to stop them...\n")
except (KeyboardInterrupt, EOFError):
    pass

if os.name == "nt":
    subprocess.run(["taskkill", "/F", "/T", "/PID", str(service.pid)], stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
else:
    service.terminate()
gateway.terminate()
print("Stopped all servers.")