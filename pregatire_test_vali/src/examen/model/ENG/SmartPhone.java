package examen.model.ENG;

public class SmartPhone extends Phone{
    private int batteryDuration;

    public int getBatteryDuration() {
        return batteryDuration;
    }

    public void setBatteryDuration(int batteryDuration) {
        if(batteryDuration <=0)
            throw new IllegalArgumentException("Battery invalid");
        this.batteryDuration = batteryDuration;
    }

    @Override
    public String infoDevice() {
        return String.valueOf(batteryDuration);
    }
}
