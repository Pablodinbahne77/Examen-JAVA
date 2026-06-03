package examen.model.RO;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UdpServer {
    public static FestivalTicket receiveTicket() throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket(9000);
        byte[] buff = new byte[4096];
        InetAddress address = InetAddress.getByName("localhost");
        DatagramPacket packet = new DatagramPacket(buff, buff.length);
        socket.receive(packet);
        byte[] data = new byte[packet.getLength()];
        System.arraycopy(packet.getData(), 0, data, 0, packet.getLength());

        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        ObjectInputStream ois = new ObjectInputStream(bais);
        FestivalTicket ft = (FestivalTicket) ois.readObject();
        socket.close();

        return ft;
    }

    static void main() throws IOException, ClassNotFoundException {
        FestivalTicket ft = receiveTicket();
        System.out.println(ft);
    }
}

