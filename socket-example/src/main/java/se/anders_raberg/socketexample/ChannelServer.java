package se.anders_raberg.socketexample;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.util.logging.Logger;

public class ChannelServer {
    private static final Logger LOGGER = Logger.getLogger(ChannelServer.class.getName());

    public static void main(String[] args) throws IOException {
        try (DatagramChannel channel = DatagramChannel.open()) {
            channel.bind(new InetSocketAddress(12345));
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            for (int i = 0; i < 10; i++) {
                buffer.clear();

                SocketAddress sender = channel.receive(buffer);
                buffer.flip(); // switch from writing to reading

                byte[] data = new byte[buffer.remaining()];
                buffer.get(data);

                LOGGER.info("Received from " + sender + ": " + new String(data));
            }
        }
    }

}
