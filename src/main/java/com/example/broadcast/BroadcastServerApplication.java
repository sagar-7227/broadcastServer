package com.example.broadcast;

import com.example.broadcast.client.BroadcastClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BroadcastServerApplication {

	public static void main(String[] args) throws Exception {
		if (args.length > 0 && args[0].equalsIgnoreCase("connect")) {
			// default host and port
			String host = "localhost";
			int port = 8080;

			// parse CLI args
			for (int i = 1; i < args.length; i++) {
				switch (args[i]) {
					case "--port":
						if (i + 1 < args.length) {
							port = Integer.parseInt(args[++i]);
						}
						break;
					case "--host":
						if (i + 1 < args.length) {
							host = args[++i];
						}
						break;
				}
			}

			System.out.println("🔗 Connecting to " + host + ":" + port);
			BroadcastClient.startClient(host, port);

		} else {
			// default server mode
			SpringApplication.run(BroadcastServerApplication.class, args);
		}
	}

}
