package com.sandbox.socket;

import com.corundumstudio.socketio.SocketIONamespace;
import com.corundumstudio.socketio.SocketIOServer;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class EditorNamespace {

    private final SocketIOServer server;

    public EditorNamespace(SocketIOServer server) {
        this.server = server;
    }

    @PostConstruct
    public void init() {
        SocketIONamespace editor = server.addNamespace("/editor");

        editor.addConnectListener(client -> {
            System.out.println("[EDITOR] Connected: " + client.getSessionId());
        });

        editor.addEventListener("message", String.class, (client,data, ackSender) -> {
            System.out.println("Print data" + data);
        });

        editor.addDisconnectListener(client -> {
            System.out.println("[EDITOR] Disconnected");
        });
    }

}
