package examen.udp;

import java.io.Serializable;

public class WeatherReport implements Serializable {
    private int stationId;
    private String location;
    private double temperature;
    private int humidity;
    private StationType type;

    public WeatherReport(int stationId, String location, double temperature, int humidity, StationType type) {
        this.stationId = stationId;
        this.location = location;
        this.temperature = temperature;
        this.humidity = humidity;
        this.type = type;
    }

    public int getStationId() {
        return stationId;
    }

    public String getLocation() {
        return location;
    }

    public double getTemperature() {
        return temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public StationType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "WeatherReport{" +
                "stationId=" + stationId +
                ", location='" + location + '\'' +
                ", temperature=" + temperature +
                ", humidity=" + humidity +
                ", type=" + type +
                '}';
    }
}


