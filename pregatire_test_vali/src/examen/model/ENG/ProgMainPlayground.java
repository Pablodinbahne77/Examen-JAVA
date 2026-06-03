package examen.model.ENG;

import java.util.List;

public class ProgMainPlayground {
    static void main() throws Exception {
        Phone p = new Phone();
        p.setProducer("Apple");
        List<ElectronicDevice> phoneList = Utils.createPhones(5);
        System.out.println(phoneList.size());
        phoneList = Utils.readPhones("./src/examen/model/ENG/phones.txt");
        System.out.println(phoneList);
    }
}
