package se.anders_raberg.grpc;

import se.anders_raberg.grpc.HelloWorldClient;
import se.anders_raberg.grpc.HelloWorldServer;

import java.io.IOException;
import java.util.Arrays;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws IOException, InterruptedException {
        if (args[0].equals("client")) {
            HelloWorldClient client = new HelloWorldClient(args[1], 42420);
            String name = args[1];
            try {
                client.greet(name);
            } finally {
                client.shutdown();
            }

        } else {
            LOGGER.info("Server startup. Args = " + Arrays.toString(args));
            final HelloWorldServer helloWorldServer = new HelloWorldServer();

            helloWorldServer.start();
            helloWorldServer.blockUntilShutdown();
        }
    }
}