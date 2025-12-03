package lab10.lab10.ClassesDB;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
public class WeatherData {

    @Id
    @GeneratedValue
    private int id;

    private Date date;
    private double temperature;
    private int humidity;
    private int pressure;
    private double wind;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public int getPressure() {
        return pressure;
    }

    public void setPressure(int pressure) {
        this.pressure = pressure;
    }

    public double getWind() {
        return wind;
    }

    public void setWind(double wind) {
        this.wind = wind;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

}
