package examen.tcp;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Server {

    private void start() throws IOException, InterruptedException {
        ServerSocket serverSocket = new ServerSocket(6000);
        Socket client = serverSocket.accept();
        List<Book> books = new ArrayList<>();

        Thread t = new Thread(() ->{
            try {
                ObjectInputStream ois = new ObjectInputStream(client.getInputStream());
                String header = ois.readUTF();
                System.out.println(header);
                int count = ois.readInt();
                for(int i=0;i<count;i++){
                    Book b = (Book) ois.readObject();
                    books.add(b);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }

        });

        t.start();
        t.join();
        serverSocket.close();
//        for(Book b : books)
//            System.out.println(b);

        List<Book> filtrate = books.stream()
                .filter(b -> b.isAvailable() && b.getPrice() < 50.0f)
                .collect(Collectors.toList());
//        for(Book b : filtrate)
//            System.out.println(b);

        HashMap<String, List<Book>> bookHash = new HashMap<>();
        for(Book b : filtrate){
            String genre = String.valueOf(b.getGenre());
            if(!bookHash.containsKey(genre))
                bookHash.put(genre, new ArrayList<>());
            bookHash.get(genre).add(b);
        }

        for(String s : bookHash.keySet()){
            double price = bookHash.get(s).stream()
                    .mapToDouble(b -> b.getPrice())
                    .average()
                    .getAsDouble();
            System.out.println(s + ": count=" + bookHash.get(s).size()
            + ", averagePrice=" + price);
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        Server server = new Server();
        server.start();
    }
}
