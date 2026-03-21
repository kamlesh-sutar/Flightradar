package com.raw.ProjectA.websocket;

import com.raw.ProjectA.model.LiveGeoData;
import com.raw.ProjectA.service.LiveGeoDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JacksonJsonParser;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.List;
import java.util.Map;

@Component
public class FlightWebSocketHandler extends TextWebSocketHandler {

    JacksonJsonParser jsonParser = new JacksonJsonParser();

    @Autowired
    private LiveGeoDataService liveGeoDataService;

    @Override
    public void afterConnectionEstablished(org.springframework.web.socket.WebSocketSession session) throws Exception {
        // Handle new WebSocket connection here
        System.out.println("New WebSocket connection established: " + session.getId());
    }

    @Override
    protected void handleTextMessage(org.springframework.web.socket.WebSocketSession session, org.springframework.web.socket.TextMessage message) throws Exception {
        // Handle incoming WebSocket messages here
        String payload = message.getPayload();
        Map<String, Object> jsonData = jsonParser.parseMap(payload);
        // Process the payload as needed
        System.out.println("Received message: " + payload);

        List<LiveGeoData> nearByAircrafts = liveGeoDataService.getNearByAircraft(Double.parseDouble(jsonData.get("long").toString()),
                Double.parseDouble(jsonData.get("lat").toString()),
                Double.parseDouble(jsonData.get("maxDistance").toString()));

        // Optionally, send a response back to the client
        session.sendMessage(new org.springframework.web.socket.TextMessage(nearByAircrafts.toString()));
    }
}
