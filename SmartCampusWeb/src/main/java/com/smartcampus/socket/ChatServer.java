package com.smartcampus.socket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@ServerEndpoint("/chat")
public class ChatServer {
    private static Set<Session> clients = Collections.synchronizedSet(new HashSet<>());

    @OnOpen
    public void onOpen(Session session) {
        clients.add(session);
        System.out.println("New client connected: " + session.getId());
        broadcast("System: A new student joined the study group!");
    }

    @OnMessage
    public void onMessage(String message, Session sender) {
        System.out.println("Message received: " + message);
        // Broadcast to all connected clients
        broadcast(message);
    }

    @OnClose
    public void onClose(Session session) {
        clients.remove(session);
        System.out.println("Client disconnected: " + session.getId());
        broadcast("System: A student left the study group.");
    }

    @OnError
    public void onError(Session session, Throwable error) {
        clients.remove(session);
        error.printStackTrace();
    }

    private void broadcast(String message) {
        synchronized (clients) {
            for (Session client : clients) {
                if (client.isOpen()) {
                    try {
                        client.getBasicRemote().sendText(message);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}