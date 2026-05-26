<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Study Chat - SmartCampus</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #0f172a; color: #fff; height: 100vh; display: flex; flex-direction: column; }
        .header { background: #1e293b; padding: 1rem 2rem; }
        .header h1 { color: #6366f1; }
        .chat-container { flex: 1; max-width: 800px; margin: 1.5rem auto; width: 100%; display: flex; flex-direction: column; gap: 1rem; padding: 0 1rem; }
        #chatBox { flex: 1; background: #1e293b; border-radius: 12px; padding: 1rem; overflow-y: auto; min-height: 400px; max-height: 500px; }
        .message { margin-bottom: 0.75rem; padding: 0.5rem 1rem; background: #0f172a; border-radius: 8px; font-size: 0.9rem; }
        .system-msg { color: #6366f1; font-style: italic; }
        .input-row { display: flex; gap: 0.5rem; }
        #nameInput { width: 150px; padding: 10px; border: 1px solid #334155; background: #1e293b; color: #fff; border-radius: 8px; }
        #msgInput { flex: 1; padding: 10px; border: 1px solid #334155; background: #1e293b; color: #fff; border-radius: 8px; }
        button { padding: 10px 20px; background: #6366f1; color: white; border: none; border-radius: 8px; cursor: pointer; }
        #status { font-size: 0.8rem; color: #4ade80; padding: 0.25rem; }
    </style>
</head>
<body>
    <div class="header">
        <h1>💬 Study Group Chat</h1>
    </div>
    <div class="chat-container">
        <span id="status">Connecting...</span>
        <div id="chatBox"></div>
        <div class="input-row">
            <input type="text" id="nameInput" placeholder="Your name" value="Student">
            <input type="text" id="msgInput" placeholder="Type your message..." onkeypress="if(event.key==='Enter')sendMessage()">
            <button onclick="sendMessage()">Send</button>
        </div>
    </div>

    <script>
        // WebSocket connection (Group A - Socket requirement)
        var ws;
        var protocol = window.location.protocol === 'https:' ? 'wss:' : 'ws:';
        var wsUrl = protocol + '//' + window.location.host + '/SmartCampusWeb/chat';

        function connect() {
            ws = new WebSocket(wsUrl);

            ws.onopen = function() {
                document.getElementById("status").textContent = "✓ Connected to study group";
            };

            ws.onmessage = function(event) {
                var chatBox = document.getElementById("chatBox");
                var div = document.createElement("div");
                div.className = "message" + (event.data.startsWith("System:") ? " system-msg" : "");
                div.textContent = event.data;
                chatBox.appendChild(div);
                chatBox.scrollTop = chatBox.scrollHeight;
            };

            ws.onclose = function() {
                document.getElementById("status").textContent = "Disconnected. Reconnecting...";
                setTimeout(connect, 3000);
            };

            ws.onerror = function(error) {
                document.getElementById("status").textContent = "Connection error.";
            };
        }

        function sendMessage() {
            var name = document.getElementById("nameInput").value || "Student";
            var msg = document.getElementById("msgInput").value.trim();
            if (msg && ws && ws.readyState === WebSocket.OPEN) {
                ws.send(name + ": " + msg);
                document.getElementById("msgInput").value = "";
            }
        }

        connect();
    </script>
</body>
</html>