package examen.tcp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Client {

    private static void start() throws IOException, InterruptedException {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Dune", "Herbert", 45.0, true, Genre.FICTION));
        books.add(new Book(2, "Sapiens", "Harari", 55.0, true, Genre.NONFICTION));
        books.add(new Book(3, "Cosmos", "Sagan", 35.0, false, Genre.SCIENCE));
        books.add(new Book(4, "1984", "Orwell", 30.0, true, Genre.FICTION));
        books.add(new Book(5, "A Brief History", "Hawking", 40.0, true, Genre.SCIENCE));
        books.add(new Book(6, "Guns Germs Steel", "Diamond", 60.0, true, Genre.HISTORY));

        Socket socket = new Socket("localhost", 6000);
        Thread t = new Thread( () -> {
            try {
                ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                oos.writeUTF("LIBRARY_UPLOAD");
                oos.writeInt(books.size());
                for(Book b : books){
                    oos.writeObject(b);
                }
                oos.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        t.start();
        t.join();
        socket.close();
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        Client.start();
    }
}
