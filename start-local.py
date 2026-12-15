import subprocess

# Start register-service (port 8081) and gateway (port 8000).
service = subprocess.Popen("mvnw.cmd spring-boot:run", cwd="services/register-service", shell=True)
gateway = subprocess.Popen("node gateway/server.js", shell=True)

# Wait until you press Enter (or Ctrl+C).
try:
    input("Open http://localhost:8000 once ready. Press Enter to stop.\n")
except (KeyboardInterrupt, EOFError):
    pass

# Stop both servers and their child processes.
for p in (service, gateway):
    subprocess.run(["taskkill", "/F", "/T", "/PID", str(p.pid)], stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)

print("Stopped!")
