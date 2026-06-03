import java.util.List;

public class VectThread implements Runnable{
    private List<ElectronicDevices> phoneList;
    private double avgWeight=0;

    public VectThread(String file) throws Exception {
        phoneList = Utils.readBinaryPhones(file);
    }

    public List<ElectronicDevices> getPhoneList() {
        return phoneList;
    }

    public double getAvgWeight() {
        return avgWeight;
    }

    @Override
    public void run() {
        float sum = 0;
        int cnt=0;
        for(ElectronicDevices ed : phoneList)
        {
            Phone p = (Phone) ed;
            sum=sum+p.getWeight();
            cnt++;
        }
        avgWeight=(float)sum/cnt;
    }
}
