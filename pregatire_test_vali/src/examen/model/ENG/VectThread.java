package examen.model.ENG;

import java.io.IOException;
import java.util.List;

public class VectThread implements Runnable{
    private List<ElectronicDevice> phoneList;
    private double avgWeight;

    public VectThread(String file) throws IOException {
        phoneList = Utils.readBinaryPhones(file);
    }

    public List<ElectronicDevice> getPhoneList() {
        return phoneList;
    }

    public void setPhoneList(List<ElectronicDevice> phoneList) {
        this.phoneList = phoneList;
    }

    public double getAvgWeight() {
        return avgWeight;
    }

    public void setAvgWeight(double avgWeight) {
        this.avgWeight = avgWeight;
    }

    @Override
    public void run() {
        double sum = 0;
        for(ElectronicDevice p : phoneList){
            Phone pe = (Phone) p;
            sum += pe.getWeight();
        }
        avgWeight = sum/ phoneList.size();
    }
}
