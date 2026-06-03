package examen.model.RO;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.*;
import java.util.Date;

public class UdpClient {
    public static void sendTicket(FestivalTicket t) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream ois = new ObjectOutputStream(baos);
        ois.writeObject(t);
        byte[] data = baos.toByteArray();

        DatagramPacket packet = new DatagramPacket(data, 0 , data.length, address, 9000);
        socket.send(packet);
        socket.close();
    }

    static void main() throws IOException {
        FestivalTicket ft = new FestivalTicket("diddy", 67.7f, new Date(), FestivalTicket.TicketType.FULL_PASS);
        sendTicket(ft);
    }
}
