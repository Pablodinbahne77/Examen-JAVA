package examen.udp;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Server {

    private final static int  PORT = 7777;

    private WeatherReport fromBytes(byte[] data) throws IOException, ClassNotFoundException {
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        ObjectInputStream ois = new ObjectInputStream(bais);
        WeatherReport w = (WeatherReport) ois.readObject();
        return w;
    }

    private void start() throws IOException, InterruptedException {
        DatagramSocket socket = new DatagramSocket(PORT);
        InetAddress address = InetAddress.getByName("localhost");
        List<WeatherReport> weatherReportList = new ArrayList<>();

        Thread t = new Thread(() ->{
            try {
                byte[] buffer = new byte[4096];
                DatagramPacket packetHeader = new DatagramPacket(buffer, 0 ,buffer.length);
                socket.receive(packetHeader);
                byte[] dataHeader = new byte[packetHeader.getLength()];
                System.arraycopy(packetHeader.getData(), 0, dataHeader, 0, packetHeader.getLength());
                String header = new String(dataHeader);
                System.out.println(header);

                byte[] bufferCount = new byte[4096];
                DatagramPacket packetCount = new DatagramPacket(bufferCount, 0, bufferCount.length);
                socket.receive(packetCount);
                byte[] dataCount = new byte[packetCount.getLength()];
                System.arraycopy(packetCount.getData(), 0, dataCount, 0 , packetCount.getLength());

                ByteArrayInputStream bais = new ByteArrayInputStream(dataCount);
                DataInputStream dis = new DataInputStream(bais);
                int count = dis.readInt();
                dis.close();


                for(int i=0;i<count;i++){
                    DatagramPacket packet = new DatagramPacket(buffer, 0, buffer.length);
                    socket.receive(packet);
                    byte[] data = new byte[packet.getLength()];
                    System.arraycopy(packet.getData(), 0, data, 0, packet.getLength());

                    WeatherReport weatherReport = fromBytes(data);
                    weatherReportList.add(weatherReport);
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
            socket.close();
        });

        t.start();
        t.join();

//        for(WeatherReport w : weatherReportList){
//            System.out.println(w);
//        }

        List<WeatherReport> filtrate = weatherReportList.stream()
                .filter(w -> w.getTemperature() > 30.0f && w.getHumidity()<60)
                .collect(Collectors.toList());
//        System.out.println(filtrate);

        List<WeatherReport> ordonate = filtrate.stream()
                .sorted((w1, w2) -> Double.compare(w2.getTemperature(), w1.getTemperature()))
                .collect(Collectors.toUnmodifiableList());
        for(WeatherReport w : ordonate){
            System.out.println(w);
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter("hot_stations.txt"));
        for(WeatherReport w : ordonate){
            bw.write(w.getStationId() + " | " + w.getLocation() + " | " +
                    w.getTemperature() + " | " + w.getHumidity() + "%");
            bw.newLine();
        }
        bw.close();
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        Server server = new Server();
        server.start();
    }
}









