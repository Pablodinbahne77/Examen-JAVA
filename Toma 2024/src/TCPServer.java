import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TCPServer {


    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9999);
        ExecutorService es = Executors.newCachedThreadPool();

        while(true) {
            Socket client = serverSocket.accept();
            es.submit(()->{
                try {
                    List<DailyExpenses> receivedList = new ArrayList<>();
                    ObjectInputStream ois = new ObjectInputStream(client.getInputStream());
                    try
                        {
                            while (true) {
                                DailyExpenses de = (DailyExpenses) ois.readObject();
                                receivedList.add(de);
                            }
                        } catch (EOFException eofException) {};

                    for(DailyExpenses de : receivedList)
                        System.out.println(de);
                    ois.close();
                    client.close();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }
    }
}
