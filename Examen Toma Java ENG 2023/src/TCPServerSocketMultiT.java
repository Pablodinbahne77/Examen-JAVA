import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServerSocketMultiT {
    private int port=50001;
    private File f;
    private ServerSocket serverSocket;
    private VectThread vt;

    public TCPServerSocketMultiT(int port) throws Exception {
        serverSocket = new ServerSocket(port);
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setFileName(String newFName) {
        if(newFName!=null)
            this.f = new File(newFName);
        else
            f=null;
    }

    public void startTCPServer() throws IOException {
        while(true)
        {
            Socket client = serverSocket.accept();

            new Thread(()->{
                try{
                    BufferedReader br = new BufferedReader(new FileReader(client.getInputStream().toString()));

                    ObjectOutputStream oos = new ObjectOutputStream(client.getOutputStream());

                    vt = new VectThread(f.getAbsolutePath());
                    Thread vtThread = new Thread(vt);
                    vtThread.start();
                    vtThread.join();

                    String line;
                    while((line=br.readLine())!=null)
                    {
                        if(line.equals("EXIT")) {
                            client.close();
                            break;
                        }
                        else if(line.equals("GETFILE")){
                            oos.writeObject(vt.getPhoneList());
                        }
                        else if(line.equals("GETJSON")){
                            JSONArray array = new JSONArray();
                            for(ElectronicDevices ed : vt.getPhoneList())
                            {
                                Phone p = (Phone) ed;
                                JSONObject obj = new JSONObject();
                                obj.put("weight", p.getWeight());
                                obj.put("diagonal", p.getDiagonal());
                                obj.put("producer", p.getProducer());
                                array.put(obj);
                            }
                            oos.writeObject(array.toString());
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
