package com.example.broadcast.client;

import java.util.Scanner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.lang.NonNull;
import org.springframework.messaging.converter.StringMessageConverter;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandler;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

public class BroadcastClient {

    public static void startClient(String host, int port) throws ExecutionException, InterruptedException {
        String url = "ws://" + host + ":" + port + "/chat";

        WebSocketStompClient stompClient = new WebSocketStompClient(new StandardWebSocketClient());
        stompClient.setMessageConverter(new StringMessageConverter());

        StompSessionHandler sessionHandler = new StompSessionHandlerAdapter() {};

        CompletableFuture<StompSession> future = stompClient.connectAsync(url, sessionHandler);
        StompSession session = future.join();

        session.subscribe("/topic/messages", new StompFrameHandler() {

        @Override
        public @NonNull java.lang.reflect.Type getPayloadType(StompHeaders headers) {
            return String.class;
}

            @Override
            public void handleFrame(StompHeaders headers, Object payload) {
                System.out.println("\n💬 " + payload.toString());
                System.out.print("> ");
            }
        });

        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);

        System.out.println("✅ Connected to broadcast server. Type messages:");
        while (true) {
            System.out.print("> ");
            String message = scanner.nextLine();
            if ("exit".equalsIgnoreCase(message)) break;
            session.send("/app/send", message);
        }

        session.disconnect();
        System.out.println("👋 Disconnected.");
    }
}

