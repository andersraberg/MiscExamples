package se.anders_raberg.socketexample;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;

public class DatagramSender {

    public static void main(String[] args) throws IOException, InterruptedException {
        try (DatagramSocket socket = new DatagramSocket()) {
            final byte[] buf2 = "hello world".getBytes();
            DatagramPacket p = new DatagramPacket(buf2, buf2.length, new InetSocketAddress("127.0.0.1", 12345));
//            DatagramPacket p = new DatagramPacket(buf2, buf2.length, new InetSocketAddress("localhost", 12345));
//            DatagramPacket p2 = new DatagramPacket(buf2, buf2.length, new InetSocketAddress("2.3.4.5", 12345));
            long timeStart = System.currentTimeMillis();
            for (int i = 0; i < 10_00_000; i++) {
                socket.send(p);
//                socket.send(p2);
            }
            long timeStop = System.currentTimeMillis();
            
            System.out.println("Time: " + (timeStop - timeStart));
        }
    }
}
