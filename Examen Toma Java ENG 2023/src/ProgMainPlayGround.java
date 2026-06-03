import jdk.jshell.execution.Util;

import java.util.List;

public class ProgMainPlayGround {
    public static void main(String[] args) throws Exception {
        List<ElectronicDevices> defaultList = Utils.createPhones(3);
        System.out.println(defaultList);

        System.out.println();

        List<ElectronicDevices> listFromFile = Utils.readPhones("phonesList.txt");
        System.out.println(listFromFile);

        Utils.writeBinaryPhones("phones.bin", listFromFile);

        System.out.println();

        List<ElectronicDevices> listFromBinaryFile = Utils.readBinaryPhones("phones.bin");
        System.out.println(listFromBinaryFile);

        VectThread vt = new VectThread("phones.bin");

        Thread thread = new Thread(vt);
        thread.start();
        thread.join();

        System.out.println("Avg weight: " + vt.getAvgWeight());
    }
}
