package examen.udp;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

public class Client {

    private byte[] toBytes(WeatherReport weatherReport) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(weatherReport);
        oos.close();
        return baos.toByteArray();
    }

    private void start() throws IOException, InterruptedException {
        List<WeatherReport> vremuri = new ArrayList<>();

        vremuri.add(new WeatherReport(1, "Bucuresti", 35.2, 45, StationType.URBAN));
        vremuri.add(new WeatherReport(2,"Cluj",28.1,70, StationType.URBAN));
        vremuri.add(new WeatherReport(3,"Constanta",33.8,55,StationType.COASTAL));
        vremuri.add(new WeatherReport(4,"Sinaia",18.5,80,StationType.MOUNTAIN));
        vremuri.add(new WeatherReport(5,"Iasi",36.1,40,StationType.URBAN));
        vremuri.add(new WeatherReport(6,"Timisoara",31.5,58,StationType.URBAN));
        vremuri.add(new WeatherReport(7,"Brasov",22.3,75,StationType.MOUNTAIN));
        vremuri.add(new WeatherReport(8,"Tulcea",29.8,65,StationType.RURAL));

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./src/examen/udp/weather.bin"));
        oos.writeInt(vremuri.size());
        for(WeatherReport v : vremuri){
            oos.writeObject(v);
        }
        oos.close();

        List<WeatherReport> citite = new ArrayList<>();
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./src/examen/udp/weather.bin"));
        int count = ois.readInt();
        try{
            while(true){
                WeatherReport w = (WeatherReport) ois.readObject();
                citite.add(w);
            }
        } catch (EOFException | ClassNotFoundException exception) {
            System.out.println("S-a citit din .bin");
        }

        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");
        Thread t1 = new Thread(() ->{
              try {
                  byte[] dataString = "WEATHER_DATA".getBytes();
                  DatagramPacket packetString = new DatagramPacket(dataString, 0, dataString.length, address, 7777);
                  socket.send(packetString);

                  ByteArrayOutputStream baos = new ByteArrayOutputStream();
                  DataOutputStream dos = new DataOutputStream(baos);
                  dos.writeInt(count);
                  dos.flush();
                  byte[] dataCount = baos.toByteArray();
                  DatagramPacket packetCount = new DatagramPacket(dataCount, 0, dataCount.length, address, 7777);
                  socket.send(packetCount);

                  for(WeatherReport weatherReport : citite){
                      byte[] data = toBytes(weatherReport);
                      DatagramPacket packet = new DatagramPacket(data, 0, data.length, address, 7777);
                      socket.send(packet);
                  }
                  socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        Client client = new Client();
        client.start();
    }
}
