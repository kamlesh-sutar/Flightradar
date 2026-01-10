package com.raw.ProjectA.websocket;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class FlightWebSocketHandler extends TextWebSocketHandler {

    @Override
    public void afterConnectionEstablished(org.springframework.web.socket.WebSocketSession session) throws Exception {
        // Handle new WebSocket connection here
        System.out.println("New WebSocket connection established: " + session.getId());
    }

    @Override
    protected void handleTextMessage(org.springframework.web.socket.WebSocketSession session, org.springframework.web.socket.TextMessage message) throws Exception {
        // Handle incoming WebSocket messages here
        String payload = message.getPayload();
        // Process the payload as needed
        System.out.println("Received message: " + payload);

        // Optionally, send a response back to the client
        session.sendMessage(new org.springframework.web.socket.TextMessage("Message received"));
    }

}
