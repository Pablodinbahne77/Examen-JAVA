import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class TCPClient {
    public static void main(String[] args) throws Exception {

        List<DailyExpenses> list = new ArrayList<>();
        Socket socket = new Socket("localhost", 9999);

        FileInputStream fis = new FileInputStream("expenses.bin");
        ObjectInputStream ois = new ObjectInputStream(fis);
        try {
            while(true){
                DailyExpenses de = (DailyExpenses) ois.readObject();
                list.add(de);
            }
        } catch (EOFException e) {}
        ois.close();

        Thread t = new Thread(() -> {
            try {
                ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                for(DailyExpenses de : list)
                    oos.writeObject(de);
                oos.close();
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        t.start();
        t.join();

    }
}
