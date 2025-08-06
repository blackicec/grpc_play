package com.data.harmonizer;

import com.data.harmonizer.services.DataUpdateService;
import com.data.harmonizer.services.PingService;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class Main {
	final static int RPC_SERVICE_PORT = 7002;

	public static void main(String[] args) throws InterruptedException, IOException {
		System.out.println( "The Harmonizer service is now ready for use..." );

		Server server = ServerBuilder.forPort(RPC_SERVICE_PORT)
			.addService(new DataUpdateService())
			.addService(new PingService())
			.build();

		Runtime.getRuntime().addShutdownHook(new Thread(() -> {
			server.shutdown();
			System.out.println("Successfully stopped the server");
		}));

		server.start();
		server.awaitTermination();
	}

}
