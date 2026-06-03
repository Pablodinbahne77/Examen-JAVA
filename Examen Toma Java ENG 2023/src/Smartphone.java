public class Smartphone extends Phone{
    private int batteryDuration;

    public int getBatteryDuration() {
        return batteryDuration;
    }

    public void setBatteryDuration(int batteryDuration) throws Exception{
        if(batteryDuration<=0)
            throw new Exception("Date invalide pentru batteryDuration!");
        this.batteryDuration = batteryDuration;
    }

    @Override
    public String infoDevice() {
        return String.valueOf(batteryDuration);
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                "batteryDuration=" + batteryDuration +
                "} " + super.toString();
    }
}
