import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class UDPServer {
    public static FestivalTicket receiveTicket() throws Exception {
        DatagramSocket socket = new DatagramSocket(9000);

        byte[] buffer = new byte[4096];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);

        ByteArrayInputStream bais = new ByteArrayInputStream(buffer);
        ObjectInputStream ois = new ObjectInputStream(bais);

        FestivalTicket ft = (FestivalTicket) ois.readObject();

        ois.close();
        socket.close();

        return ft;
    }

    public static void main(String[] args) throws Exception {
        FestivalTicket ft = receiveTicket();
        System.out.println(ft);
    }

}
