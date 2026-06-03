package examen.model.ENG;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Utils {
    private static List<ElectronicDevice> list = new ArrayList<>();
    public static List<ElectronicDevice> createPhones(int n) throws Exception{
        for(int i=0;i<n;i++){
            Phone p = new Phone();
            list.add(p);
        }
        return list;
    }

    public static List<ElectronicDevice> readPhones(String file) throws IOException {
        list.clear();
        RandomAccessFile raf = new RandomAccessFile(file, "r");

        String weightLine;
        while((weightLine = raf.readLine())!=null){
            String diagonalLine = raf.readLine();
            String producer = raf.readLine();

            float weight = Float.parseFloat(weightLine);
            double diagonal = Double.parseDouble(diagonalLine);

            Phone p = new Phone();
            p.setDiagonal(diagonal);
            p.setWeight(weight);
            p.setProducer(producer);

            list.add(p);
        }
        raf.close();
        return list;
    }

    public static void writeBinaryPhones(String file, List<ElectronicDevice> listP) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));
        for (ElectronicDevice p : listP) {
            oos.writeObject(p);
        }
        oos.close();
    }

    public static List<ElectronicDevice> readBinaryPhones(String file) throws IOException {
        list.clear();
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
        try{
            while(true){
                Phone p = (Phone) ois.readObject();
                list.add(p);
            }
        } catch(EOFException _){
        }
        catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        ois.close();
        return list;
    }
}//end Utils class
