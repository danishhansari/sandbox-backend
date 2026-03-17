package com.sandbox;

import com.corundumstudio.socketio.SocketIOServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class SandboxApplication implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(SandboxApplication.class);

	@Autowired
	private SocketIOServer server;

	public static void main(String[] args) {
		SpringApplication.run(SandboxApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("socket.io server started: {}", server.isStarted());
	}
}
