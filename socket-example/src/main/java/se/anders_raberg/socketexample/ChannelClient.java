package se.anders_raberg.socketexample;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;

public class ChannelClient {

    public static void main(String[] args) throws IOException {
        try (DatagramChannel c = DatagramChannel.open()) {
            c.configureBlocking(false);
            final byte[] buf = { 1, 2, 3 };
            c.send(ByteBuffer.wrap(buf), new InetSocketAddress("localhost", 12345));
        }
    }

}
