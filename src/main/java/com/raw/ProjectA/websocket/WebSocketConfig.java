package com.raw.ProjectA.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final FlightWebSocketHandler flightWebSocketHandler;

    public WebSocketConfig(FlightWebSocketHandler flightWebSocketHandler) {
        this.flightWebSocketHandler = flightWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(flightWebSocketHandler, "/flight-data")
                .setAllowedOrigins("*");

    }
}
