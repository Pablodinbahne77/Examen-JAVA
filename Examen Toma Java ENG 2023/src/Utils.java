import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Utils {
    private static List<ElectronicDevices> devicesList;

    public static List<ElectronicDevices> createPhones(int n) throws Exception
    {
        List<ElectronicDevices> phoneList = new ArrayList<>();
        for(int i=0;i<n;i++)
            phoneList.add(new Phone());

        devicesList=phoneList;

        return devicesList;
    }

    public static List<ElectronicDevices> readPhones(String file) throws Exception {
        List<ElectronicDevices> list = new ArrayList<>();
        RandomAccessFile raf = new RandomAccessFile(file, "r");
        while(true) {
            String line = raf.readLine();
            if(line==null)
                break;

            float weight = Float.parseFloat(line);
            double diagonal = Double.parseDouble(raf.readLine());
            String producer = raf.readLine();

            Phone p = new Phone();
            p.setWeight(weight);
            p.setDiagonal(diagonal);
            p.setProducer(producer);

            list.add((ElectronicDevices) p);
        }
        raf.close();
        return list;
    }

    public static void writeBinaryPhones(String file, List<ElectronicDevices> listP) throws Exception {
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        for(ElectronicDevices ed : listP )
            oos.writeObject(ed);

        oos.close();
    }

    public static List<ElectronicDevices> readBinaryPhones(String file) throws Exception{
        FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis);

        List<ElectronicDevices> list = new ArrayList<>();
        try {
            while (true) {
                ElectronicDevices device = (ElectronicDevices) ois.readObject();
                list.add(device);
            }
        }
        catch (EOFException e){};

        ois.close();
        return list;
    }
}
