# 📡 Broadcast Server (Spring Boot + WebSocket)

A simple **real-time broadcast server** built with **Spring Boot** and **STOMP over WebSocket**.  
It allows multiple clients to connect, send messages, and receive broadcast messages from all other clients — like a basic chat app.
---
Project url - https://roadmap.sh/projects/broadcast-server

## 🚀 Features

- ✅ CLI-based application
- ✅ Two modes:
    - `start` → launches the **WebSocket broadcast server**
    - `connect` → runs a **CLI WebSocket client**
- ✅ Broadcast messages to all connected clients
- ✅ Supports custom host and port
- ✅ Handles multiple clients gracefully
- ✅ Uses Spring Boot’s STOMP message broker


---

## ⚙️ Requirements

- Java 17+
- Maven 3+

---

## 🧰 Build

```bash

mvn clean package
Generates the runnable jar:

target/broadcast-1.0.0.jar
▶️ Usage
1️⃣ Start the Server (Default Port: 8080)

java -jar target/broadcast-1.0.0.jar start
Or specify a custom port:

java -jar target/broadcast-1.0.0.jar start --server.port=9090
2️⃣ Start a Client
In another terminal:

java -jar target/broadcast-1.0.0.jar connect
By default, connects to ws://localhost:8080/chat.

You can specify host and port:

java -jar target/broadcast-1.0.0.jar connect --host localhost --port 9090

3️⃣ Send Messages
Once connected, type any message and press Enter:

> Hello everyone!
💬 Hello everyone!
Run multiple clients — each one will receive broadcasts from others.

Type exit to disconnect:

> exit
👋 Disconnected.
🔗 API Endpoints
🧭 WebSocket Endpoint

Type	URL	Description
WebSocket	ws://localhost:8080/chat	WebSocket STOMP endpoint

💬 STOMP Message Mapping
Direction	Destination	Description
📤 Client → Server	/app/send	Send a message to the server
📥 Server → Client	/topic/messages	Broadcasted message destination

📄 Example Flow
Client sends:

"Hello from Client 1"
to /app/send

Server receives and broadcasts to /topic/messages

All connected clients subscribed to /topic/messages receive:

💬 Hello from Client 1
🧠 Architecture
Server:
Spring Boot WebSocket server with STOMP broker (SimpleBroker)

Client:
Java CLI using WebSocketStompClient and StandardWebSocketClient

Protocol:
STOMP over WebSocket

🧪 Example Demo
Terminal 1:

java -jar target/broadcast-1.0.0.jar start
Terminal 2:

java -jar target/broadcast-1.0.0.jar connect
Terminal 3:

java -jar target/broadcast-1.0.0.jar connect
🗣 Client 1 types:

> Hello World
📡 Client 2 sees:

💬 Hello World
🎉 Real-time broadcast achieved!
