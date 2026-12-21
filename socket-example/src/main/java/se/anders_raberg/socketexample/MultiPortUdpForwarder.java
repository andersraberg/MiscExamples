package se.anders_raberg.socketexample;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class MultiPortUdpForwarder {

    // Example: listen on these ports
    private static final List<Integer> INPUT_PORTS = List.of(11111, 11112, 11113);

    // Example recipients
    private static final List<SocketAddress> RECIPIENTS = List.of( //
            new InetSocketAddress("127.0.0.1", 12345), //
            new InetSocketAddress("127.0.0.1", 12346));

    public static void main(String[] args) throws IOException {
        // Create selector
        Selector selector = Selector.open();

        // Map channels to ports for logging/debug
        Map<DatagramChannel, Integer> channelPorts = new HashMap<>();

        // Create and register one DatagramChannel per port
        for (int port : INPUT_PORTS) {
            DatagramChannel channel = DatagramChannel.open();
            channel.bind(new InetSocketAddress(port));
            channel.configureBlocking(false); // required for Selector

            // Register for read readiness
            channel.register(selector, SelectionKey.OP_READ);
            channelPorts.put(channel, port);

            System.out.println("Listening on UDP port " + port);
        }

        ByteBuffer buffer = ByteBuffer.allocate(2048);

        // Main selector loop
        while (true) {
            // Block until at least one channel is ready
            selector.select();

            // Iterate over ready channels
            Iterator<SelectionKey> keys = selector.selectedKeys().iterator();
            while (keys.hasNext()) {
                SelectionKey key = keys.next();
                keys.remove(); // important!

                if (!key.isValid() || !key.isReadable())
                    continue;

                DatagramChannel channel = (DatagramChannel) key.channel();
                buffer.clear();

                SocketAddress sender = channel.receive(buffer);
                if (sender == null)
                    continue;

                buffer.flip();

                int port = channelPorts.get(channel);
                System.out.printf("Received %d bytes on port %d from %s%n", buffer.remaining(), port, sender);

                // Forward to all recipients
                for (SocketAddress target : RECIPIENTS) {
                    try {
                        buffer.rewind();
                        channel.send(buffer, target);
                    } catch (IOException e) {
                        System.err.printf("Failed to send from port %d to %s: %s%n", port, target, e);
                    }
                }
            }
        }
    }
}
