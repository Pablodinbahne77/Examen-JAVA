package examen.model.ENG;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServerSocketMultiT {
    private ServerSocket serverSocket;
    private int port = 5001;
    private File f;
    private VectThread vt;

    public TCPServerSocketMultiT(int port) throws Exception{
        serverSocket = new ServerSocket(port);
        this.port = port;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setFileName(String newFName){
        if(newFName !=null)
            f = new File(newFName);
        else
            f = null;
    }

    public void startTCPServer() throws IOException{
        while(true){
            Socket client = serverSocket.accept();
            new Thread(() ->{
                try {
                    BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
                    ObjectOutputStream oos = new ObjectOutputStream(client.getOutputStream());

                    vt = new VectThread(f.getAbsolutePath());
                    String comanda;
                    while((comanda = br.readLine())!=null){
                        if(comanda.equals("EXIT")){
                            client.close();
                            break;
                        }
                        else if(comanda.equals("GETFILE")){
                            oos.writeObject(vt.getPhoneList());
                            oos.flush();
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }
    }
}
