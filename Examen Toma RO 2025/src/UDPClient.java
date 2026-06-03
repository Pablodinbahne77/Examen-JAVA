import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UDPClient {
    public static void sendTicket(FestivalTicket t) throws Exception {
        DatagramSocket socket = new DatagramSocket();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(t);

        byte[] buffer = baos.toByteArray();

        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, InetAddress.getLocalHost(), 9000);
        socket.send(packet);

        oos.close();
        socket.close();
    }

    public static void main(String[] args) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date data = sdf.parse("15/07/2025");
        FestivalTicket ft = new FestivalTicket("Neversea", 430, data, FestivalTicket.TicketType.full_pass);
        sendTicket(ft);

        System.out.println("Bilet trimis!");

    }
}
