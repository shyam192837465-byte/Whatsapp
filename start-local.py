# Load Python's built-in "subprocess" module to run other programs (like Node.js).
import subprocess

# Start register-service (port 8081) and gateway (port 8000) as separate processes.
service = subprocess.Popen(["node", "services/register-service/server.js"])
gateway = subprocess.Popen(["node", "gateway/server.js"])

# Wait until you press Enter (or Ctrl+C), then stop both servers cleanly.
try:
    input("Servers starting! Press Enter (or Ctrl+C) to stop them...\n")
except (KeyboardInterrupt, EOFError):
    pass

# Shut down both background server processes before exiting.
service.terminate()
gateway.terminate()
print("Stopped all servers.")
